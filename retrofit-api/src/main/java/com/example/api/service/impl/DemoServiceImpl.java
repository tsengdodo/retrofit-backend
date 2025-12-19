package com.example.api.service.impl;

import com.example.api.service.DemoService;
import org.springframework.stereotype.Service;

@Service
public class DemoServiceImpl implements DemoService {
    @Override
    public String getResource() {
        return "HELLO";
    }
}
