package com.javaweb.api.admin;

import com.javaweb.model.dto.AssignmentBuildingDTO;
import com.javaweb.model.dto.AssignmentCustomerDTO;
import com.javaweb.model.dto.BuildingDTO;
import com.javaweb.model.dto.CustomerDTO;
import com.javaweb.model.response.ResponseDTO;
import com.javaweb.security.utils.SecurityUtils;
import com.javaweb.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/customer")
public class customerAPI {
    @Autowired
    CustomerService customerService;
    @GetMapping("/{id}/staffs")
    public ResponseDTO loadStaffs(@PathVariable Long id){
        ResponseDTO result= customerService.listStaffs(id);
        return result;
    }

    @PostMapping("/assignment")
    public ResponseDTO updateAssignmentCustomer(@RequestBody AssignmentCustomerDTO assignment){
        customerService.updateAssignmentCustomer(assignment);
        ResponseDTO responseDTO= new ResponseDTO();
        responseDTO.setMessage("success");
        return responseDTO;
    }

    @DeleteMapping
    public List<Long> deleteCustomer(@RequestBody List<Long> ids){
        return customerService.deleteCustomer(ids);
    }

    @PostMapping
    public ResponseEntity<?> addOrUpdateCustomer(@Valid @RequestBody CustomerDTO customerDTO,
                                                 BindingResult result) {
        // Nếu có lỗi validation
        if (result.hasErrors()) {
            // Lấy thông báo lỗi đầu tiên
            String errorMessage = result.getFieldError().getDefaultMessage();
            return ResponseEntity.badRequest().body(errorMessage);
        }

        // Nếu dữ liệu hợp lệ thì xử lý
        CustomerDTO saved = customerService.addOrUpdateCustomer(customerDTO);
        return ResponseEntity.ok(saved);
    }
}
