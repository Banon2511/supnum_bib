package com.example.supnum_soa_bibliotheque.soap.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.ArrayList;
import java.util.List;

@XmlRootElement(name = "getAllLivresResponse", namespace = "http://supnum.com/biblio")
@XmlAccessorType(XmlAccessType.FIELD)
public class GetAllLivresResponse {

    @XmlElement(name = "livres")
    private List<Livre> livres = new ArrayList<>();

    public GetAllLivresResponse() {
    }

    public List<Livre> getLivres() {
        return livres;
    }
    public void setLivres(List<Livre> livres) {
        this.livres = livres;
    }
}
