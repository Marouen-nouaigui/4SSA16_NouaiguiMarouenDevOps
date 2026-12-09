package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    IEntrepriseService service;

    @InjectMocks
    EntrepriseController controller;

    @Test
    void addEntreprise() {
        when(service.addEntreprise(any(Entreprise.class))).thenAnswer(i -> i.getArgument(0));
        Entreprise result = controller.addEntreprise(new EntrepriseDTO(null, "Esprit", "Tunis"));
        assertEquals("Esprit", result.getNom());
        assertEquals("Tunis", result.getAdresse());
    }

    @Test
    void updateEntreprise() {
        when(service.updateEntreprise(any(Entreprise.class))).thenAnswer(i -> i.getArgument(0));
        Entreprise result = controller.updateEntreprise(new EntrepriseDTO(1L, "Esprit", "Ariana"));
        assertEquals(1L, result.getId());
        assertEquals("Ariana", result.getAdresse());
    }

    @Test
    void deleteEntreprise() {
        controller.deleteEntreprise(1L);
        verify(service).deleteEntreprise(1L);
    }

    @Test
    void getEntrepriseById() {
        Entreprise e = new Entreprise();
        when(service.getEntrepriseById(1L)).thenReturn(e);
        assertSame(e, controller.getEntrepriseById(1L));
    }

    @Test
    void getAllEntreprises() {
        when(service.getAllEntreprises()).thenReturn(List.of(new Entreprise()));
        assertEquals(1, controller.getAllEntreprises().size());
    }
}
