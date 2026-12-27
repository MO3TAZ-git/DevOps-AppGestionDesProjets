
package tn.esprit.backend.Service.impl;
import tn.esprit.backend.service.impl.*;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetServiceImpl projetService;

    @Test
    void addProjet() {
        Projet p = new Projet();
        when(projetRepository.save(p)).thenReturn(p);

        assertSame(p, projetService.addProjet(p));
        verify(projetRepository).save(p);
    }

    @Test
    void updateProjet() {
        Projet p = new Projet();
        when(projetRepository.save(p)).thenReturn(p);

        assertSame(p, projetService.updateProjet(p));
        verify(projetRepository).save(p);
    }

    @Test
    void deleteProjet() {
        projetService.deleteProjet(1L);
        verify(projetRepository).deleteById(1L);
    }

    @Test
    void getProjetByIdFound() {
        Projet p = new Projet();
        when(projetRepository.findById(1L)).thenReturn(Optional.of(p));

        assertSame(p, projetService.getProjetById(1L));
    }

    @Test
    void getProjetByIdNotFound() {
        when(projetRepository.findById(1L)).thenReturn(Optional.empty());

        assertNull(projetService.getProjetById(1L));
    }

    @Test
    void getAllProjets() {
        List<Projet> list = List.of(new Projet(), new Projet());
        when(projetRepository.findAll()).thenReturn(list);

        assertEquals(2, projetService.getAllProjets().size());
    }

    @Test
    void getAllProjetsEmpty() {
        when(projetRepository.findAll()).thenReturn(List.of());

        assertTrue(projetService.getAllProjets().isEmpty());
    }
}
