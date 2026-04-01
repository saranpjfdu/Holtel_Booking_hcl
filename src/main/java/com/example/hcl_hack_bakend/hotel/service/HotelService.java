package com.example.hcl_hack_bakend.hotel.service;

import com.example.hcl_hack_bakend.common.dto.request.HotelRequestDTO;
import com.example.hcl_hack_bakend.common.dto.response.HotelResponseDTO;
import com.example.hcl_hack_bakend.hotel.entity.Hotel;
import com.example.hcl_hack_bakend.hotel.repo.HotelRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class HotelService {

    private final HotelRepository hotelRepository;

    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    public HotelResponseDTO createHotel(HotelRequestDTO dto) {
        Hotel hotel = new Hotel();
        hotel.setName(dto.getName());
        hotel.setLocation(dto.getLocation());
        hotel.setDescription(dto.getDescription());

        Hotel saved = hotelRepository.save(hotel);

        return new HotelResponseDTO(
                saved.getId(),
                saved.getName(),
                saved.getLocation(),
                saved.getDescription()
        );
    }

    public List<HotelResponseDTO> getAllHotels() {
        return hotelRepository.findAll()
                .stream()
                .map(h -> new HotelResponseDTO(
                        h.getId(),
                        h.getName(),
                        h.getLocation(),
                        h.getDescription()
                ))
                .collect(Collectors.toList());
    }

    public void deleteHotel(Long id) {
        hotelRepository.deleteById(id);
    }
}