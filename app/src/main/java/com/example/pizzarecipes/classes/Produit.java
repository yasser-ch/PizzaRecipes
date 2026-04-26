package com.example.pizzarecipes.classes;

public class Produit {
    private static long AUTO_ID = 1;

    private long id;
    private String nom;
    private double prix;
    private int imageRes;
    private String duree;
    private String ingredients;
    private String description;
    private String etapes;

    public Produit() {
        this.id = AUTO_ID++;
    }

    public Produit(String nom, double prix, int imageRes, String duree,
                   String ingredients, String description, String etapes) {
        this.id          = AUTO_ID++;
        this.nom         = nom;
        this.prix        = prix;
        this.imageRes    = imageRes;
        this.duree       = duree;
        this.ingredients = ingredients;
        this.description = description;
        this.etapes      = etapes;
    }

    public long getId()               { return id; }
    public String getNom()            { return nom; }
    public void setNom(String n)      { this.nom = n; }
    public double getPrix()           { return prix; }
    public void setPrix(double p)     { this.prix = p; }
    public int getImageRes()          { return imageRes; }
    public void setImageRes(int r)    { this.imageRes = r; }
    public String getDuree()          { return duree; }
    public void setDuree(String d)    { this.duree = d; }
    public String getIngredients()        { return ingredients; }
    public void setIngredients(String i)  { this.ingredients = i; }
    public String getDescription()        { return description; }
    public void setDescription(String d)  { this.description = d; }
    public String getEtapes()             { return etapes; }
    public void setEtapes(String e)       { this.etapes = e; }

    @Override
    public String toString() {
        return nom + " — " + String.format("%.2f", prix) + " €";
    }
}