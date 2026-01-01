package com.javaweb.controller.admin;

import com.javaweb.constant.SystemConstant;
import com.javaweb.enums.transactionType;
import com.javaweb.model.dto.CustomerDTO;
import com.javaweb.model.dto.TransactionDTO;
import com.javaweb.model.request.CustomerSearchRequest;
import com.javaweb.model.response.CustomerSearchResponse;
import com.javaweb.security.utils.SecurityUtils;
import com.javaweb.service.CustomerService;
import com.javaweb.service.IUserService;
import com.javaweb.service.TransactionService;
import com.javaweb.utils.DisplayTagUtils;
import com.javaweb.utils.MessageUtils;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/admin")
public class CustomerController {
    @Autowired
    private IUserService userService;
    @Autowired
    private CustomerService customerService;
    @Autowired
    private MessageUtils messageUtil;
    @Autowired
    TransactionService transactionService;
    /**
     * Danh sách customer
     */
    @RequestMapping(value = "/customer-list", method = RequestMethod.GET)
    public ModelAndView getCustomers(@ModelAttribute CustomerSearchRequest customerSearchRequest, HttpServletRequest request) {
        ModelAndView mav = new ModelAndView("admin/customer/list");

        mav.addObject("modelSearch", customerSearchRequest);
        mav.addObject("ListStaffs", userService.getStaffs());

        // Nếu là staff → chỉ xem được khách của staff đó
        if (SecurityUtils.getAuthorities().contains("ROLE_STAFF")) {
            Long staffId = SecurityUtils.getPrincipal().getId();
            customerSearchRequest.setStaffId(staffId);
        }

        // Lấy số trang từ DisplayTag
        CustomerSearchResponse model = new CustomerSearchResponse();
        DisplayTagUtils.of(request, model);

        // ✅ Gọi service: chỉ cần 1 lần
        Page<CustomerSearchResponse> page = customerService.getCustomers(
                PageRequest.of(model.getPage() - 1, model.getMaxPageItems()),
                customerSearchRequest
        );

        // ✅ Gán dữ liệu cho model
        model.setListResult(page.getContent());
        model.setTotalItems((int) page.getTotalElements());

        // ✅ Đưa sang JSP
        mav.addObject(SystemConstant.MODEL, model);
        initMessageResponse(mav, request);
        return mav;
    }

    @RequestMapping(value = "/customer-edit", method = RequestMethod.GET)
    public ModelAndView customerEdit(HttpServletRequest request) {
        ModelAndView mav = new ModelAndView("admin/customer/edit");
        mav.addObject("customerEdit", new CustomerDTO());
        return mav;
    }
    @RequestMapping(value = "/customer-edit-{id}", method = RequestMethod.GET)
    public ModelAndView customerEdit(@PathVariable("id") Long id) {
        ModelAndView mav = new ModelAndView("admin/customer/edit");
        CustomerDTO customerDTO = customerService.getCustomerToUpdate(id);
        mav.addObject("customerEdit", customerDTO);

        Map<String, List<TransactionDTO>> transactionMap = new HashMap<>();
        for (Map.Entry<String, String> entry : transactionType.type().entrySet()) {
            String code = entry.getKey();
            List<TransactionDTO> transactions = transactionService.findTransactionByCode(id, code);
            transactionMap.put(code, transactions);
        }

        mav.addObject("transactionType", transactionType.type());
        mav.addObject("transactionMap", transactionMap);
        return mav;
    }
    private void initMessageResponse(ModelAndView mav, HttpServletRequest request) {
        String message = request.getParameter("message");
        if (StringUtils.isNotEmpty(message)) {
            Map<String, String> messageMap = messageUtil.getMessage(message);
            mav.addObject(SystemConstant.ALERT, messageMap.get(SystemConstant.ALERT));
            mav.addObject(SystemConstant.MESSAGE_RESPONSE, messageMap.get(SystemConstant.MESSAGE_RESPONSE));
        }
    }
}
