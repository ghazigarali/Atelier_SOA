package com.ghazi.prod.restControllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ghazi.prod.entites.Hotel;
import com.ghazi.prod.services.HotelService;

@RestController
@RequestMapping("/api/hotels")
@CrossOrigin
public class HotelRestController {

    @Autowired
    HotelService hotelService;

    @RequestMapping(method = RequestMethod.GET)
    public List<Hotel> getAllHotels() {
        return hotelService.getAllHotels();
    }

    @RequestMapping(value="/{id}", method = RequestMethod.GET)
    public Hotel getHotelById(@PathVariable("id") Long id) {
        return hotelService.getHotel(id);
    }

    @RequestMapping(method = RequestMethod.POST)
    public Hotel createHotel(@RequestBody Hotel hotel) {
        return hotelService.saveHotel(hotel);
    }

    @RequestMapping(method = RequestMethod.PUT)
    public Hotel updateHotel(@RequestBody Hotel hotel) {
        return hotelService.updateHotel(hotel);
    }

    @RequestMapping(value="/{id}", method = RequestMethod.DELETE)
    public void deleteHotel(@PathVariable("id") Long id) {
        hotelService.deleteHotelById(id);
    }
}

