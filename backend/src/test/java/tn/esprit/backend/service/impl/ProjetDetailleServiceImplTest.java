package tn.esprit.backend.service.impl;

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
    ProjetDetailleRepository projetDetailleRepository;

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetDetailleServiceImpl service;

    @Test
    void addProjetDetaille() {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        when(projetDetailleRepository.save(projetDetaille)).thenReturn(projetDetaille);
        assertSame(projetDetaille, service.addProjetDetaille(projetDetaille));
    }

    @Test
    void updateProjetDetaille() {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        when(projetDetailleRepository.save(projetDetaille)).thenReturn(projetDetaille);
        assertSame(projetDetaille, service.updateProjetDetaille(projetDetaille));
    }

    @Test
    void deleteProjetDetaille() {
        service.deleteProjetDetaille(1L);
        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void getProjetDetailleById() {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(projetDetaille));
        assertSame(projetDetaille, service.getProjetDetailleById(1L));
    }

    @Test
    void getProjetDetailleByIdNotFound() {
        when(projetDetailleRepository.findById(99L)).thenReturn(Optional.empty());
        assertNull(service.getProjetDetailleById(99L));
    }

    @Test
    void getAllProjetsDetailles() {
        when(projetDetailleRepository.findAll()).thenReturn(List.of(new ProjetDetaille(), new ProjetDetaille()));
        assertEquals(2, service.getAllProjetsDetailles().size());
    }

    @Test
    void getProjetDetaillesByProjet() {
        when(projetDetailleRepository.findByProjetId(1L)).thenReturn(List.of(new ProjetDetaille()));
        assertEquals(1, service.getProjetDetaillesByProjet(1L).size());
    }

    @Test
    void assignProjetDetailleToProjet() {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        Projet projet = new Projet();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(projetDetaille));
        when(projetRepository.findById(2L)).thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(projetDetaille)).thenReturn(projetDetaille);

        ProjetDetaille result = service.assignProjetDetailleToProjet(1L, 2L);

        assertSame(projet, result.getProjet());
    }
}

