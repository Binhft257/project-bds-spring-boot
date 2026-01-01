package com.javaweb.service.impl;

import com.javaweb.entity.BuildingEntity;
import com.javaweb.entity.CustomerEntity;
import com.javaweb.entity.UserEntity;
import com.javaweb.model.dto.AssignmentBuildingDTO;
import com.javaweb.model.dto.AssignmentCustomerDTO;
import com.javaweb.model.dto.BuildingDTO;
import com.javaweb.model.dto.CustomerDTO;
import com.javaweb.model.request.CustomerSearchRequest;
import com.javaweb.model.response.CustomerSearchResponse;
import com.javaweb.model.response.ResponseDTO;
import com.javaweb.model.response.StaffResponseDTO;
import com.javaweb.repository.CustomerRepository;
import com.javaweb.repository.CustomerRepositoryCustom;
import com.javaweb.repository.UserRepository;
import com.javaweb.security.utils.SecurityUtils;
import com.javaweb.service.CustomerService;
import org.modelmapper.Conditions;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepositoryCustom customerRepositoryCustom;

    // ✅ Tiêm ModelMapper
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private CustomerRepository customerRepository;


    @Override
    public Page<CustomerSearchResponse> getCustomers(Pageable pageable, CustomerSearchRequest request) {
        // ✅ Lấy danh sách trang hiện tại
        List<CustomerEntity> entities = customerRepositoryCustom.getCustomerWithCondition(pageable, request);
        List<CustomerSearchResponse> responses = entities.stream()
                .map(e -> modelMapper.map(e, CustomerSearchResponse.class))
                .collect(Collectors.toList());

        // ✅ Lấy tổng (không phân trang)
        long total = customerRepositoryCustom.getCustomerWithCondition(null, request).size();

        return new PageImpl<>(responses, pageable, total);
    }

    @Override
    public ResponseDTO listStaffs(Long customerId) {
        CustomerEntity customerEntity = customerRepository.findById(customerId).get();
        List<UserEntity> user = userRepository.findByStatusAndRoles_Code(1, "STAFF");
        List<UserEntity> userChecked = customerEntity.getUserentity();
        List<StaffResponseDTO> staffResponseDtos = new ArrayList<>();
        ResponseDTO responseDTO = new ResponseDTO();
        for (UserEntity userEntity : user) {
            StaffResponseDTO staffResponseDto = new StaffResponseDTO();
            staffResponseDto.setStaffId(userEntity.getId());
            staffResponseDto.setFullName(userEntity.getFullName());
            if (userChecked.contains(userEntity)) {
                staffResponseDto.setChecked("checked");
            } else {
                staffResponseDto.setChecked("");
            }
            staffResponseDtos.add(staffResponseDto);
        }
        responseDTO.setData(staffResponseDtos);
        responseDTO.setMessage("success");
        return responseDTO;
    }

    @Override
    public void updateAssignmentCustomer(AssignmentCustomerDTO assignment) {
        CustomerEntity entity = customerRepository.findById(assignment.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Building not found"));

        List<UserEntity> users = new ArrayList<>();
        for (Long id : assignment.getStaffs()) {
            UserEntity user = userRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("User not found: " + id));
            users.add(user);
        }

        entity.setUserentity(users); // Gán lại toàn bộ danh sách
        customerRepository.save(entity);
    }
    @Transactional
    @Override
    public List<Long> deleteCustomer(List<Long> ids) {
        for (Long id : ids) {
            CustomerEntity customer = customerRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy khách hàng có id = " + id));

            // ✅ Đặt cờ is_active = 0 (xóa mềm)
            customer.setIsActive(0L);

            // ✅ Cập nhật ngày sửa và người sửa (nếu cần)
            customer.setModifiedDate(new Date());
            if (SecurityUtils.getPrincipal() != null) {
                Long userId = SecurityUtils.getPrincipal().getId();
                UserEntity user = userRepository.findById(userId)
                        .orElseThrow(() -> new RuntimeException("User not found"));
                customer.setModifiedBy(user.getFullName());
            }


            // ✅ Lưu lại
            customerRepository.save(customer);
        }
        return ids;
    }

    @Override
    public CustomerDTO getCustomerToUpdate(Long customerId) {
        CustomerEntity customerEntity= customerRepository.findById(customerId).get();
        CustomerDTO customerDTO = modelMapper.map(customerEntity, CustomerDTO.class);
        return customerDTO;

    }

    @Override
    public CustomerDTO addOrUpdateCustomer(CustomerDTO customerDTO) {
        CustomerEntity entity;

        // ✅ Nếu có id => update
        if (customerDTO.getId() != null) {
            CustomerEntity oldEntity = customerRepository.findById(customerDTO.getId())
                    .orElseThrow(() -> new RuntimeException("Customer not found with id: " + customerDTO.getId()));

            // Cấu hình mapper: chỉ copy field != null
            modelMapper.getConfiguration().setPropertyCondition(Conditions.isNotNull());
            modelMapper.map(customerDTO, oldEntity);

            entity = oldEntity;
        } else {
            if (customerDTO.getStaffId() != null) {
                // Nếu có staffId => gán createdBy = tên nhân viên
                UserEntity userEntity = userRepository.findById(customerDTO.getStaffId())
                        .orElseThrow(() -> new RuntimeException("Staff not found with id: " + customerDTO.getStaffId()));

                String name = userEntity.getFullName();
                entity = modelMapper.map(customerDTO, CustomerEntity.class);
                entity.setCreatedBy(name);
                entity.setIsActive(1L); // active mặc định
            } else {
                // Nếu staffId null (VD: admin tạo khách hàng)
                entity = modelMapper.map(customerDTO, CustomerEntity.class);
                entity.setIsActive(1L);
            }


        }

        // ✅ Lưu xuống DB
        CustomerEntity savedEntity;
        try {
            System.out.println("Saving customer...");
            savedEntity = customerRepository.save(entity);
            System.out.println("Customer saved!");
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }

        // ✅ Map lại sang DTO để trả về FE
        CustomerDTO result = modelMapper.map(savedEntity, CustomerDTO.class);
        return result;
    }
}

