package com.telacad.spring_c10_ex1.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class ProdusControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void getProduseByCategorie() throws Exception {

        this.mockMvc.perform(
                        get("/produse/category/{cat}", "ALIMENTAR"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(3))
                .andExpect(jsonPath("$.[*].denumire").value(containsInAnyOrder("Ciocolata","Iaurt","Cutie ceai")));


    }
}
