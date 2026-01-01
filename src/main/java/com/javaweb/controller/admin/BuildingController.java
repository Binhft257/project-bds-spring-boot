package com.javaweb.controller.admin;

import com.javaweb.constant.SystemConstant;
import com.javaweb.enums.buildingType;
import com.javaweb.enums.districtCode;
import com.javaweb.model.dto.BuildingDTO;
import com.javaweb.model.request.BuildingSearchRequest;
import com.javaweb.model.response.BuildingSearchResponse;
import com.javaweb.security.utils.SecurityUtils;
import com.javaweb.service.BuildingService;
import com.javaweb.service.IUserService;
import com.javaweb.service.impl.UserService;
import com.javaweb.utils.DisplayTagUtils;
import com.javaweb.utils.MessageUtils;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Controller(value = "buildingControllerOfAdmin")
public class BuildingController {
    @Autowired
    private IUserService userService;
    @Autowired
    private BuildingService buildingService;
    @Autowired
    private MessageUtils messageUtil;
    @RequestMapping(value = "/admin/building-list", method = RequestMethod.GET)
        public ModelAndView buildingList(@ModelAttribute BuildingSearchRequest buildingSearchRequest, HttpServletRequest request) {
                ModelAndView mav = new ModelAndView("admin/building/list");
            mav.addObject("modelSearch", buildingSearchRequest);
            // Xuong DB .. Lay Data ok roi
            mav.addObject("ListStaffs", userService.getStaffs());
            mav.addObject("districtCode", districtCode.type());
            mav.addObject("buildingType", buildingType.type());

            if(SecurityUtils.getAuthorities().contains("ROLE_STAFF")){
                Long staffId = SecurityUtils.getPrincipal().getId();
                buildingSearchRequest.setStaffId(staffId);
                mav.addObject("buildings", buildingService.searchBuilding(buildingSearchRequest));
            }
            else{
                mav.addObject("buildings", buildingService.searchBuilding(buildingSearchRequest));
            }
        BuildingSearchResponse model = new BuildingSearchResponse();
        DisplayTagUtils.of(request, model);
        List<BuildingSearchResponse> buildings = buildingService.getBuildings(
                new PageRequest(model.getPage() - 1, model.getMaxPageItems()), buildingSearchRequest
        );
        model.setListResult(buildings);
        model.setTotalItems(buildingService.searchBuilding(buildingSearchRequest).size());
        mav.addObject(SystemConstant.MODEL, model);
        initMessageResponse(mav, request);
        return mav;
        }

    @RequestMapping(value = "/admin/building-edit", method = RequestMethod.GET)
    public ModelAndView buildingEdit(HttpServletRequest request) {
        ModelAndView mav = new ModelAndView("admin/building/edit");
        mav.addObject("buildingEdit", new BuildingDTO());
        mav.addObject("districtCode", districtCode.type());
        mav.addObject("buildingType", buildingType.type());
        return mav;
    }

    @RequestMapping(value = "/admin/building-edit-{id}", method = RequestMethod.GET)
    public ModelAndView buildingEdit(@PathVariable("id") Long id, HttpServletRequest request) {
        ModelAndView mav = new ModelAndView("admin/building/edit");

        // Xuống DB tìm building theo Id
        BuildingDTO buildingDTO = buildingService.getBuildingToUpdate(id);
        mav.addObject("buildingEdit", buildingDTO);
        mav.addObject("districtCode", districtCode.type());
        mav.addObject("buildingType", buildingType.type());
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
