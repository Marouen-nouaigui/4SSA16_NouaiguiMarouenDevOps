package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    EntrepriseRepository entrepriseRepository;

    @InjectMocks
    EntrepriseServiceImpl service;

    @Test
    void addEntreprise() {
        Entreprise entreprise = new Entreprise();
        when(entrepriseRepository.save(entreprise)).thenReturn(entreprise);
        assertSame(entreprise, service.addEntreprise(entreprise));
    }

    @Test
    void updateEntreprise() {
        Entreprise entreprise = new Entreprise();
        when(entrepriseRepository.save(entreprise)).thenReturn(entreprise);
        assertSame(entreprise, service.updateEntreprise(entreprise));
    }

    @Test
    void deleteEntreprise() {
        service.deleteEntreprise(1L);
        verify(entrepriseRepository).deleteById(1L);
    }

    @Test
    void getEntrepriseById() {
        Entreprise entreprise = new Entreprise();
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(entreprise));
        assertSame(entreprise, service.getEntrepriseById(1L));
    }

    @Test
    void getEntrepriseByIdNotFound() {
        when(entrepriseRepository.findById(99L)).thenReturn(Optional.empty());
        assertNull(service.getEntrepriseById(99L));
    }

    @Test
    void getAllEntreprises() {
        when(entrepriseRepository.findAll()).thenReturn(List.of(new Entreprise(), new Entreprise()));
        assertEquals(2, service.getAllEntreprises().size());
    }
}

