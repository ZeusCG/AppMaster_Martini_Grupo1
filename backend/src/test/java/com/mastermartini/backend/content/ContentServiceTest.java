package com.mastermartini.backend.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ContentServiceTest {

    private ContentRepository repository;
    private ContentService service;

    @BeforeEach
    void setUp() {
        repository = mock(ContentRepository.class);
        service = new ContentService(repository);
        when(repository.save(any(Content.class))).thenAnswer(invocation -> invocation.getArgument(0));
    }

    @Test
    void createSinIdGeneraUnoConElTipo() {
        Content nuevo = new Content(null, "VIDEO", "Merengue", "", "Videos técnicos");

        Content guardado = service.create(nuevo);

        assertTrue(guardado.getId().startsWith("video-"));
    }

    @Test
    void updateUsaElIdDeLaRuta() {
        when(repository.existsById("recipe-001")).thenReturn(true);
        Content cambios = new Content("otro", "RECIPE", "Ganache", "", "Chocolatería");

        assertEquals("recipe-001", service.update("recipe-001", cambios).getId());
    }

    @Test
    void updateInexistenteNoGuarda() {
        when(repository.existsById("x")).thenReturn(false);

        assertThrows(ContentNotFoundException.class,
                () -> service.update("x", new Content("x", "RECIPE", "A", "", "B")));
        verify(repository, never()).save(any());
    }

}
