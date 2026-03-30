package EX1;

public class Rectangle {

    // 1. Attributs
    private double longueur;
    private double largeur;

    // 3. Constructeur
    public Rectangle(double longueur, double largeur) {
            this.longueur = longueur;
            this.largeur = largeur;
    }

    // 2. Getters et Setters
    public double getLongueur() {
        return longueur;
    }

    public void setLongueur(double longueur) {
            this.longueur = longueur;
    }

    public double getLargeur() {
        return largeur;
    }

    public void setLargeur(double largeur) {
            this.largeur = largeur;

    }

    // 5. Méthode Périmètre
    public double perimetre() {
        return 2 * (longueur + largeur);
    }

    // 6. Méthode Aire
    public double aire() {
        return longueur * largeur;
    }

    // 7. Méthode EstCarre
    public boolean estCarre() {
        return longueur == largeur;
    }

    // 8. Méthode AfficherRectangle
    public void afficherRectangle() {
        System.out.println(
                "Longueur : " + + longueur + " - Largeur : " + largeur + " - Périmètre : " + perimetre() +
                " - Aire : " + aire() +
                " - " + (estCarre() ? "Il s’agit d’un carré" : "Il ne s’agit pas d’un carré")
        );
    }

}