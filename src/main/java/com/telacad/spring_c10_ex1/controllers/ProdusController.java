package com.telacad.spring_c10_ex1.controllers;

import com.telacad.spring_c10_ex1.model.Categorie;
import com.telacad.spring_c10_ex1.model.Produs;
import com.telacad.spring_c10_ex1.service.ProdusService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/produse")
public class ProdusController {

    private final ProdusService produsService;

    public ProdusController(ProdusService produsService) {
        this.produsService = produsService;
    }

    @GetMapping
    public Set<Produs> getProduse(){
        return produsService.getAllProduse();
    }

    @GetMapping("/category/{cat}")
    public Set<Produs> getProduseByCategorie(@PathVariable("cat") Categorie categorie){
        return produsService.getProduseByCatergorie(categorie);
    }

    @GetMapping("/stockValue")
    public double getStockValue(){
        return produsService.getStockValue();
    }
}
