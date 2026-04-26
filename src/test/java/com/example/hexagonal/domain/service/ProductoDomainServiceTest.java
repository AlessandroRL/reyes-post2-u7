package com.example.hexagonal.domain.service;

import com.example.hexagonal.domain.exception.PrecioInvalidoException;
import com.example.hexagonal.domain.exception.ProductoNotFoundException;
import com.example.hexagonal.domain.model.Producto;
import com.example.hexagonal.domain.port.out.ProductoRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ProductoDomainServiceTest {

    private ProductoRepositoryPort repositoryPort;
    private ProductoDomainService service;

    @BeforeEach
    void setUp() {
        repositoryPort = mock(ProductoRepositoryPort.class);
        service = new ProductoDomainService(repositoryPort);
    }

    @Test
    void crearDebePersistirCuandoElPrecioEsValido() {
        Producto producto = new Producto(null, "Laptop", "Portátil", new BigDecimal("2500.00"), 10);
        when(repositoryPort.guardar(producto)).thenReturn(new Producto(1L, "Laptop", "Portátil", new BigDecimal("2500.00"), 10));

        Producto creado = service.crear(producto);

        assertEquals(1L, creado.getId());
        assertEquals("Laptop", creado.getNombre());
    }

    @Test
    void crearDebeRechazarPrecioInvalido() {
        Producto producto = new Producto(null, "Laptop", "Portátil", BigDecimal.ZERO, 10);

        assertThrows(PrecioInvalidoException.class, () -> service.crear(producto));
    }

    @Test
    void buscarPorIdDebeLanzarCuandoNoExiste() {
        when(repositoryPort.buscarPorId(99L)).thenReturn(Optional.empty());

        assertThrows(ProductoNotFoundException.class, () -> service.buscarPorId(99L));
    }

    @Test
    void listarTodosDebeDelegarAlRepositorio() {
        when(repositoryPort.buscarTodos()).thenReturn(Collections.emptyList());

        assertEquals(0, service.listarTodos().size());
    }
}
