package com.example.supnum_soa_bibliotheque.soap.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "updateLivreRequest", namespace = "http://supnum.com/biblio")
@XmlAccessorType(XmlAccessType.FIELD)
public class UpdateLivreRequest {

    private String isbn;
    private Livre livre;

    public UpdateLivreRequest() {}

    public String getIsbn() {
        return isbn;
    }
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Livre getLivre() {
        return livre;
    }
    public void setLivre(Livre livre) {
        this.livre = livre;
    }
}
