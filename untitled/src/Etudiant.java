import java.util.ArrayList;
public class Etudiant {
    int studentId;
    String nom ;
    String email;
    ArrayList<Cours> mesCours ;

    public Etudiant(int studentId, String nom, String email){
        this.studentId = studentId;
        this.nom = nom;
        this.email = email;
        this.mesCours = new ArrayList<>();

    }
    public void inscrire(Cours c) {
        mesCours.add(c);
        System.out.println(nom + " est inscrit au cours " + c.titre);
    }

    public void afficherCours(){
        System.out.println(" cours de " +nom +" _ ");
        for(Cours c : mesCours ){
            System.out.println(" : " +c.titre);
        }
    }

}