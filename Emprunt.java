package org.example;

import java.time.LocalDate;

public class Emprunt {
    private Livre livre;
    private Membre membre;
    private LocalDate dateEmprunt;
    private LocalDate dateRetour;

    public Emprunt(Livre livre, Membre membre) {
        this.livre = livre;
        this.membre = membre;
        this.dateEmprunt = LocalDate.now();
        this.dateRetour = null;
    }

    public Livre getLivre() { return livre; }
    public Membre getMembre() { return membre; }
    public LocalDate getDateEmprunt() { return dateEmprunt; }
    public boolean estRetourne() { return dateRetour != null; }

    public void retourner() {
        this.dateRetour = LocalDate.now();
    }

    @Override
    public String toString() {
        return membre + " a emprunté \"" + livre.getTitre() + "\" le " + dateEmprunt +
                (estRetourne() ? " | Retourné le " + dateRetour : " | Pas encore retourné");
    }
}
