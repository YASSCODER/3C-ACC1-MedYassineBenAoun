package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import tn.esprit.backend.dto.EntrepriseRequest;
import tn.esprit.backend.dto.EquipeRequest;
import tn.esprit.backend.dto.ProjetDetailleRequest;
import tn.esprit.backend.dto.ProjetRequest;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IEntrepriseService;
import tn.esprit.backend.service.IEquipeService;
import tn.esprit.backend.service.IProjetDetailleService;
import tn.esprit.backend.service.IProjetService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

/** Vérifie que chaque contrôleur transforme le DTO reçu en entité avant d'appeler son service. */
class ControllersReceiveDtoTest {

    @Test
    void entrepriseControllerSendsTheConvertedEntityToItsService() {
        IEntrepriseService entrepriseService = mock(IEntrepriseService.class);
        EntrepriseController entrepriseController = new EntrepriseController(entrepriseService);
        ArgumentCaptor<Entreprise> savedEntreprise = ArgumentCaptor.forClass(Entreprise.class);

        entrepriseController.addEntreprise(new EntrepriseRequest(null, "Esprit", "Ariana"));
        verify(entrepriseService).addEntreprise(savedEntreprise.capture());
        assertEquals("Esprit", savedEntreprise.getValue().getNom());

        entrepriseController.updateEntreprise(new EntrepriseRequest(7L, "Esprit", "Tunis"));
        verify(entrepriseService).updateEntreprise(savedEntreprise.capture());
        assertEquals("Tunis", savedEntreprise.getValue().getAdresse());
    }

    @Test
    void equipeControllerSendsTheConvertedEntityToItsService() {
        IEquipeService equipeService = mock(IEquipeService.class);
        EquipeController equipeController = new EquipeController(equipeService);
        ArgumentCaptor<Equipe> savedEquipe = ArgumentCaptor.forClass(Equipe.class);

        equipeController.addEquipe(new EquipeRequest(null, "Equipe Cloud", "DevOps", null));
        verify(equipeService).addEquipe(savedEquipe.capture());
        assertEquals("Equipe Cloud", savedEquipe.getValue().getNom());

        equipeController.updateEquipe(new EquipeRequest(3L, "Equipe Cloud", "Kubernetes", null));
        verify(equipeService).updateEquipe(savedEquipe.capture());
        assertEquals("Kubernetes", savedEquipe.getValue().getSpecialite());
    }

    @Test
    void projetControllerSendsTheConvertedEntityToItsService() {
        IProjetService projetService = mock(IProjetService.class);
        ProjetController projetController = new ProjetController(projetService);
        ArgumentCaptor<Projet> savedProjet = ArgumentCaptor.forClass(Projet.class);

        projetController.addProjet(new ProjetRequest(null, "Gestion des projets"));
        verify(projetService).addProjet(savedProjet.capture());
        assertEquals("Gestion des projets", savedProjet.getValue().getSujet());

        projetController.updateProjet(new ProjetRequest(5L, "Pipeline CI/CD"));
        verify(projetService).updateProjet(savedProjet.capture());
        assertEquals("Pipeline CI/CD", savedProjet.getValue().getSujet());
    }

    @Test
    void projetDetailleControllerSendsTheConvertedEntityToItsService() {
        IProjetDetailleService projetDetailleService = mock(IProjetDetailleService.class);
        ProjetDetailleController projetDetailleController = new ProjetDetailleController(projetDetailleService);
        ArgumentCaptor<ProjetDetaille> savedProjetDetaille = ArgumentCaptor.forClass(ProjetDetaille.class);

        projetDetailleController.addProjetDetaille(new ProjetDetailleRequest(null, "Etude", "Spring", 800.0, null));
        verify(projetDetailleService).addProjetDetaille(savedProjetDetaille.capture());
        assertEquals("Spring", savedProjetDetaille.getValue().getTechnologie());

        projetDetailleController.updateProjetDetaille(new ProjetDetailleRequest(9L, "Etude", "Jenkins", 900.0, null));
        verify(projetDetailleService).updateProjetDetaille(savedProjetDetaille.capture());
        assertEquals(900.0, savedProjetDetaille.getValue().getCoutProvisoire());
    }
}
