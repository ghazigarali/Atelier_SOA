package com.ghazi.prod.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ghazi.prod.entites.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, Long> {

    Hotel findByNomHotel(String nomHotel);
}
