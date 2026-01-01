package com.javaweb.service.impl;

import com.javaweb.entity.BuildingEntity;
import com.javaweb.entity.RentAreaEntity;
import com.javaweb.entity.UserEntity;
import com.javaweb.model.dto.AssignmentBuildingDTO;
import com.javaweb.model.dto.BuildingDTO;
import com.javaweb.model.request.BuildingSearchRequest;
import com.javaweb.model.response.BuildingSearchResponse;
import com.javaweb.model.response.ResponseDTO;
import com.javaweb.model.response.StaffResponseDTO;
import com.javaweb.repository.BuildingRepository;
import com.javaweb.repository.UserRepository;
import com.javaweb.service.BuildingService;
import com.sun.security.auth.UserPrincipal;
import org.modelmapper.Conditions;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BuildingServiceImpl implements BuildingService {
    @Autowired
    private BuildingRepository buildingRepository;

    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private UserRepository userRepository;

    @Override
    public ResponseDTO listStaffs(Long buildingId) {
        BuildingEntity buildingEntity = buildingRepository.findById(buildingId).get();
        List<UserEntity> user = userRepository.findByStatusAndRoles_Code(1, "STAFF");
        List<UserEntity> userChecked = buildingEntity.getUserentities();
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
    public List<BuildingSearchResponse> searchBuilding(BuildingSearchRequest request) {
        List<BuildingEntity> buildingEntities = buildingRepository.findAll(request);
        List<BuildingSearchResponse> buildingSearchResponses = new ArrayList<>();
        for (BuildingEntity buildingEntity : buildingEntities) {
            BuildingSearchResponse buildingSearchResponse = new BuildingSearchResponse();
            buildingSearchResponse.setId(buildingEntity.getId());
            buildingSearchResponse.setName(buildingEntity.getName());
            buildingSearchResponse.setAddress(buildingEntity.getStreet() + ", " + buildingEntity.getWard() + ", " + buildingEntity.getDistrict().getDistrictName());
            buildingSearchResponse.setNumberOfBasement(buildingEntity.getNumberOfBasement());
            buildingSearchResponse.setManagerName(buildingEntity.getManagerName());
            buildingSearchResponse.setManagerPhone(buildingEntity.getManagerPhone());
            buildingSearchResponse.setFloorArea(buildingEntity.getFloorArea());

            // Chỉ lọc nếu người dùng có nhập diện tích từ hoặc đến
            if (request.getAreaFrom() != null || request.getAreaTo() != null) {

                // Tạo list mới để lưu các rentarea thỏa điều kiện
                List<RentAreaEntity> filteredAreas = new ArrayList<>();

                // Lặp qua từng rentarea của tòa nhà b
                for (RentAreaEntity rentArea : buildingEntity.getRentAreas()) {
                    Long value = rentArea.getValue(); // diện tích của rentarea hiện tại

                    // Nếu value null thì bỏ qua
                    if (value == null) {
                        continue;
                    }

                    // Kiểm tra điều kiện diện tích
                    boolean isValid = true;

                    if (request.getAreaFrom() != null && value < request.getAreaFrom()) {
                        isValid = false; // nhỏ hơn diện tích từ
                    }

                    if (request.getAreaTo() != null && value > request.getAreaTo()) {
                        isValid = false; // lớn hơn diện tích đến
                    }

                    // Nếu hợp lệ thì thêm vào list kết quả
                    if (isValid) {
                        filteredAreas.add(rentArea);
                    }
                }

                // Gán danh sách mới đã lọc lại cho tòa nhà
                buildingEntity.setRentAreas(filteredAreas);
            }

            String rentAreaString = buildingEntity.getRentAreas()
                    .stream()
                    .map(rentArea -> rentArea.getValue().toString()) // chuyển từng value sang chuỗi
                    .collect(Collectors.joining(", ")); // nối lại thành "100, 200, 300"

            buildingSearchResponse.setRentArea(rentAreaString);
            buildingSearchResponse.setEmptyArea(rentAreaString);
            buildingSearchResponse.setBrokerageFee(10.2);
            buildingSearchResponses
                    .add(buildingSearchResponse);

        }
        return buildingSearchResponses;
    }

    @Override
    public BuildingDTO addOrUpdateBuilding(BuildingDTO buildingDTO) {
        BuildingEntity entity;

        // Nếu có id => update
        if (buildingDTO.getId() != null) {
            // Lấy entity cũ trong DB
            BuildingEntity oldEntity = buildingRepository.findById(buildingDTO.getId())
                    .orElseThrow(() -> new RuntimeException("Building not found with id: " + buildingDTO.getId()));
            modelMapper.getConfiguration().setPropertyCondition(Conditions.isNotNull());
            modelMapper.map(buildingDTO, oldEntity);
            entity = oldEntity;
        } else {
            // Nếu không có id => thêm mới
            entity = modelMapper.map(buildingDTO, BuildingEntity.class);
        }

        // Xử lý typeCode
        if (buildingDTO.getTypeCode() != null && !buildingDTO.getTypeCode().isEmpty()) {
            entity.setType(String.join(",", buildingDTO.getTypeCode()));
        }

        if (buildingDTO.getRentArea() != null && !buildingDTO.getRentArea().isEmpty()) {
            String[] areaValues = buildingDTO.getRentArea().split(",");
            // ⚠️ Nếu là update -> clear list cũ thay vì gán list mới
            if (entity.getRentAreas() != null) {
                entity.getRentAreas().clear();
            } else {
                entity.setRentAreas(new ArrayList<>());
            }

            for (String value : areaValues) {
                value = value.trim();
                if (!value.isEmpty()) {
                    RentAreaEntity rentArea = new RentAreaEntity();
                    rentArea.setValue(Long.parseLong(value));
                    rentArea.setBuilding(entity);
                    entity.getRentAreas().add(rentArea);
                }
            }
        } else {
            // Nếu DTO không có rentArea => clear luôn (xóa hết)
            if (entity.getRentAreas() != null) {
                entity.getRentAreas().clear();
            }
        }

        // ✅ Lưu vào DB
        BuildingEntity savedEntity;
        try {
            System.out.println("Before save");
            savedEntity = buildingRepository.save(entity);
            System.out.println("After save");
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }

        // ✅ Trả về DTO
        BuildingDTO result = modelMapper.map(savedEntity, BuildingDTO.class);
        if (savedEntity.getType() != null && !savedEntity.getType().isEmpty()) {
            result.setTypeCode(Arrays.asList(savedEntity.getType().split(",")));
        }

        return result;
    }



    @Override
    public BuildingDTO getBuildingToUpdate(Long buildingId) {
        BuildingEntity buildingEntity= buildingRepository.findById(buildingId).get();
        BuildingDTO buildingDTO = modelMapper.map(buildingEntity, BuildingDTO.class);
        List<RentAreaEntity> rentArea= buildingEntity.getRentAreas();
        if(rentArea != null &&  !rentArea.isEmpty()) {
            String rentAreas = rentArea.stream()
                    .map(r -> String.valueOf(r.getValue()))
                    .collect(Collectors.joining(","));
            buildingDTO.setRentArea(rentAreas);
        }
        buildingDTO.setDistrict(buildingEntity.getDistrict().name());
        String type= buildingEntity.getType();
        List<String> typeCodes = new ArrayList<>();
        if (type != null && !type.isEmpty()) {
            typeCodes = Arrays.asList(type.split(","));
        }

        buildingDTO.setTypeCode(typeCodes);

        return buildingDTO;
    }

    @Override
    @Transactional
    public List<Long> deleteBuilding(List<Long> buildingId) {

            buildingRepository.deleteByIdIn(buildingId);

        return buildingId;
    }

    @Override
    public void updateAssignmentBuilding(AssignmentBuildingDTO assignment) {
        BuildingEntity entity = buildingRepository.findById(assignment.getBuildingId())
                .orElseThrow(() -> new RuntimeException("Building not found"));

        List<UserEntity> users = new ArrayList<>();
        for (Long id : assignment.getStaffs()) {
            UserEntity user = userRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("User not found: " + id));
            users.add(user);
        }

        entity.setUserentities(users); // Gán lại toàn bộ danh sách
        buildingRepository.save(entity);
    }

    @Override
    public List<BuildingSearchResponse> getBuildings(Pageable pageable,BuildingSearchRequest buildingSearchRequest) {
        // ✅ Gọi repo custom (đã có join, where, LIMIT, OFFSET)
        List<BuildingEntity> buildingEntities =
                buildingRepository.findAllWithCondition(buildingSearchRequest, pageable);

        // ✅ Map từng entity sang DTO (giống searchBuilding)
        return buildingEntities.stream().map(entity -> {
            BuildingSearchResponse dto = new BuildingSearchResponse();

            dto.setId(entity.getId());
            dto.setName(entity.getName());
            dto.setManagerName(entity.getManagerName());
            dto.setManagerPhone(entity.getManagerPhone());
            dto.setFloorArea(entity.getFloorArea());
            dto.setBrokerageFee(10.2);

            // Ghép địa chỉ
            dto.setAddress(String.join(", ",
                    entity.getStreet(),
                    entity.getWard(),
                    entity.getDistrict().getDistrictName()));

            // Ghép rentArea thành chuỗi "100, 200, 300"
            String rentAreaString = entity.getRentAreas().stream()
                    .filter(a -> a.getValue() != null)
                    .map(a -> a.getValue().toString())
                    .collect(Collectors.joining(", "));
            dto.setRentArea(rentAreaString);
            dto.setEmptyArea(rentAreaString);

            return dto;
        }).collect(Collectors.toList());
}

    }




