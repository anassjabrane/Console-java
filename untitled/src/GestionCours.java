public class GestionCours {
    public static void main(String[] args) {


        Cours java = new Cours("Java", "Cours complet sur Java orienté objet");
        Cours web = new Cours("Développement Web", "HTML, CSS, JavaScript");

        Etudiant e1 = new Etudiant(1, "Anass", "anass@gmail.com");
        Etudiant e2 = new Etudiant(2, "Sara", "sara@gmail.com");


        e1.inscrire(java);
        e1.inscrire(web);
        e2.inscrire(web);


        e1.afficherCours();
        e2.afficherCours();
    }
}