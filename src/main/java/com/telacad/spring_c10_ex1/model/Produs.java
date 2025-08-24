package com.telacad.spring_c10_ex1.model;

import java.util.Objects;

public class Produs {

    private String denumire;
    private double pret;
    private Categorie categorie;

    public Produs(String denumire, double pret, Categorie categorie) {
        this.denumire = denumire;
        this.pret = pret;
        this.categorie = categorie;
    }

    public String getDenumire() {
        return denumire;
    }

    public void setDenumire(String denumire) {
        this.denumire = denumire;
    }

    public double getPret() {
        return pret;
    }

    public void setPret(double pret) {
        this.pret = pret;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public void setCategorie(Categorie categorie) {
        this.categorie = categorie;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Produs produs = (Produs) o;
        return Double.compare(pret, produs.pret) == 0 && Objects.equals(denumire, produs.denumire) && categorie == produs.categorie;
    }

    @Override
    public int hashCode() {
        return Objects.hash(denumire, pret, categorie);
    }
}
