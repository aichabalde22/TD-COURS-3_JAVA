package sn.aissatoubalde.l2gl.app.model;


import java.util.Objects;

//identité de Note = couple (etudiant.matricule, module.code)
public class Note {
    private final Etudiant etudiant;

    private final Module module;

    private double valeur;

    public Note(Etudiant etudiant, Module module, double valeur){
        if (etudiant==null || module==null){
            throw new IllegalArgumentException("La note concerne forcement un etudiant et module");
        }
        if (valeur<0 || valeur>20 ){
            throw new IllegalArgumentException("La note doit etre compris entre 0 et 20");
        }
        this.etudiant=etudiant;
        this.module=module;
        this.valeur=valeur;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Note note = (Note) o;
        return Objects.equals(etudiant, note.etudiant) && Objects.equals(module, note.module);
    }

    @Override
    public int hashCode() {
        return Objects.hash(etudiant, module);
    }

    public Etudiant getEtudiant(){
        return etudiant;
    }

    public Module getModule(){
        return module;
    }

    public void setValeur(double valeur){
        this.valeur=valeur;
    }

    public boolean estValidee(){
        if (valeur>=10){
            return true;
        }else{
            return false;
        }
    }

    public String mention(){
        if (valeur<=9){
            return "Ajourne";
        }else if(valeur >9 && valeur<12){
            return "Passable";
        }else if (valeur >=12 && valeur <=13){
            return "Assez Bien";
        }else if(valeur >13 && valeur<=16){
            return "Bien";
        }else{
            return "Tres Bien";
        }
    }









}
