package com.example.common.model;

import lombok.Data;

@Data
public class ResourceDto {
    private int id;
    private int userId;
    private String title;
    private String body;
}
