package com.restaut.app.utils;

import com.restaut.app.models.Plat;
import java.util.ArrayList;
import java.util.List;

public class PanierManager {
    private static PanierManager instance;
    private List<Plat> panier;

    private PanierManager() {
        panier = new ArrayList<>();
    }

    public static PanierManager getInstance() {
        if (instance == null) {
            instance = new PanierManager();
        }
        return instance;
    }

    public void ajouterAuPanier(Plat plat) {
        panier.add(plat);
    }

    public void retirerDuPanier(Plat plat) {
        panier.remove(plat);
    }

    public void retirerDuPanier(int position) {
        if (position >= 0 && position < panier.size()) {
            panier.remove(position);
        }
    }

    public List<Plat> getPanier() {
        return new ArrayList<>(panier);
    }

    public void viderPanier() {
        panier.clear();
    }

    public double getTotal() {
        double total = 0;
        for (Plat plat : panier) {
            total += plat.getPrix();
        }
        return total;
    }

    public int getNombreItems() {
        return panier.size();
    }
}