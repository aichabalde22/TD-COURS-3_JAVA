package sn.aissatoubalde.l2gl.app.model;

public class Enseignant extends Personne {

    private final String numeroSomme;
    private String telephone;

    public Enseignant(String nom, String email, String numeroSomme){
        super(nom,email);
        if (numeroSomme.isBlank()){
            throw new IllegalArgumentException("Le numero Somme ne doit pas etre vide");
        }
        this.numeroSomme=numeroSomme;
    }
    public Enseignant(String nom, String email, String numeroSomme, String telephone){
        super(nom,email);
        if (numeroSomme.isBlank()){
            throw new IllegalArgumentException("Le numero Somme ne doit pas etre vide");
        }
        if (telephone.isEmpty()){
            throw new IllegalArgumentException("Le telephone ne peut pas etre vide");
        }
        this.telephone=telephone;
        this.numeroSomme=numeroSomme;
    }
    @Override
    public  String Contact(){
        return telephone;
    }

    public String role(){
        return "Enseignant"; //retourne nom de la classe c'est egal a "Enseignant"
    }
}
