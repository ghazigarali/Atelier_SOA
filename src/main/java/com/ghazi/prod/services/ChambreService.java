package com.ghazi.prod.services;


import java.util.List;

import com.ghazi.prod.entites.Hotel;
import com.ghazi.prod.entites.Chambre;

public interface ChambreService {

    Chambre saveChambre(Chambre c);
    Chambre updateChambre(Chambre c);
    void deleteChambre(Chambre c);
    void deleteChambreById(Long id);
    Chambre getChambre(Long id);
    List<Chambre> getAllChambres();

    List<Chambre> findByNumero(String numero);
    List<Chambre> findByNumeroContains(String numero);
    List<Chambre> findByTypePrix(String type, Double prix);
    List<Chambre> findByHotel(Hotel hotel);
    List<Chambre> findByHotelIdHotel(Long id);
    List<Chambre> findByOrderByNumeroAsc();
    List<Chambre> trierChambresTypePrix();
}

