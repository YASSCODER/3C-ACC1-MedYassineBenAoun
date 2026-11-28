package tn.esprit.backend.dto;

import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;

/** Données reçues du client pour créer ou modifier une équipe. */
public record EquipeRequest(Long id, String nom, String specialite, EntrepriseReference entreprise) {

    public Equipe toEntity() {
        Equipe equipe = new Equipe();
        equipe.setId(id);
        equipe.setNom(nom);
        equipe.setSpecialite(specialite);
        if (entreprise != null && entreprise.id() != null) {
            Entreprise entrepriseDeLEquipe = new Entreprise();
            entrepriseDeLEquipe.setId(entreprise.id());
            equipe.setEntreprise(entrepriseDeLEquipe);
        }
        return equipe;
    }
}
