
package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    private IEntrepriseService entrepriseService;

    @InjectMocks
    private EntrepriseController entrepriseController;

    @Test
    void addEntrepriseTest() {
        Entreprise entreprise = new Entreprise();
        when(entrepriseService.addEntreprise(entreprise)).thenReturn(entreprise);

        assertSame(entreprise, entrepriseController.addEntreprise(entreprise));
        verify(entrepriseService).addEntreprise(entreprise);
    }

    @Test
    void updateEntrepriseTest() {
        Entreprise entreprise = new Entreprise();
        when(entrepriseService.updateEntreprise(entreprise)).thenReturn(entreprise);

        assertSame(entreprise, entrepriseController.updateEntreprise(entreprise));
        verify(entrepriseService).updateEntreprise(entreprise);
    }

    @Test
    void deleteEntrepriseTest() {
        entrepriseController.deleteEntreprise(1L);
        verify(entrepriseService).deleteEntreprise(1L);
    }

    @Test
    void getEntrepriseByIdTest() {
        Entreprise entreprise = new Entreprise();
        when(entrepriseService.getEntrepriseById(1L)).thenReturn(entreprise);

        assertSame(entreprise, entrepriseController.getEntrepriseById(1L));
        verify(entrepriseService).getEntrepriseById(1L);
    }

    @Test
    void getAllEntreprisesTest() {
        List<Entreprise> entreprises = List.of(new Entreprise(), new Entreprise());
        when(entrepriseService.getAllEntreprises()).thenReturn(entreprises);

        assertSame(entreprises, entrepriseController.getAllEntreprises());
        verify(entrepriseService).getAllEntreprises();
    }
}
