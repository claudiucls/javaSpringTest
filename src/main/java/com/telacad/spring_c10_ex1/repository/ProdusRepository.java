package com.telacad.spring_c10_ex1.repository;

import com.telacad.spring_c10_ex1.model.Categorie;
import com.telacad.spring_c10_ex1.model.Produs;
import org.springframework.stereotype.Repository;

import java.util.HashSet;
import java.util.Set;

@Repository
public class ProdusRepository {

    private final Set<Produs> produse = new HashSet<>();

    public ProdusRepository() {

        produse.add(new Produs("Ciocolata", 12, Categorie.ALIMENTAR ));
        produse.add(new Produs("Tricou", 65, Categorie.VESTIMENTAR));
        produse.add(new Produs("Cutie ceai", 15, Categorie.ALIMENTAR ));
        produse.add(new Produs("Iaurt", 4, Categorie.ALIMENTAR ));
        produse.add(new Produs("Umbrela", 150, Categorie.GRADINA ));
        produse.add(new Produs("Frigider", 2700, Categorie.ELECTROCASNICE ));
    }

    public Set<Produs> getProduse() {
        return produse;
    }
}
