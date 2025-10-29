package com.ghazi.prod.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ghazi.prod.entites.Hotel;
import com.ghazi.prod.repos.HotelRepository;

@Service
public class HotelServiceImpl implements HotelService {

    @Autowired
    HotelRepository hotelRepository;

    @Override
    public Hotel saveHotel(Hotel h) {
        return hotelRepository.save(h);
    }

    @Override
    public Hotel updateHotel(Hotel h) {
        return hotelRepository.save(h);
    }

    @Override
    public void deleteHotel(Hotel h) {
        hotelRepository.delete(h);
    }

    @Override
    public void deleteHotelById(Long id) {
        hotelRepository.deleteById(id);
    }

    @Override
    public Hotel getHotel(Long id) {
        return hotelRepository.findById(id).get();
    }

    @Override
    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }
}

