package com.telacad.spring_c10_ex1.service;

import com.telacad.spring_c10_ex1.model.Categorie;
import com.telacad.spring_c10_ex1.model.Produs;
import com.telacad.spring_c10_ex1.repository.ProdusRepository;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ProdusService {

    private ProdusRepository produsRepository;

    public ProdusService(ProdusRepository produsRepository) {
        this.produsRepository = produsRepository;
    }

    public Set<Produs> getProduseByCatergorie(Categorie categorie) {
        final Set<Produs> produse = produsRepository.getProduse();
        return produse.stream()
                .filter(p -> p.getCategorie().equals(categorie))
                .collect(Collectors.toSet());
    }

    public Set<Produs> getAllProduse(){
        return produsRepository.getProduse();
    }

    public double getStockValue(){
        return produsRepository.getProduse()
                .stream()
                .map(p->p.getPret())
                .reduce(0.0,Double::sum);
    }
}
