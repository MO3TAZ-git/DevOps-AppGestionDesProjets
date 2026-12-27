
package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    private IProjetDetailleService projetDetailleService;

    @InjectMocks
    private ProjetDetailleController projetDetailleController;

    @Test
    void addProjetDetailleTest() {
        ProjetDetaille detaille = new ProjetDetaille();
        when(projetDetailleService.addProjetDetaille(detaille)).thenReturn(detaille);

        assertSame(detaille, projetDetailleController.addProjetDetaille(detaille));
        verify(projetDetailleService).addProjetDetaille(detaille);
    }

    @Test
    void updateProjetDetailleTest() {
        ProjetDetaille detaille = new ProjetDetaille();
        when(projetDetailleService.updateProjetDetaille(detaille)).thenReturn(detaille);

        assertSame(detaille, projetDetailleController.updateProjetDetaille(detaille));
        verify(projetDetailleService).updateProjetDetaille(detaille);
    }

    @Test
    void deleteProjetDetailleTest() {
        projetDetailleController.deleteProjetDetaille(1L);
        verify(projetDetailleService).deleteProjetDetaille(1L);
    }

    @Test
    void getProjetDetailleByIdTest() {
        ProjetDetaille detaille = new ProjetDetaille();
        when(projetDetailleService.getProjetDetailleById(1L)).thenReturn(detaille);

        assertSame(detaille, projetDetailleController.getProjetDetailleById(1L));
        verify(projetDetailleService).getProjetDetailleById(1L);
    }

    @Test
    void getAllProjetsDetaillesTest() {
        List<ProjetDetaille> details = List.of(new ProjetDetaille(), new ProjetDetaille());
        when(projetDetailleService.getAllProjetsDetailles()).thenReturn(details);

        assertSame(details, projetDetailleController.getAllProjetsDetailles());
        verify(projetDetailleService).getAllProjetsDetailles();
    }

    @Test
    void getProjetDetaillesByProjetTest() {
        List<ProjetDetaille> details = List.of(new ProjetDetaille());
        when(projetDetailleService.getProjetDetaillesByProjet(1L)).thenReturn(details);

        assertSame(details, projetDetailleController.getProjetDetaillesByProjet(1L));
        verify(projetDetailleService).getProjetDetaillesByProjet(1L);
    }

    @Test
    void assignProjetDetailleToProjetTest() {
        ProjetDetaille detaille = new ProjetDetaille();
        when(projetDetailleService.assignProjetDetailleToProjet(1L, 2L)).thenReturn(detaille);

        assertSame(detaille, projetDetailleController.assignProjetDetailleToProjet(1L, 2L));
        verify(projetDetailleService).assignProjetDetailleToProjet(1L, 2L);
    }
}
