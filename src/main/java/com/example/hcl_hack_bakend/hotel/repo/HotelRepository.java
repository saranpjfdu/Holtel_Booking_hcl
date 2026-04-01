package com.example.hcl_hack_bakend.hotel.repo;

import com.example.hcl_hack_bakend.hotel.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
}