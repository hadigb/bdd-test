package com.dotin.controller;

import com.dotin.dto.BaseResponse;
import com.dotin.shared.Routes;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

/**
 * @author h.ghahramanzadeh on  12/25/2025 
 */

@RestController
@RequestMapping
public class GeneralController {

    @GetMapping(Routes.HEALTH_CHECK_CONTROLLER)
    public ResponseEntity<BaseResponse> health() {
        return ResponseEntity.ok(new BaseResponse<>().successResponse());
    }

    @GetMapping(Routes.ROOT_CONTROLLER)
    public ModelAndView welcome() {
        return new ModelAndView("welcome");
    }

    @GetMapping(Routes.ERROR_CONTROLLER)
    public ModelAndView error() {
        return new ModelAndView("error");
    }
}
