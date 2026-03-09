package sn.aissatoubalde.l2gl.app.model;

import java.util.Objects;

//dentité de Etudiant = matricule uniquement
public final class Etudiant extends Personne implements Affichable,Identifiable{
    private final String matricule;
    private String telephone;
    public Etudiant(String nom,String email, String matricule){
        super(nom,email);
        if (matricule.isBlank() ){
            throw new IllegalArgumentException("Le matricule ne peut pas etre vide");
        }
        this.matricule=matricule;
    }

    public String toString(){
        return  super.toString() + " Matricule: " + this.matricule + " Telephone: " + this.telephone;
    }

    public Etudiant(String nom,String email, String matricule, String telephone){
        super(nom,email);
        if (matricule.isBlank() ){
            throw new IllegalArgumentException("Le matricule ne peut pas etre vide");
        }
        if (telephone.isEmpty()){
            throw new IllegalArgumentException("Le telephone ne peut pas etre vide");
        }
        this.matricule=matricule;
        this.telephone=telephone;
    }
    @Override
    public  String Contact(){
        return telephone;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Etudiant etudiant = (Etudiant) o;
        return Objects.equals(matricule, etudiant.matricule);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(matricule);
    }

    public String getMatricule(){
        return matricule;
    }

    @Override
    public String role(){
        return "Etudiant"; //retourne nom de la classe
    }

    //redefinition avec override
    @Override
    public String identite(){
        return  super.identite() + " avec un matricule de " + matricule;//"Le personne s'appelle " + getNom() + " , son email est: " + getEmail() + "et son matricule = " + matricule;
    }

    //surcharge avec overload
    public String identite(String prefixe){
        return   prefixe + super.identite() + matricule;//"Le personne s'appelle " + getEmail() + " et son email est: " + getEmail() + " et son prefixe est= " + prefixe ;
    }
    @Override
    public String afficher(){
        return "Nom etudiant = " + getNom() + " de Matricule = " + matricule;
    }

    @Override
    public  String identifiant(){
        return matricule;
    }

}
