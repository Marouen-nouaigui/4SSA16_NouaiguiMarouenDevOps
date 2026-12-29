package tn.esprit.backend.service.impl;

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
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetServiceImpl service;

    @Test
    void addProjet() {
        Projet projet = new Projet();
        when(projetRepository.save(projet)).thenReturn(projet);
        assertSame(projet, service.addProjet(projet));
    }

    @Test
    void updateProjet() {
        Projet projet = new Projet();
        when(projetRepository.save(projet)).thenReturn(projet);
        assertSame(projet, service.updateProjet(projet));
    }

    @Test
    void deleteProjet() {
        service.deleteProjet(1L);
        verify(projetRepository).deleteById(1L);
    }

    @Test
    void getProjetById() {
        Projet projet = new Projet();
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));
        assertSame(projet, service.getProjetById(1L));
    }

    @Test
    void getProjetByIdNotFound() {
        when(projetRepository.findById(99L)).thenReturn(Optional.empty());
        assertNull(service.getProjetById(99L));
    }

    @Test
    void getAllProjets() {
        when(projetRepository.findAll()).thenReturn(List.of(new Projet(), new Projet()));
        assertEquals(2, service.getAllProjets().size());
    }
}

