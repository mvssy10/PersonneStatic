public class Personne {

    // Compteur STATIQUE : partagé par TOUS les objets de la classe
    public static int nbInstances;

    // Compteur NON-STATIQUE : propre à CHAQUE objet
    public int nbLocal;

    // Constructeur : incrémente les deux compteurs à chaque création
    public Personne() {
        nbInstances++;
        nbLocal++;
    }
}