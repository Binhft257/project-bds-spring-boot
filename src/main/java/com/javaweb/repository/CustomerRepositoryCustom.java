package com.javaweb.repository;

import com.javaweb.entity.CustomerEntity;
import com.javaweb.model.request.CustomerSearchRequest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CustomerRepositoryCustom {
    List<CustomerEntity> getCustomerWithCondition(Pageable pageable, CustomerSearchRequest customerSearchRequest);

}
