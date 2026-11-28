package tn.esprit.backend.dto;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class RequestDtoTest {

    @Test
    void entrepriseRequestCopiesItsFieldsIntoTheEntity() {
        EntrepriseRequest entrepriseRequest = new EntrepriseRequest(7L, "Esprit", "Ariana");

        Entreprise entreprise = entrepriseRequest.toEntity();

        assertEquals(7L, entreprise.getId());
        assertEquals("Esprit", entreprise.getNom());
        assertEquals("Ariana", entreprise.getAdresse());
    }

    @Test
    void equipeRequestKeepsOnlyTheIdOfItsEntreprise() {
        EquipeRequest equipeRequest = new EquipeRequest(3L, "Equipe Cloud", "DevOps", new EntrepriseReference(7L));

        Equipe equipe = equipeRequest.toEntity();

        assertEquals(3L, equipe.getId());
        assertEquals("Equipe Cloud", equipe.getNom());
        assertEquals("DevOps", equipe.getSpecialite());
        assertEquals(7L, equipe.getEntreprise().getId());
    }

    @Test
    void equipeRequestWithoutEntrepriseLeavesItEmpty() {
        EquipeRequest equipeRequest = new EquipeRequest(null, "Equipe Web", "Angular", null);

        Equipe equipe = equipeRequest.toEntity();

        assertNull(equipe.getId());
        assertNull(equipe.getEntreprise());
    }

    @Test
    void projetRequestCopiesItsFieldsIntoTheEntity() {
        ProjetRequest projetRequest = new ProjetRequest(5L, "Gestion des projets");

        Projet projet = projetRequest.toEntity();

        assertEquals(5L, projet.getId());
        assertEquals("Gestion des projets", projet.getSujet());
    }

    @Test
    void projetDetailleRequestCopiesItsFieldsIntoTheEntity() {
        LocalDate dateDebut = LocalDate.of(2026, 11, 28);
        ProjetDetailleRequest projetDetailleRequest =
                new ProjetDetailleRequest(9L, "Pipeline CI/CD", "Jenkins", 1500.0, dateDebut);

        ProjetDetaille projetDetaille = projetDetailleRequest.toEntity();

        assertEquals(9L, projetDetaille.getId());
        assertEquals("Pipeline CI/CD", projetDetaille.getDescription());
        assertEquals("Jenkins", projetDetaille.getTechnologie());
        assertEquals(1500.0, projetDetaille.getCoutProvisoire());
        assertEquals(dateDebut, projetDetaille.getDateDebut());
    }
}
