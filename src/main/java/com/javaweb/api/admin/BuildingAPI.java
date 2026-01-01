package com.javaweb.api.admin;

import com.javaweb.model.dto.BuildingDTO;
import com.javaweb.model.dto.AssignmentBuildingDTO;
import com.javaweb.model.response.ResponseDTO;
import com.javaweb.service.BuildingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/building")
public class BuildingAPI {
    @PostMapping
    public BuildingDTO addOrUpdateBuilding(@RequestBody BuildingDTO buildingDTO){
     return buildingService.addOrUpdateBuilding(buildingDTO);
    }
    @DeleteMapping
    public List<Long> deleteBuilding(@RequestBody List<Long> ids){
       return buildingService.deleteBuilding(ids);
    }

    @Autowired
    BuildingService buildingService;

    @GetMapping("/{id}/staffs")
    public ResponseDTO loadStaffs(@PathVariable Long id){
        ResponseDTO result= buildingService.listStaffs(id);
        return result;
    }

    @PostMapping("/assignment")
    public ResponseDTO updateAssignmentBuilding(@RequestBody AssignmentBuildingDTO assignment){
        buildingService.updateAssignmentBuilding(assignment);
        ResponseDTO responseDTO= new ResponseDTO();
        responseDTO.setMessage("success");
        return responseDTO;
    }
}
