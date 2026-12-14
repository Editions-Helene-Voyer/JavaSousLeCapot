package ca.editions.helene.voyer.java.sous.le.capot;

public class TableauDynamique<E> {

    private static final int CAPACITE_INITIALE_DEFAUT = 4;

    private Object[] elements;
    private int taille;

    public TableauDynamique() {
        this.elements = new Object[CAPACITE_INITIALE_DEFAUT];
        this.taille = 0;
    }

    public TableauDynamique(int capaciteInitiale) {
        if (capaciteInitiale <= 0) {
            throw new IllegalArgumentException("La capacité doit être supérieure à zéro.");
        }
        this.elements = new Object[capaciteInitiale];
        this.taille = 0;
    }

    public void ajouter(E element) {
        if (taille == elements.length) {
            agrandir();
        }
        elements[taille] = element;
        taille++;
    }

    @SuppressWarnings("unchecked")
    public E obtenir(int index) {
        verifierIndex(index);
        return (E) elements[index];
    }

    @SuppressWarnings("unchecked")
    public E supprimer(int index) {
        verifierIndex(index);
        E elementSupprime = (E) elements[index];

        // On décale tous les éléments suivants d'une case vers la gauche
        for (int i = index; i < taille - 1; i++) {
            elements[i] = elements[i + 1];
        }

        elements[taille - 1] = null; // Évite de garder une référence inutile en mémoire
        taille--;
        return elementSupprime;
    }

    public int taille() {
        return taille;
    }

    public int capacite() {
        return elements.length;
    }

    private void agrandir() {
        int nouvelleCapacite = elements.length + (elements.length / 2);
        if (nouvelleCapacite == elements.length) {
            nouvelleCapacite++; // Sécurité si la capacité initiale était de 1
        }

        Object[] nouveauTableau = new Object[nouvelleCapacite];
        for (int i = 0; i < taille; i++) {
            nouveauTableau[i] = elements[i];
        }
        elements = nouveauTableau;
    }

    private void verifierIndex(int index) {
        if (index < 0 || index >= taille) {
            throw new IndexOutOfBoundsException("Index : " + index + ", Taille : " + taille);
        }
    }
}