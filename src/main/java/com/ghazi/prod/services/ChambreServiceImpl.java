package com.ghazi.prod.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ghazi.prod.entites.Hotel;
import com.ghazi.prod.entites.Chambre;
import com.ghazi.prod.repos.ChambreRepository;

@Service
public class ChambreServiceImpl implements ChambreService {

    @Autowired
    private ChambreRepository chambreRepository;

    @Override
    public Chambre saveChambre(Chambre c) {
        return chambreRepository.save(c);
    }

    @Override
    public Chambre updateChambre(Chambre c) {
        return chambreRepository.save(c);
    }

    @Override
    public void deleteChambre(Chambre c) {
        chambreRepository.delete(c);
    }

    @Override
    public void deleteChambreById(Long id) {
        chambreRepository.deleteById(id);
    }

    @Override
    public Chambre getChambre(Long id) {
        return chambreRepository.findById(id).get();
    }

    @Override
    public List<Chambre> getAllChambres() {
        return chambreRepository.findAll();
    }

    @Override
    public List<Chambre> findByNumero(String numero) {
        return chambreRepository.findByNumero(numero);
    }

    @Override
    public List<Chambre> findByNumeroContains(String numero) {
        return chambreRepository.findByNumeroContains(numero);
    }

    @Override
    public List<Chambre> findByTypePrix(String type, Double prix) {
        return chambreRepository.findByTypePrix(type, prix);
    }

    @Override
    public List<Chambre> findByHotel(Hotel hotel) {
        return chambreRepository.findByHotel(hotel);
    }

    @Override
    public List<Chambre> findByHotelIdHotel(Long id) {
        return chambreRepository.findByHotelIdHotel(id);
    }

    @Override
    public List<Chambre> findByOrderByNumeroAsc() {
        return chambreRepository.findByOrderByNumeroAsc();
    }

    @Override
    public List<Chambre> trierChambresTypePrix() {
        return chambreRepository.trierChambresTypePrix();
    }
}

