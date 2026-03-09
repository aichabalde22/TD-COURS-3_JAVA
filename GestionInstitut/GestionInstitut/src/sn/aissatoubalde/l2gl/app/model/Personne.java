package sn.aissatoubalde.l2gl.app.model;

public abstract class Personne{
    private final String nom;
    private final String email;

    public Personne(String nom,String email){
        if (nom==null || nom.isBlank()){
            throw new IllegalArgumentException("Le nom ne peut pas etre vide ni null");
        }
        if (email==null || email.isBlank() || !email.contains("@")){
            throw new IllegalArgumentException("L'email est invalide");
        }
        this.nom=nom;
        this.email=email;
    }

    public String getNom(){
        return nom;
    }
    public String getEmail(){
        return email;
    }
    public abstract String role();

    public String toString(){
        return  " Nom: " + this.nom + " Email: " + this.email;
    }

    public String identite(){
        return "La personne s'appelle " + nom + " et son email est: " + email ;
    }

    public abstract String Contact();

    public final String carte(){

        return "ROLE: " + role() + "\n" +
                "IDENTITE: " + identite() + "\n" +
                "CONTACT: " + Contact();

    }











}
