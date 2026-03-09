package sn.aissatoubalde.l2gl.app.model;

public class Registre<T extends Identifiable>  {
    private final T[] elements;
    private int taille;
    private int nbElements = 0; // Pour suivre le nombre d'objets ajoutés

    @SuppressWarnings("unchecked") // ignore les avertissements liés aux opérations non vérifiées
    public Registre(int taille) {
        // On crée un tableau d'Object que l'on cast en T[]
        // C'est nécessaire car Java efface les types génériques à l'exécution.
        this.elements = (T[]) new Identifiable[taille];
    }

    public void ajouter(T e) {
        if (e == null) return; // Refuse null

        // Vérifier les doublons d'identité
        if (chercherParId(e.identifiant()) != null) {
            System.out.println("Erreur : Identifiant déjà présent !");
            return;
        }

        if (nbElements < elements.length) {
            elements[nbElements++] = e;
        }
    }
    public T chercherParId(String id) {
        if (id == null) return null;

        for (int i = 0; i < nbElements; i++) {
            // On compare les IDs via equals
            if (id.equals(elements[i].identifiant())) {
                return elements[i];
            }
        }
        return null; // Retourne null si absent
    }

    public int taille() {
        return nbElements;
    }
}
