package com.ghazi.prod.restControllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.ghazi.prod.entites.Chambre;
import com.ghazi.prod.services.ChambreService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ChambreRestController {

    @Autowired
    ChambreService chambreService;

    @RequestMapping(method = RequestMethod.GET)
    public List<Chambre> getAllChambres() {
        return chambreService.getAllChambres();
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public Chambre getChambreById(@PathVariable("id") Long id) {
        return chambreService.getChambre(id);
    }

    @RequestMapping(method = RequestMethod.POST)
    public Chambre createChambre(@RequestBody Chambre chambre) {
        return chambreService.saveChambre(chambre);
    }

    @RequestMapping(method = RequestMethod.PUT)
    public Chambre updateChambre(@RequestBody Chambre chambre) {
        return chambreService.updateChambre(chambre);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public void deleteChambre(@PathVariable("id") Long id) {
        chambreService.deleteChambreById(id);
    }

    @RequestMapping(value = "/chambreshotel/{idHotel}", method = RequestMethod.GET)
    public List<Chambre> getChambresByHotelId(@PathVariable("idHotel") Long idHotel) {
        return chambreService.findByHotelIdHotel(idHotel);
    }
}

