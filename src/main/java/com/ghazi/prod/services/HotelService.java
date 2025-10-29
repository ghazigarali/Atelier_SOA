package com.ghazi.prod.services;

import java.util.List;
import com.ghazi.prod.entites.Hotel;

public interface HotelService {
    Hotel saveHotel(Hotel h);
    Hotel updateHotel(Hotel h);
    void deleteHotel(Hotel h);
    void deleteHotelById(Long id);
    Hotel getHotel(Long id);
    List<Hotel> getAllHotels();
}
