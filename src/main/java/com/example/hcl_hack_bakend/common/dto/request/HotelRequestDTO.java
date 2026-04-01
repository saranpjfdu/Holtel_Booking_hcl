package com.example.hcl_hack_bakend.common.dto.request;

import lombok.Data;

@Data
public class HotelRequestDTO {
    private String name;
    private String location;
    private String description;
}