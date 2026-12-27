
package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    private IEquipeService equipeService;

    @InjectMocks
    private EquipeController equipeController;

    @Test
    void addEquipeTest() {
        Equipe equipe = new Equipe();
        when(equipeService.addEquipe(equipe)).thenReturn(equipe);

        assertSame(equipe, equipeController.addEquipe(equipe));
        verify(equipeService).addEquipe(equipe);
    }

    @Test
    void updateEquipeTest() {
        Equipe equipe = new Equipe();
        when(equipeService.updateEquipe(equipe)).thenReturn(equipe);

        assertSame(equipe, equipeController.updateEquipe(equipe));
        verify(equipeService).updateEquipe(equipe);
    }

    @Test
    void deleteEquipeTest() {
        equipeController.deleteEquipe(1L);
        verify(equipeService).deleteEquipe(1L);
    }

    @Test
    void getEquipeByIdTest() {
        Equipe equipe = new Equipe();
        when(equipeService.getEquipeById(1L)).thenReturn(equipe);

        assertSame(equipe, equipeController.getEquipeById(1L));
        verify(equipeService).getEquipeById(1L);
    }

    @Test
    void getAllEquipesTest() {
        List<Equipe> equipes = List.of(new Equipe(), new Equipe());
        when(equipeService.getAllEquipes()).thenReturn(equipes);

        assertSame(equipes, equipeController.getAllEquipes());
        verify(equipeService).getAllEquipes();
    }

    @Test
    void getEquipesByEntrepriseTest() {
        List<Equipe> equipes = List.of(new Equipe());
        when(equipeService.getEquipesByEntreprise(1L)).thenReturn(equipes);

        assertSame(equipes, equipeController.getEquipesByEntreprise(1L));
        verify(equipeService).getEquipesByEntreprise(1L);
    }

    @Test
    void assignEquipeToEntrepriseTest() {
        Equipe equipe = new Equipe();
        when(equipeService.assignEquipeToEntreprise(1L, 2L)).thenReturn(equipe);

        assertSame(equipe, equipeController.assignEquipeToEntreprise(1L, 2L));
        verify(equipeService).assignEquipeToEntreprise(1L, 2L);
    }

    @Test
    void assignEquipeToProjetTest() {
        Equipe equipe = new Equipe();
        when(equipeService.assignEquipeToProjet(1L, 2L)).thenReturn(equipe);

        assertSame(equipe, equipeController.assignEquipeToProjet(1L, 2L));
        verify(equipeService).assignEquipeToProjet(1L, 2L);
    }
}
