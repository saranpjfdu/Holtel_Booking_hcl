package com.example.hcl_hack_bakend.common.dto.response;

public class RoomResponseDTO {

    private Long id;
    private String type;
    private Double price;
    private Integer capacity;
    private Integer availableRooms;
    private Long hotelId;

    public RoomResponseDTO() {}

    public RoomResponseDTO(Long id, String type, Double price, Integer capacity, Integer availableRooms, Long hotelId) {
        this.id = id;
        this.type = type;
        this.price = price;
        this.capacity = capacity;
        this.availableRooms = availableRooms;
        this.hotelId = hotelId;
    }

    public Long getId() { return id; }
    public String getType() { return type; }
    public Double getPrice() { return price; }
    public Integer getCapacity() { return capacity; }
    public Integer getAvailableRooms() { return availableRooms; }
    public Long getHotelId() { return hotelId; }
}