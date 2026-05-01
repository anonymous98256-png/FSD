package com.javadev.auth.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentErrorResponse {

    private int status;
    private String message;
    private long timestamp;
}
