package com.javaweb.service;

import com.javaweb.model.dto.AssignmentBuildingDTO;
import com.javaweb.model.dto.BuildingDTO;
import com.javaweb.model.request.BuildingSearchRequest;
import com.javaweb.model.response.BuildingSearchResponse;
import com.javaweb.model.response.ResponseDTO;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface BuildingService {
    ResponseDTO listStaffs(Long buildingId);
    List<BuildingSearchResponse> searchBuilding(BuildingSearchRequest request);
    BuildingDTO addOrUpdateBuilding(BuildingDTO building);
    BuildingDTO getBuildingToUpdate(Long buildingId);
    List<Long> deleteBuilding(List<Long> buildingId);
    void updateAssignmentBuilding(AssignmentBuildingDTO assignment);
    List<BuildingSearchResponse> getBuildings(Pageable pageable, BuildingSearchRequest buildingSearchRequest);
}

