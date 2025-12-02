package com.example.supnum_soa_bibliotheque.service;

import com.example.supnum_soa_bibliotheque.soap.dto.Livre;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class LivreService {

    private final Map<String, Livre> livres = new HashMap<>();

    public LivreService() {
        Livre l1 = new Livre();
        l1.setIsbn("111");
        l1.setTitre("Livre de test");
        l1.setAuteur("Auteur Test");
        l1.setAnneePublication(2020);
        l1.setDisponible(true);

        livres.put(l1.getIsbn(), l1);
    }

    public Livre getLivre(String isbn) {
        return livres.get(isbn);
    }

    public List<Livre> getAllLivres() {
        return new ArrayList<>(livres.values());
    }

    public Livre addLivre(Livre livre) {
        livres.put(livre.getIsbn(), livre);
        return livre;
    }

    public Livre updateLivre(String isbn, Livre nouveau) {
        if (!livres.containsKey(isbn)) {
            return null;
        }
        nouveau.setIsbn(isbn);
        livres.put(isbn, nouveau);
        return nouveau;
    }

    public boolean deleteLivre(String isbn) {
        return livres.remove(isbn) != null;
    }

    public Livre empruntLivre(String isbn) {
        Livre livre = livres.get(isbn);
        if (livre != null && livre.isDisponible()) {
            livre.setDisponible(false);
        }
        return livre;
    }

    public Livre returnLivre(String isbn) {
        Livre livre = livres.get(isbn);
        if (livre != null && !livre.isDisponible()) {
            livre.setDisponible(true);
        }
        return livre;
    }
}
