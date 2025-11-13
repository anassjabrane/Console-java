import java.util.ArrayList;

public class Cours {
    String titre;
    String description;
    ArrayList<Etudiant> etudiants;

    public Cours(String titre, String description) {
        this.titre = titre;
        this.description = description;
        this.etudiants = new ArrayList<>();
    }

    public void ajouterEtudiant(Etudiant e) {
        etudiants.add(e);
        System.out.println(e.nom + " est inscrit au cours " + titre);
    }

    public void afficherDetails() {
        System.out.println("Cours: " + titre);
        System.out.println("Description: " + description);
        System.out.println("Etudiants inscrits:");
        for (Etudiant e : etudiants) {
            System.out.println("- " + e.nom);
        }
    }
}

