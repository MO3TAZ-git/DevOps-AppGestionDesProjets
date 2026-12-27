package tn.esprit.backend.Service.impl;
import tn.esprit.backend.service.impl.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    private ProjetDetailleRepository projetDetailleRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetDetailleServiceImpl projetDetailleService;

    @Test
    void addProjetDetaille() {
        ProjetDetaille p = new ProjetDetaille();
        when(projetDetailleRepository.save(p)).thenReturn(p);

        assertSame(p, projetDetailleService.addProjetDetaille(p));
        verify(projetDetailleRepository).save(p);
    }

    @Test
    void updateProjetDetaille() {
        ProjetDetaille p = new ProjetDetaille();
        when(projetDetailleRepository.save(p)).thenReturn(p);

        assertSame(p, projetDetailleService.updateProjetDetaille(p));
        verify(projetDetailleRepository).save(p);
    }

    @Test
    void deleteProjetDetaille() {
        projetDetailleService.deleteProjetDetaille(1L);
        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void getProjetDetailleByIdFound() {
        ProjetDetaille p = new ProjetDetaille();
        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.of(p));

        assertSame(p, projetDetailleService.getProjetDetailleById(1L));
    }

    @Test
    void getProjetDetailleByIdNotFound() {
        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertNull(projetDetailleService.getProjetDetailleById(1L));
    }

    @Test
    void getAllProjetsDetailles() {
        List<ProjetDetaille> list =
                List.of(new ProjetDetaille(), new ProjetDetaille());

        when(projetDetailleRepository.findAll()).thenReturn(list);

        assertEquals(2, projetDetailleService.getAllProjetsDetailles().size());
    }

    @Test
    void getProjetDetaillesByProjet() {
        List<ProjetDetaille> list = List.of(new ProjetDetaille());

        when(projetDetailleRepository.findByProjetId(1L)).thenReturn(list);

        assertSame(list, projetDetailleService.getProjetDetaillesByProjet(1L));
    }

    @Test
    void assignProjetDetailleToProjet() {
        ProjetDetaille detaille = new ProjetDetaille();
        Projet projet = new Projet();

        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.of(detaille));
        when(projetRepository.findById(2L))
                .thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(detaille)).thenReturn(detaille);

        ProjetDetaille result =
                projetDetailleService.assignProjetDetailleToProjet(1L, 2L);

        assertSame(projet, result.getProjet());
        verify(projetDetailleRepository).save(detaille);
    }
}
