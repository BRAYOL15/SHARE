package org.example;

public class Livre {
    private String titre;
    private String auteur;
    private String isbn;
    private boolean disponible;

    public Livre(String titre, String auteur, String isbn) {
        this.titre = titre;
        this.auteur = auteur;
        this.isbn = isbn;
        this.disponible = true;
    }

    // Getters
    public String getTitre() { return titre; }
    public String getAuteur() { return auteur; }
    public String getIsbn() { return isbn; }
    public boolean isDisponible() { return disponible; }

    // Setters
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    @Override
    public String toString() {
        return "[" + isbn + "] " + titre + " - " + auteur + " | " + (disponible ? "Disponible" : "Emprunté");
    }
}
