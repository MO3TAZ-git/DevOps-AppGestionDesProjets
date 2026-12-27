
package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    private IProjetService projetService;

    @InjectMocks
    private ProjetController projetController;

    @Test
    void addProjetTest() {
        Projet projet = new Projet();
        when(projetService.addProjet(projet)).thenReturn(projet);

        assertSame(projet, projetController.addProjet(projet));
        verify(projetService).addProjet(projet);
    }

    @Test
    void updateProjetTest() {
        Projet projet = new Projet();
        when(projetService.updateProjet(projet)).thenReturn(projet);

        assertSame(projet, projetController.updateProjet(projet));
        verify(projetService).updateProjet(projet);
    }

    @Test
    void deleteProjetTest() {
        projetController.deleteProjet(1L);
        verify(projetService).deleteProjet(1L);
    }

    @Test
    void getProjetByIdTest() {
        Projet projet = new Projet();
        when(projetService.getProjetById(1L)).thenReturn(projet);

        assertSame(projet, projetController.getProjetById(1L));
        verify(projetService).getProjetById(1L);
    }

    @Test
    void getAllProjetsTest() {
        List<Projet> projets = List.of(new Projet(), new Projet());
        when(projetService.getAllProjets()).thenReturn(projets);

        assertSame(projets, projetController.getAllProjets());
        verify(projetService).getAllProjets();
    }
}
