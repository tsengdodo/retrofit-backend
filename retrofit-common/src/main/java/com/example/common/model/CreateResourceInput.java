package com.example.common.model;

import lombok.Data;

@Data
public class CreateResourceInput {
    private int userId;
    private String title;
    private String body;
}
