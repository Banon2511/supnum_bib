package com.example.supnum_soa_bibliotheque.soap.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "addLivreRequest", namespace = "http://supnum.com/biblio")
@XmlAccessorType(XmlAccessType.FIELD)
public class AddLivreRequest {

    @XmlElement(name = "livre", namespace = "http://supnum.com/biblio")
    private Livre livre;

    public AddLivreRequest() {}

    public Livre getLivre() {
        return livre;
    }
    public void setLivre(Livre livre) {
        this.livre = livre;
    }
}
