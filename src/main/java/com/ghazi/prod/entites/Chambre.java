package com.ghazi.prod.entites;

import java.util.Date;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Chambre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idChambre;

    private String numero;
    private String type;
    private Double prixParNuit;
    private Date dateReservation;

    @ManyToOne
    private Hotel hotel;

    public Chambre() {
        super();
    }

    public Chambre(String numero, String type, Double prixParNuit, Date dateReservation) {
        super();
        this.numero = numero;
        this.type = type;
        this.prixParNuit = prixParNuit;
        this.dateReservation = dateReservation;
    }

    public Long getIdChambre() {
        return idChambre;
    }

    public void setIdChambre(Long idChambre) {
        this.idChambre = idChambre;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Double getPrixParNuit() {
        return prixParNuit;
    }

    public void setPrixParNuit(Double prixParNuit) {
        this.prixParNuit = prixParNuit;
    }

    public Date getDateReservation() {
        return dateReservation;
    }

    public void setDateReservation(Date dateReservation) {
        this.dateReservation = dateReservation;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }

    @Override
    public String toString() {
        return "Chambre [idChambre=" + idChambre + ", numero=" + numero + ", type=" + type
                + ", prixParNuit=" + prixParNuit + ", dateReservation=" + dateReservation + "]";
    }
}
