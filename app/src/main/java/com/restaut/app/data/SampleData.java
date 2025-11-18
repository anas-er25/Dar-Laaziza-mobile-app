package com.restaut.app.data;

import com.restaut.app.models.Plat;
import java.util.ArrayList;
import java.util.List;

public class SampleData {

    public static List<Plat> getPlats() {
        List<Plat> plats = new ArrayList<>();

        plats.add(new Plat("Tajine Poulet", 65.0,
                "Tajine traditionnel au poulet avec olives et citron confit",
                "tajine_poulet", "Plats Principaux"));

        plats.add(new Plat("Couscous Royal", 100.0,
                "Couscous avec viande, légumes et merguez",
                "couscous_royal", "Plats Principaux"));

        plats.add(new Plat("Pastilla", 45.0,
                "Feuille de brick farcie au pigeon et amandes",
                "pastilla", "Entrées"));

        plats.add(new Plat("Harira", 25.0,
                "Soupe traditionnelle marocaine aux lentilles et tomates",
                "harira", "Entrées"));

        plats.add(new Plat("Méchoui", 120.0,
                "Agneau braisé lentement aux épices marocaines",
                "mechoui", "Plats Principaux"));

        plats.add(new Plat("Briouates", 30.0,
                "Feuilles de brick farcies à la viande ou fromage",
                "briouates", "Entrées"));

        plats.add(new Plat("Thé à la Menthe", 15.0,
                "Thé vert traditionnel marocain à la menthe fraîche",
                "the_menthe", "Boissons"));

        plats.add(new Plat("Baghrir", 20.0,
                "Crêpe mille trous servie avec beurre et miel",
                "baghrir", "Desserts"));

        // Marquer un plat du jour
        plats.get(5).setPlatDuJour(true);

        return plats;
    }
}