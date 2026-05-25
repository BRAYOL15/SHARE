package org.example;

import java.util.ArrayList;
import java.util.List;

public class Bibliotheque {
    private List<Livre> livres = new ArrayList<>();
    private List<Membre> membres = new ArrayList<>();
    private List<Emprunt> emprunts = new ArrayList<>();

    public void ajouterLivre(Livre l) { livres.add(l); }
    public void ajouterMembre(Membre m) { membres.add(m); }

    public Membre trouverMembre(int id) {
        for (Membre m : membres) {
            if (m.getId() == id) return m;
        }
        return null;
    }

    public boolean emprunterLivre(Membre membre, String isbn) {
        for (Livre l : livres) {
            if (l.getIsbn().equals(isbn) && l.isDisponible()) {
                l.setDisponible(false);
                emprunts.add(new Emprunt(l, membre));
                return true;
            }
        }
        return false;
    }

    public boolean retournerLivre(String isbn) {
        for (Emprunt e : emprunts) {
            if (e.getLivre().getIsbn().equals(isbn) && !e.estRetourne()) {
                e.retourner();
                e.getLivre().setDisponible(true);
                return true;
            }
        }
        return false;
    }

    public void afficherLivres() {
        livres.forEach(System.out::println);
    }

    public void afficherEmprunts() {
        emprunts.forEach(System.out::println);
    }
}
