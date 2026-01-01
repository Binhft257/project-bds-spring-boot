package com.javaweb.repository;

import com.javaweb.entity.BuildingEntity;
import com.javaweb.model.request.BuildingSearchRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface BuildingRepositoryCustom {
    List<BuildingEntity> findAll(BuildingSearchRequest request);
    List<BuildingEntity> findAllWithCondition(BuildingSearchRequest request, Pageable pageable);
}
