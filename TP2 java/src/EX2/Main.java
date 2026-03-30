package EX2;

public class Main {
    public static void main(String[] args){
// Création de deux nombres complexes
        Complexe Z1 = new Complexe(3, 4);  // 3 + 4i
        Complexe Z2 = new Complexe(1, 2);  // 1 + 2i

        // Affichage des nombres complexes
        Z1.Afficher();  // Affiche Z1
        Z2.Afficher();  // Affiche Z2

        // Addition de Z1 et Z2
        Complexe Z3 = Z1.Plus(Z2);
        Z3.Afficher();  // Affiche Z3

        // Soustraction de Z1 et Z2
        Complexe Z4 = Z1.Moins(Z2);
        Z4.Afficher();  // Affiche Z4
    }
}
