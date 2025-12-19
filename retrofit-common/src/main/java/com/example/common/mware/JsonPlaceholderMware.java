package com.example.common.mware;

import com.example.common.model.CreateResourceInput;
import com.example.common.model.ResourceDto;

import java.util.List;

public interface JsonPlaceholderMware {
    ResourceDto getResource(String id);

    List<ResourceDto> getResources();

    ResourceDto createResource(CreateResourceInput createResourceInput);
}
