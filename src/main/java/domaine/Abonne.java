package domaine;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Abonne {
    private int numero;
    private String nom;
    private LocalDate dateNaissance;

    public Abonne(int numero, String nom, LocalDate dateNaissance) {
        this.numero = numero;
        this.nom = nom;
        this.dateNaissance = dateNaissance;
    }

    public int getNumero() { return numero; }
    public String getNom() { return nom; }

    // La méthode magique pour la douane des DVDs
    public boolean estAdulte() {
        long age = ChronoUnit.YEARS.between(dateNaissance, LocalDate.now());
        return age >= 16;
    }
}
