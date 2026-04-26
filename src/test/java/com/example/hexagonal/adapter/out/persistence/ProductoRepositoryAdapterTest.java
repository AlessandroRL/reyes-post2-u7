package com.example.hexagonal.adapter.out.persistence;

import com.example.hexagonal.domain.model.Producto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
@Import(ProductoRepositoryAdapter.class)
class ProductoRepositoryAdapterTest {

    @Autowired
    private ProductoRepositoryAdapter adapter;

    @Test
    void guardarYBuscarDebeTraducirEntreDominioYJpa() {
        Producto producto = new Producto(null, "Teclado", "Mecánico", new BigDecimal("120.50"), 25);

        Producto guardado = adapter.guardar(producto);

        assertTrue(guardado.getId() != null);
        assertEquals("Teclado", guardado.getNombre());
        assertEquals(25, guardado.getStock());

        Producto encontrado = adapter.buscarPorId(guardado.getId()).orElseThrow();
        assertEquals(guardado.getId(), encontrado.getId());
        assertEquals("Mecánico", encontrado.getDescripcion());
    }

    @Test
    void buscarTodosDebeRetornarListaMapeada() {
        adapter.guardar(new Producto(null, "Mouse", "Inalámbrico", new BigDecimal("45.00"), 12));
        adapter.guardar(new Producto(null, "Monitor", "27 pulgadas", new BigDecimal("950.00"), 4));

        List<Producto> productos = adapter.buscarTodos();

        assertEquals(2, productos.size());
    }
}
