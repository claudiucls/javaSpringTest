package com.telacad.spring_c10_ex1.service;

import com.telacad.spring_c10_ex1.model.Categorie;
import com.telacad.spring_c10_ex1.model.Produs;
import com.telacad.spring_c10_ex1.repository.ProdusRepository;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@SpringBootTest
public class ProdusServiceTests {

    @Autowired
    private ProdusService produsService;

    @MockitoBean
    //@Autowired
    private ProdusRepository produsRepository;

    private Set<Produs> produse;

    @BeforeAll
    public static void beforeClass(){
        System.out.println("A single time , before class loads");
    }

    @BeforeEach
    public void beforeEachTestExecution(){
        produse = new HashSet<>();
        System.out.println("Before each test execution");
    }

   /* @Test
    public void getOnlyFoodProducts(){
        produse = produsService.getAllProduse();
        final Set<Produs> produseAlimentare = produsService.getProduseByCatergorie(Categorie.ALIMENTAR);
        assertEquals(6, produse.size());
        assertEquals(3, produseAlimentare.size());
    }*/

    @Test
    public void getOnlyFoodProducts(){
        final Set<Produs> mockedProducts = new HashSet<>();
        mockedProducts.add(new Produs("palarie de soare", 45, Categorie.VESTIMENTAR ));
        mockedProducts.add(new Produs("Bomboane cocos", 25, Categorie.ALIMENTAR ));
        mockedProducts.add(new Produs("Suc ananas", 9, Categorie.ALIMENTAR ));

        when(produsRepository.getProduse()).thenReturn(mockedProducts);

        //produse = produsService.getAllProduse();

        Set<Produs> expectedFoodProducts = new HashSet<>();
        expectedFoodProducts.add(new Produs("Bomboane cocos", 25, Categorie.ALIMENTAR ));
        expectedFoodProducts.add(new Produs("Suc ananas", 9, Categorie.ALIMENTAR ));

        final Set<Produs> produseAlimentare = produsService.getProduseByCatergorie(Categorie.ALIMENTAR);

        assertEquals(0, produse.size());
        assertEquals(2, produseAlimentare.size());

        assertEquals(expectedFoodProducts, produseAlimentare);
    }
}
