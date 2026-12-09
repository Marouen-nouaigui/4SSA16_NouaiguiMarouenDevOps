package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    IProjetDetailleService service;

    @InjectMocks
    ProjetDetailleController controller;

    @Test
    void addProjetDetaille() {
        when(service.addProjetDetaille(any(ProjetDetaille.class))).thenAnswer(i -> i.getArgument(0));
        ProjetDetaille result = controller.addProjetDetaille(
                new ProjetDetailleDTO(null, "Desc", "Spring", 1500.0, LocalDate.of(2026, 1, 15)));
        assertEquals("Desc", result.getDescription());
        assertEquals("Spring", result.getTechnologie());
        assertEquals(1500.0, result.getCoutProvisoire());
        assertEquals(LocalDate.of(2026, 1, 15), result.getDateDebut());
    }

    @Test
    void updateProjetDetaille() {
        ProjetDetaille existing = new ProjetDetaille();
        existing.setId(1L);
        when(service.getProjetDetailleById(1L)).thenReturn(existing);
        when(service.updateProjetDetaille(existing)).thenReturn(existing);
        ProjetDetaille result = controller.updateProjetDetaille(
                new ProjetDetailleDTO(1L, "New", "Angular", 2000.0, LocalDate.of(2026, 3, 1)));
        assertEquals("New", result.getDescription());
        assertEquals(2000.0, result.getCoutProvisoire());
    }

    @Test
    void deleteProjetDetaille() {
        controller.deleteProjetDetaille(1L);
        verify(service).deleteProjetDetaille(1L);
    }

    @Test
    void getProjetDetailleById() {
        ProjetDetaille pd = new ProjetDetaille();
        when(service.getProjetDetailleById(1L)).thenReturn(pd);
        assertSame(pd, controller.getProjetDetailleById(1L));
    }

    @Test
    void getAllProjetsDetailles() {
        when(service.getAllProjetsDetailles()).thenReturn(List.of(new ProjetDetaille()));
        assertEquals(1, controller.getAllProjetsDetailles().size());
    }

    @Test
    void getProjetDetaillesByProjet() {
        when(service.getProjetDetaillesByProjet(1L)).thenReturn(List.of(new ProjetDetaille()));
        assertEquals(1, controller.getProjetDetaillesByProjet(1L).size());
    }

    @Test
    void assignProjetDetailleToProjet() {
        ProjetDetaille pd = new ProjetDetaille();
        when(service.assignProjetDetailleToProjet(1L, 2L)).thenReturn(pd);
        assertSame(pd, controller.assignProjetDetailleToProjet(1L, 2L));
    }
}
