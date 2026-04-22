package tp5;

public abstract class Abonnement {

    private String nom;
    private double prixBase;
    private int nbProfils;

    public Abonnement(String nom, double prixBase, int nbProfils) {
        this.nom = nom;
        if (prixBase <= 0) {
            this.prixBase = 5.0;
        } else {
            this.prixBase = prixBase;
        }
        if (nbProfils <= 0) {
            this.nbProfils = 1;
        } else {
            this.nbProfils = nbProfils;
        }
    }

    public String getNom() { return nom; }
    public double getPrixBase() { return prixBase; }
    public int getNbProfils() { return nbProfils; }

    public void setNom(String nom) { this.nom = nom; }
    public void setPrixBase(double p) { if (p > 0) prixBase = p; }
    public void setNbProfils(int n) { if (n > 0) nbProfils = n; }

    public boolean estPartageFamilial() {
        return nbProfils >= 3;
    }

    public void afficherInfos() {
        System.out.println("Nom : " + nom);
        System.out.println("Prix de base : " + prixBase + " DH");
        System.out.println("Nb Profils : " + nbProfils);
        System.out.println("Partage familial : " + estPartageFamilial());
        System.out.println("Cout mensuel : " + calculerCoutMensuel() + " DH");
        System.out.println("Score satisfaction : " + calculerScoreSatisfaction());
    }

    public abstract double calculerCoutMensuel();
    public abstract int calculerScoreSatisfaction();
}