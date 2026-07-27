package com.example.mock1225.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ResponseDTO {

    private String price;
    private String message_id;
    private String timestamp;
    private String method;
    private String uri;
}
