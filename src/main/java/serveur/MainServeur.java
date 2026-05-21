package serveur;

import domaine.*;
import exceptions.*;
import java.time.LocalDate;

public class MainServeur {
    public static void main(String[] args) {
        System.out.println("--- DÉMARRAGE DES TESTS MÉTIER ---");

        // 1. Création de nos "données en dur"
        Abonne abonneAdulte = new Abonne(1, "Abdellah", LocalDate.of(2000, 5, 15));
        Abonne abonneAdo = new Abonne(2, "Le Petit Frère", LocalDate.of(2012, 8, 10)); // 13 ans environ

        Livre livreJava = new Livre("L01", "Apprendre Java en 21 jours", 500);
        DVD dvdGuerre = new DVD("D01", "Gladiator (Interdit -16)", true);

        // 2. Test 1 : Réservation classique
        try {
            System.out.println("\n[Test 1] Abdellah réserve le livre...");
            livreJava.reservation(abonneAdulte);

            System.out.println("[Test 2] Abdellah tente de RE-réserver le même livre...");
            livreJava.reservation(abonneAdulte); // Ça devrait péter une exception !
        } catch (ReservationException e) {
            System.err.println("ERREUR CATCHÉE (C'est normal) : " + e.getMessage());
        }

        // 3. Test 3 : La fameuse douane de l'âge pour les DVDs
        try {
            System.out.println("\n[Test 3] Le petit frère veut réserver Gladiator...");
            dvdGuerre.reservation(abonneAdo); // Ça devrait péter direct
        } catch (ReservationException e) {
            System.err.println("ERREUR CATCHÉE (C'est normal) : " + e.getMessage());
        }

        System.out.println("\n--- FIN DES TESTS ---");
    }
}