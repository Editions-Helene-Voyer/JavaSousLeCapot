package ca.editions.helene.voyer.java.sous.le.capot;

public class SolutionTableauDynamique {
    TableauDynamique<Integer> tableau = new TableauDynamique<>();

    public void ajouterElement(Integer element) {
        tableau.ajouter(element);
    }

    public Integer obtenirElement(int index) {
        return tableau.obtenir(index);
    }

    public Integer supprimerElement(int index) {
        return tableau.supprimer(index);
    }

    public static void main(String[] args) {
        SolutionTableauDynamique solution = new SolutionTableauDynamique();
        solution.ajouterElement(1);
        solution.ajouterElement(2);
        solution.ajouterElement(3);
        System.out.println("obtenir premier element : " + solution.obtenirElement(0));
        System.out.println("supprimer element a l'index 1 : " + solution.supprimerElement(1));
    }
}
