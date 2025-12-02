package com.example.supnum_soa_bibliotheque.soap.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "deleteLivreRequest", namespace = "http://supnum.com/biblio")
@XmlAccessorType(XmlAccessType.FIELD)
public class DeleteLivreRequest {

    private String isbn;

    public DeleteLivreRequest() {}

    public String getIsbn() {
        return isbn;
    }
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
}
