package com.example.supnum_soa_bibliotheque.soap;

import com.example.supnum_soa_bibliotheque.service.LivreService;
import com.example.supnum_soa_bibliotheque.soap.dto.*;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.util.List;

@Endpoint
public class LivreEndpoint {

    private static final String NAMESPACE_URI = "http://supnum.com/biblio";

    private final LivreService livreService;

    public LivreEndpoint(LivreService livreService) {
        this.livreService = livreService;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getLivreRequest")
    @ResponsePayload
    public GetLivreResponse getLivre(@RequestPayload GetLivreRequest request) {
        GetLivreResponse response = new GetLivreResponse();
        Livre livre = livreService.getLivre(request.getIsbn());
        response.setLivre(livre);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getAllLivresRequest")
    @ResponsePayload
    public GetAllLivresResponse getAllLivres(@RequestPayload GetAllLivresRequest request) {
        GetAllLivresResponse response = new GetAllLivresResponse();
        List<Livre> books = livreService.getAllLivres();
        response.getLivres().addAll(books);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "addLivreRequest")
    @ResponsePayload
    public AddLivreResponse addLivre(@RequestPayload AddLivreRequest request) {
        AddLivreResponse response = new AddLivreResponse();
        Livre saved = livreService.addLivre(request.getLivre());
        response.setLivre(saved);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "updateLivreRequest")
    @ResponsePayload
    public UpdateLivreResponse updateLivre(@RequestPayload UpdateLivreRequest request) {
        UpdateLivreResponse response = new UpdateLivreResponse();
        Livre updated = livreService.updateLivre(request.getIsbn(), request.getLivre());
        response.setLivre(updated);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "deleteLivreRequest")
    @ResponsePayload
    public DeleteLivreResponse deleteLivre(@RequestPayload DeleteLivreRequest request) {
        DeleteLivreResponse response = new DeleteLivreResponse();
        boolean deleted = livreService.deleteLivre(request.getIsbn());
        response.setDeleted(deleted);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "empruntLivreRequest")
    @ResponsePayload
    public EmpruntLivreResponse empruntLivre(@RequestPayload EmpruntLivreRequest request) {
        EmpruntLivreResponse response = new EmpruntLivreResponse();
        Livre livre = livreService.empruntLivre(request.getIsbn());
        response.setLivre(livre);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "returnLivreRequest")
    @ResponsePayload
    public ReturnLivreResponse returnLivre(@RequestPayload ReturnLivreRequest request) {
        ReturnLivreResponse response = new ReturnLivreResponse();
        Livre livre = livreService.returnLivre(request.getIsbn());
        response.setLivre(livre);
        return response;
    }
}
