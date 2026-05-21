package domaine;

import exceptions.*;

public class DVD implements Document {
    private enum Etat { DISPONIBLE, RESERVE, EMPRUNTE }

    private String id;
    private String titre;
    private boolean adulte; // true si interdit aux -16 ans

    private Etat etatActuel;
    private Abonne abonneActuel;

    public DVD(String id, String titre, boolean adulte) {
        this.id = id;
        this.titre = titre;
        this.adulte = adulte;
        this.etatActuel = Etat.DISPONIBLE;
        this.abonneActuel = null;
    }

    @Override
    public String identifiantDocument() {
        return this.id;
    }

    // Méthode interne pour centraliser la verif de l'âge
    private void verifierAge(Abonne ab) throws ReservationException {
        if (this.adulte && !ab.estAdulte()) {
            throw new ReservationException("Ce DVD est interdit aux moins de 16 ans.");
        }
    }

    @Override
    public synchronized void reservation(Abonne ab) throws ReservationException {
        verifierAge(ab); // POUF, la douane

        if (etatActuel == Etat.RESERVE) {
            throw new ReservationException("Le DVD '" + titre + "' est déjà réservé.");
        }
        if (etatActuel == Etat.EMPRUNTE) {
            throw new ReservationException("Le DVD '" + titre + "' est actuellement emprunté.");
        }

        this.etatActuel = Etat.RESERVE;
        this.abonneActuel = ab;
        System.out.println("DVD réservé avec succès par " + ab.getNom());
    }

    @Override
    public synchronized void emprunt(Abonne ab) throws EmpruntException {
        // Obligé de recatcher l'exception en EmpruntException pour respecter la signature
        try {
            verifierAge(ab);
        } catch (ReservationException e) {
            throw new EmpruntException(e.getMessage());
        }

        if (etatActuel == Etat.EMPRUNTE) {
            throw new EmpruntException("Le DVD '" + titre + "' est déjà emprunté.");
        }
        if (etatActuel == Etat.RESERVE && this.abonneActuel.getNumero() != ab.getNumero()) {
            throw new EmpruntException("Le DVD est réservé par un autre abonné.");
        }

        this.etatActuel = Etat.EMPRUNTE;
        this.abonneActuel = ab;
        System.out.println("DVD emprunté avec succès par " + ab.getNom());
    }

    @Override
    public synchronized void retour() throws RetourException {
        if (etatActuel == Etat.DISPONIBLE) {
            throw new RetourException("Ce DVD est déjà dispo.");
        }
        this.etatActuel = Etat.DISPONIBLE;
        this.abonneActuel = null;
        System.out.println("Retour validé pour le DVD : " + titre);
    }
}
