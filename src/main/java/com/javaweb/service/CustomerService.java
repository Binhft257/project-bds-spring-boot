package com.javaweb.service;

import com.javaweb.model.dto.AssignmentBuildingDTO;
import com.javaweb.model.dto.AssignmentCustomerDTO;
import com.javaweb.model.dto.BuildingDTO;
import com.javaweb.model.dto.CustomerDTO;
import com.javaweb.model.request.CustomerSearchRequest;
import com.javaweb.model.response.CustomerSearchResponse;
import com.javaweb.model.response.ResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CustomerService {
    Page<CustomerSearchResponse> getCustomers(Pageable pageable, CustomerSearchRequest request);
    ResponseDTO listStaffs(Long buildingId);
    void updateAssignmentCustomer(AssignmentCustomerDTO assignment);
    List<Long> deleteCustomer(List<Long> customerId);
    CustomerDTO getCustomerToUpdate(Long customerId);
    CustomerDTO addOrUpdateCustomer(CustomerDTO customerDTO);
}
