package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    IProjetService service;

    @InjectMocks
    ProjetController controller;

    @Test
    void addProjet() {
        when(service.addProjet(any(Projet.class))).thenAnswer(i -> i.getArgument(0));
        Projet result = controller.addProjet(new ProjetDTO(null, "CI/CD"));
        assertEquals("CI/CD", result.getSujet());
    }

    @Test
    void updateProjet() {
        Projet existing = new Projet();
        existing.setId(1L);
        when(service.getProjetById(1L)).thenReturn(existing);
        when(service.updateProjet(existing)).thenReturn(existing);
        Projet result = controller.updateProjet(new ProjetDTO(1L, "Kubernetes"));
        assertEquals("Kubernetes", result.getSujet());
    }

    @Test
    void deleteProjet() {
        controller.deleteProjet(1L);
        verify(service).deleteProjet(1L);
    }

    @Test
    void getProjetById() {
        Projet p = new Projet();
        when(service.getProjetById(1L)).thenReturn(p);
        assertSame(p, controller.getProjetById(1L));
    }

    @Test
    void getAllProjets() {
        when(service.getAllProjets()).thenReturn(List.of(new Projet()));
        assertEquals(1, controller.getAllProjets().size());
    }
}
