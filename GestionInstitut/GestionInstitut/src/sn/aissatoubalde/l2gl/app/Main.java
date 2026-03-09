package sn.aissatoubalde.l2gl.app;
import sn.aissatoubalde.l2gl.app.model.*;
import sn.aissatoubalde.l2gl.app.model.Module;
import sn.aissatoubalde.l2gl.app.model.Enseignant;



public class Main {
    public static void main(String[] args) {
        Etudiant p = new Etudiant("Diene","mouha@gmail.com","A000");
        Etudiant p1 = new Etudiant("Diop","anta@gmail.com","A000");
       // p.identite("X") ne fonctionne pas car identite(string prefixe) n'est pas dans Personne

        Affichable[] elements ={
                new Etudiant("Baldé","aissatou@gmail.com","Etu001"),
                new Etudiant("Ndoye","awa@gmail.com","Etu002"),
                new Module("MDL01","Algo"),
                new Module("MDL02","Maths")
        };
        for (Affichable a : elements){
            System.out.println(a.afficher());
        }

        Note n1 = new Note(new Etudiant("Baldé","aissatou@gmail.com","Etu001"), new Module("MDL01","Algo"),13);
        Note n2 = new Note(new Etudiant("Ndoye","awa@gmail.com","Etu002"), new Module("MDL02","Maths"),6);
        Note n3 = new Note(new Etudiant("Diene","mouha@gmail.com","Etu003"), new Module("MDL03","Anglais"),19);
        Note n4 = new Note(new Etudiant("Ndiaye","seydina@gmail.com","Etu003"), new Module("MDL03","Anglais"),11);


        System.out.println("---------Validation et Mention--------");

        if (n1.estValidee()){
            System.out.println( n1.getEtudiant().afficher() + " a Validee" + " avec la mention: " + n1.mention());
        }else{
            System.out.println( n1.getEtudiant().afficher() + " n'a pas Validee");
        }
        if (n2.estValidee()){
            System.out.println( n2.getEtudiant().afficher() + " a Validee" + " avec la mention: " + n2.mention());
        }else{
            System.out.println( n2.getEtudiant().afficher() + " n'a pas Validee");
        }
        if (n3.estValidee()){
            System.out.println( n3.getEtudiant().afficher() + " a Validee" + " avec la mention: " + n3.mention());
        }else{
            System.out.println( n3.getEtudiant().afficher() + " n'a pas Validee");
        }

        System.out.println("---------EQUALS && HASHCODE--------");

        System.out.println(p.equals(p1));
        System.out.println(p.hashCode() == p1.hashCode());
        System.out.println(n3.equals(n4));

        Etudiant p3 = new Etudiant("Diaxate","papi@gmail.com","A003","7700009988");
        Personne p4 = new Enseignant("Faye","youssou@gmail.com","A004" , "770334422");
        Etudiant p5 = new Etudiant("Diallo","diomayye@gmail.com","A005","771111111");

        System.out.println(p3.carte());
        System.out.println(p4.carte());

        Module m1=new Module("M999","Java");
        Module m2=new Module("M1000","Algo");


        Duo<Module, Double> ModuleNote=new Duo<>(m1,12.5);
        System.out.println("Module + Note : " + ModuleNote);

        Duo<String, Etudiant> StringEtudiant= new Duo<>("Cle" , p3);
        System.out.println("String + Etudiant : " + StringEtudiant);

        Duo<Etudiant, String> StringEtu= new Duo<>( p3,"Cle" );
        System.out.println("String + Etudiant : " + StringEtu);

        System.out.println(StringEtudiant.equals(StringEtu));


        Etudiant[] tabEtudiants= {p3,p5};
        Module[] tabModules={m1,m2};
        String[] tabMots= {"Java","L2GL",null,"App"};

        int indexEtu= TableauxUtils.indexOf(tabEtudiants,p3);
        System.out.println("Index de l'Etudiant p3: " + indexEtu);

        int indexMod= TableauxUtils.indexOf(tabModules,m2);
        System.out.println("Index du Module m1 : " + indexMod);

        int indexAbsent=TableauxUtils.indexOf(tabMots,"Python");
        System.out.println("Python est il dans tabMots: " + indexAbsent);

        int indexNull=TableauxUtils.indexOf(tabMots,null);
        System.out.println("Index du Null dans tabMots est : " + indexNull);


        Registre<Etudiant> regEtu = new Registre<>(5);
        regEtu.ajouter(p);
//        regEtu.ajouter(p1); provoque une erreur car matricule deja existant

        Etudiant trouve = regEtu.chercherParId("A000");
        System.out.println("Nom Etudiant trouvé : " + trouve.getNom());

        Registre<Module> regMod = new Registre<>(10);
        regMod.ajouter(m1);

        System.out.println("Nombre de modules dans le tableau: " + regMod.taille());




















    }
}
