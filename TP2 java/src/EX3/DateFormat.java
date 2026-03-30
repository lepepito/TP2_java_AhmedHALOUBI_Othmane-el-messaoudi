package EX3;

class DateFormat {
    private int jour;
    private int mois;
    private int annee;

    public DateFormat(int jour, int mois, int annee) {
        this.jour = jour;
        this.mois = mois;
        this.annee = annee;
    }

    // Getters et Setters
    public int getJour() { return jour; }
    public void setJour(int jour) { this.jour = jour; }

    public int getMois() { return mois; }
    public void setMois(int mois) { this.mois = mois; }

    public int getAnnee() { return annee; }
    public void setAnnee(int annee) { this.annee = annee; }
}