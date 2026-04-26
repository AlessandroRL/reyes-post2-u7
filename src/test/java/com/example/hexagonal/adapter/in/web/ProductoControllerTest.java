package com.example.hexagonal.adapter.in.web;

import com.example.hexagonal.domain.exception.StockInsuficienteException;
import com.example.hexagonal.domain.model.Producto;
import com.example.hexagonal.domain.port.in.ActualizarStockUseCase;
import com.example.hexagonal.domain.port.in.CrearProductoUseCase;
import com.example.hexagonal.domain.port.in.ListarProductosUseCase;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductoController.class)
@Import(ApiExceptionHandler.class)
class ProductoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CrearProductoUseCase crearUseCase;

    @MockBean
    private ListarProductosUseCase listarUseCase;

    @MockBean
    private ActualizarStockUseCase stockUseCase;

    @Test
    void listarDebeRetornar200YListaVacia() throws Exception {
        when(listarUseCase.listarTodos()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/productos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    @Test
    void crearDebeRetornar201() throws Exception {
        Producto producto = new Producto(null, "Tablet", "Android", new BigDecimal("899.99"), 8);
        when(crearUseCase.crear(any(Producto.class))).thenReturn(new Producto(1L, "Tablet", "Android", new BigDecimal("899.99"), 8));

        mockMvc.perform(post("/api/productos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(producto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.nombre").value("Tablet"));
    }

    @Test
    void reducirStockDebeRetornar400CuandoNoAlcanzaElStock() throws Exception {
        when(stockUseCase.reducirStock(eq(1L), eq(99))).thenThrow(new StockInsuficienteException("Stock insuficiente. Disponible: 3"));

        mockMvc.perform(patch("/api/productos/1/stock")
                        .param("cantidad", "99"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Stock insuficiente. Disponible: 3"));
    }
}
