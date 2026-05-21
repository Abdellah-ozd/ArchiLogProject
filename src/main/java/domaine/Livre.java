package domaine;

import exceptions.*;

public class Livre implements Document {
    // Les 3 états possibles de notre document
    private enum Etat { DISPONIBLE, RESERVE, EMPRUNTE }

    private String id;
    private String titre;
    private int nbPages;

    private Etat etatActuel;
    private Abonne abonneActuel; // Celui qui a réservé ou emprunté le livre

    public Livre(String id, String titre, int nbPages) {
        this.id = id;
        this.titre = titre;
        this.nbPages = nbPages;
        this.etatActuel = Etat.DISPONIBLE; // Dispo par défaut
        this.abonneActuel = null;
    }

    @Override
    public String identifiantDocument() {
        return this.id;
    }

    @Override
    public synchronized void reservation(Abonne ab) throws ReservationException {
        if (etatActuel == Etat.RESERVE) {
            throw new ReservationException("Le livre '" + titre + "' est déjà réservé.");
        }
        if (etatActuel == Etat.EMPRUNTE) {
            throw new ReservationException("Le livre '" + titre + "' est actuellement emprunté.");
        }

        // Si c'est dispo, on bloque
        this.etatActuel = Etat.RESERVE;
        this.abonneActuel = ab;
        System.out.println("Livre réservé avec succès par " + ab.getNom());
    }

    @Override
    public synchronized void emprunt(Abonne ab) throws EmpruntException {
        if (etatActuel == Etat.EMPRUNTE) {
            throw new EmpruntException("Le livre '" + titre + "' est déjà emprunté.");
        }
        if (etatActuel == Etat.RESERVE && this.abonneActuel.getNumero() != ab.getNumero()) {
            throw new EmpruntException("Le livre est réservé par un autre abonné.");
        }

        // Si dispo, ou si réservé par LE MÊME gars, on valide l'emprunt
        this.etatActuel = Etat.EMPRUNTE;
        this.abonneActuel = ab;
        System.out.println("Livre emprunté avec succès par " + ab.getNom());
    }

    @Override
    public synchronized void retour() throws RetourException {
        if (etatActuel == Etat.DISPONIBLE) {
            throw new RetourException("Ce livre est déjà à la médiathèque, impossible de le rendre.");
        }

        // On remet à zéro
        this.etatActuel = Etat.DISPONIBLE;
        this.abonneActuel = null;
        System.out.println("Retour validé pour le livre : " + titre);
    }
}
