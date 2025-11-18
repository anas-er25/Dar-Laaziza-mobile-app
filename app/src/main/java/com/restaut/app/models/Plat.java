package com.restaut.app.models;

public class Plat {
    private int id;
    private String nom;
    private double prix;
    private String description;
    private String imagePath;
    private String categorie;
    private boolean platDuJour;

    public Plat() {}

    public Plat(String nom, double prix, String description, String imagePath, String categorie) {
        this.nom = nom;
        this.prix = prix;
        this.description = description;
        this.imagePath = imagePath;
        this.categorie = categorie;
        this.platDuJour = false;
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    public String getCategorie() { return categorie; }
    public void setCategorie(String categorie) { this.categorie = categorie; }

    public boolean isPlatDuJour() { return platDuJour; }
    public void setPlatDuJour(boolean platDuJour) { this.platDuJour = platDuJour; }
}