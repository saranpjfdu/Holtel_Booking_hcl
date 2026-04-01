package com.example.hcl_hack_bakend.hotel.controller;

import com.example.hcl_hack_bakend.common.dto.request.HotelRequestDTO;
import com.example.hcl_hack_bakend.common.dto.response.ApiResponse;
import com.example.hcl_hack_bakend.common.dto.response.HotelResponseDTO;
import com.example.hcl_hack_bakend.hotel.service.HotelService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hotels")
@CrossOrigin("*")
public class HotelController {

    private final HotelService hotelService;

    public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    @PostMapping
    public ApiResponse<HotelResponseDTO> createHotel(@RequestBody HotelRequestDTO dto) {
        return ApiResponse.<HotelResponseDTO>builder()
                .success(true)
                .message("Hotel created")
                .data(hotelService.createHotel(dto))
                .build();
    }

    @GetMapping
    public ApiResponse<List<HotelResponseDTO>> getAllHotels() {
        return ApiResponse.<List<HotelResponseDTO>>builder()
                .success(true)
                .message("Hotels fetched")
                .data(hotelService.getAllHotels())
                .build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteHotel(@PathVariable Long id) {
        hotelService.deleteHotel(id);
        return ApiResponse.<Void>builder()
                .success(true)
                .message("Hotel deleted")
                .data(null)
                .build();
    }
}