package com.ghazi.prod.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.ghazi.prod.entites.Chambre;
import com.ghazi.prod.entites.Hotel;

@RepositoryRestResource(path = "rest")
public interface ChambreRepository extends JpaRepository<Chambre, Long> {

    List<Chambre> findByNumero(String numero);

    List<Chambre> findByNumeroContains(String numero);

    @Query("select c from Chambre c where c.type like %:type and c.prixParNuit > :prix")
    List<Chambre> findByTypePrix(@Param("type") String type, @Param("prix") Double prix);

    @Query("select c from Chambre c where c.hotel = ?1")
    List<Chambre> findByHotel(Hotel hotel);

    List<Chambre> findByHotelIdHotel(Long id);

    List<Chambre> findByOrderByNumeroAsc();

    @Query("select c from Chambre c order by c.type ASC, c.prixParNuit DESC")
    List<Chambre> trierChambresTypePrix();
}
