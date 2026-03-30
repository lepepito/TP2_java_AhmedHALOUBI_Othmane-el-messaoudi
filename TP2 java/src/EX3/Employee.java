package EX3;

package EX3;

import java.time.LocalDate;
class Employe {
    private int matricule;
    private String nom;
    private String prenom;
    private DateFormat dateNaissance;
    private DateFormat dateEmbauche;
    private double salaire;

    // Constructeur
    public Employe(int matricule, String nom, String prenom, DateFormat dateNaissance, DateFormat dateEmbauche, double salaire) {
        this.matricule = matricule;
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.dateEmbauche = dateEmbauche;
        this.salaire = salaire;
    }

    // Getters et Setters
    public int getMatricule() { return matricule; }
    public void setMatricule(int matricule) { this.matricule = matricule; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public DateFormat getDateNaissance() { return dateNaissance; }
    public void setDateNaissance(DateFormat dateNaissance) { this.dateNaissance = dateNaissance; }

    public DateFormat getDateEmbauche() { return dateEmbauche; }
    public void setDateEmbauche(DateFormat dateEmbauche) { this.dateEmbauche = dateEmbauche; }

    public double getSalaire() { return salaire; }
    public void setSalaire(double salaire) { this.salaire = salaire; }

    // Méthode Age()
    public int Age() {
        int anneeActuelle = LocalDate.now().getYear();
        return anneeActuelle - dateNaissance.getAnnee();
    }

    // Méthode Anciennete()
    public int Anciennete() {
        int anneeActuelle = LocalDate.now().getYear();
        return anneeActuelle - dateEmbauche.getAnnee();
    }

    // Méthode AugmentationDuSalaire()
    public void AugmentationDuSalaire() {
        int anc = Anciennete();

        if (anc < 5) {
            salaire += salaire * 0.02;
        } else if (anc < 10) {
            salaire += salaire * 0.05;
        } else {
            salaire += salaire * 0.10;
        }
    }
    // Méthode AfficherEmploye()
    public void AfficherEmploye() {
        System.out.println("Matricule : " + matricule);
        System.out.println("Nom complet : " + nom + " " + prenom);
        System.out.println("Age : " + Age());
        System.out.println("Ancienneté : " + Anciennete());
        System.out.println("Salaire : " + salaire);
    }
}