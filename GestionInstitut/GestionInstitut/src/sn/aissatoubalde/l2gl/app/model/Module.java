package sn.aissatoubalde.l2gl.app.model;

import java.util.Objects;

//identité de Module = code uniquement
public class Module implements Affichable,Identifiable{
    private final String code ;
    private String libelle;

    public Module(String code, String libelle){
        if (code.isBlank() ){
            throw new IllegalArgumentException("Le code  ne peut pas etre vide");
        }
        this.code=code;
        if (libelle.isEmpty()){
            throw new IllegalArgumentException("Le libelle  ne peut pas etre vide");
        }
        this.libelle=libelle;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Module module = (Module) o;
        return Objects.equals(code, module.code);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(code);
    }

    @Override
    public String afficher(){
        return "Code du module: " + code + " et son libelle = " + libelle;
    }

    @Override
    public String toString(){
        return "Code Module : " + this.code + " , " + "Nom: " + this.libelle ;
    }

    @Override
    public  String identifiant(){
        return "Code Module: " + code;
    }
}
