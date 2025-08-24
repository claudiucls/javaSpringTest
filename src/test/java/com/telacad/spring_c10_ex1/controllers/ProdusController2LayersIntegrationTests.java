package com.telacad.spring_c10_ex1.controllers;

import com.telacad.spring_c10_ex1.model.Categorie;
import com.telacad.spring_c10_ex1.model.Produs;
import com.telacad.spring_c10_ex1.repository.ProdusRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.HashSet;
import java.util.Set;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class ProdusController2LayersIntegrationTests {

    @Autowired
    public MockMvc mockMvc;

    @MockitoBean
    public ProdusRepository produsRepository;

    @Test
    public void getProduseByStockValue() throws Exception {
        final Set<Produs> produse = new HashSet<>();
        produse.add(new Produs("A", 10, Categorie.ALIMENTAR));
        produse.add(new Produs("B", 15, Categorie.GRADINA));
        produse.add(new Produs("C", 4, Categorie.ALIMENTAR));
        produse.add(new Produs("D", 3, Categorie.VESTIMENTAR));

        when(produsRepository.getProduse()).thenReturn(produse);

        this.mockMvc.perform(
                        get("/produse/stockValue")
                ).andExpect(status().isOk())
                .andExpect(jsonPath("$").isNotEmpty())
                .andExpect(jsonPath("$").value(32.0));

        verify(produsRepository, times(1)).getProduse();
    }

}
