package tn.esprit.backend.Service.impl;
import tn.esprit.backend.service.impl.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.*;
import tn.esprit.backend.repository.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    private EquipeRepository equipeRepository;

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private EquipeServiceImpl equipeService;

    @Test
    void addEquipe() {
        Equipe e = new Equipe();
        when(equipeRepository.save(e)).thenReturn(e);

        assertSame(e, equipeService.addEquipe(e));
        verify(equipeRepository).save(e);
    }

    @Test
    void updateEquipe() {
        Equipe e = new Equipe();
        when(equipeRepository.save(e)).thenReturn(e);

        assertSame(e, equipeService.updateEquipe(e));
        verify(equipeRepository).save(e);
    }

    @Test
    void deleteEquipe() {
        equipeService.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void getEquipeByIdFound() {
        Equipe e = new Equipe();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));

        assertSame(e, equipeService.getEquipeById(1L));
    }

    @Test
    void getEquipeByIdNotFound() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.empty());

        assertNull(equipeService.getEquipeById(1L));
    }

    @Test
    void getAllEquipes() {
        List<Equipe> list = List.of(new Equipe(), new Equipe());
        when(equipeRepository.findAll()).thenReturn(list);

        assertEquals(2, equipeService.getAllEquipes().size());
    }

    @Test
    void getEquipesByEntreprise() {
        List<Equipe> list = List.of(new Equipe());
        when(equipeRepository.findByEntrepriseId(1L)).thenReturn(list);

        assertSame(list, equipeService.getEquipesByEntreprise(1L));
    }

    @Test
    void assignEquipeToEntreprise() {
        Equipe equipe = new Equipe();
        Entreprise entreprise = new Entreprise();

        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToEntreprise(1L, 2L);

        assertSame(entreprise, result.getEntreprise());
        verify(equipeRepository).save(equipe);
    }

    @Test
    void assignEquipeToProjet() {
        Equipe equipe = new Equipe();
        equipe.setProjets(new ArrayList<>());

        Projet projet = new Projet();

        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(projetRepository.findById(2L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToProjet(1L, 2L);

        assertTrue(result.getProjets().contains(projet));
        verify(equipeRepository).save(equipe);
    }
}
