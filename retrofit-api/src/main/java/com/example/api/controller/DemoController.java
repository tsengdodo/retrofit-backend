package com.example.api.controller;

import com.example.api.service.DemoService;
import com.example.common.model.ResourceDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "api/demo")
@Slf4j
public class DemoController {
    @Autowired
    DemoService demoService;

    @PostMapping("/getResource")
    public ResourceDto getResource(String id) {
        return demoService.getResource(id);
    }
}
