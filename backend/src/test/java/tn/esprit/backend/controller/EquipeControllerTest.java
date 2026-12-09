package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    IEquipeService service;

    @InjectMocks
    EquipeController controller;

    @Test
    void addEquipe() {
        when(service.addEquipe(any(Equipe.class))).thenAnswer(i -> i.getArgument(0));
        Equipe result = controller.addEquipe(new EquipeDTO(null, "Team A", "Java"));
        assertEquals("Team A", result.getNom());
        assertEquals("Java", result.getSpecialite());
    }

    @Test
    void updateEquipe() {
        Equipe existing = new Equipe();
        existing.setId(1L);
        when(service.getEquipeById(1L)).thenReturn(existing);
        when(service.updateEquipe(existing)).thenReturn(existing);
        Equipe result = controller.updateEquipe(new EquipeDTO(1L, "Team B", "DevOps"));
        assertEquals("Team B", result.getNom());
        assertEquals("DevOps", result.getSpecialite());
    }

    @Test
    void deleteEquipe() {
        controller.deleteEquipe(1L);
        verify(service).deleteEquipe(1L);
    }

    @Test
    void getEquipeById() {
        Equipe e = new Equipe();
        when(service.getEquipeById(1L)).thenReturn(e);
        assertSame(e, controller.getEquipeById(1L));
    }

    @Test
    void getAllEquipes() {
        when(service.getAllEquipes()).thenReturn(List.of(new Equipe()));
        assertEquals(1, controller.getAllEquipes().size());
    }

    @Test
    void getEquipesByEntreprise() {
        when(service.getEquipesByEntreprise(1L)).thenReturn(List.of(new Equipe()));
        assertEquals(1, controller.getEquipesByEntreprise(1L).size());
    }

    @Test
    void assignEquipeToEntreprise() {
        Equipe e = new Equipe();
        when(service.assignEquipeToEntreprise(1L, 2L)).thenReturn(e);
        assertSame(e, controller.assignEquipeToEntreprise(1L, 2L));
    }

    @Test
    void assignEquipeToProjet() {
        Equipe e = new Equipe();
        when(service.assignEquipeToProjet(1L, 3L)).thenReturn(e);
        assertSame(e, controller.assignEquipeToProjet(1L, 3L));
    }
}
