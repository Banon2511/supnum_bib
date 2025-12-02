package com.example.supnum_soa_bibliotheque.soap.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "empruntLivreRequest", namespace = "http://supnum.com/biblio")
@XmlAccessorType(XmlAccessType.FIELD)
public class EmpruntLivreRequest {

    private String isbn;

    public EmpruntLivreRequest() {}

    public String getIsbn() {
        return isbn;
    }
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
}
