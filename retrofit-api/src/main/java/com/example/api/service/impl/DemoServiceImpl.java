package com.example.api.service.impl;

import com.example.api.service.DemoService;
import com.example.common.model.ResourceDto;
import com.example.common.mware.JsonPlaceholderMware;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DemoServiceImpl implements DemoService {
    @Autowired
    JsonPlaceholderMware jsonPlaceholderMware;
    @Override
    public ResourceDto getResource(String id) {
        return jsonPlaceholderMware.getResource(id);
    }
}
