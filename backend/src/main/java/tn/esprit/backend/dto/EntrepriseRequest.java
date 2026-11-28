package tn.esprit.backend.dto;

import tn.esprit.backend.entity.Entreprise;

/** Données reçues du client pour créer ou modifier une entreprise. */
public record EntrepriseRequest(Long id, String nom, String adresse) {

    public Entreprise toEntity() {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(id);
        entreprise.setNom(nom);
        entreprise.setAdresse(adresse);
        return entreprise;
    }
}
