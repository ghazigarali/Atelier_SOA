package com.ghazi.prod.entites;

import org.springframework.data.rest.core.config.Projection;

@Projection(name = "numeroChambre", types = { Chambre.class })
public interface ChambreProjection {
    public String getNumero();
}
