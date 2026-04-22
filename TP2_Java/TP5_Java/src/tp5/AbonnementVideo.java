package tp5;

public class AbonnementVideo extends Abonnement implements Reducible {

    private boolean optionHD;
    private boolean option4K;

    public AbonnementVideo(String nom, double prixBase, int nbProfils,
                           boolean optionHD, boolean option4K) {
        super(nom, prixBase, nbProfils);
        this.optionHD = optionHD;
        this.option4K = option4K;
    }

    public double calculerCoutMensuel() {
        double cout = getPrixBase();
        if (optionHD) cout += 10;
        if (option4K) cout += 20;
        return cout;
    }

    public int calculerScoreSatisfaction() {
        int score = 60;
        if (optionHD) score += 10;
        if (option4K) score += 20;
        if (getNbProfils() >= 4) score += 10;
        if (score > 100) score = 100;
        return score;
    }

    public double appliquerReduction(double pourcentage) {
        if (!estEligibleReduction(pourcentage)) {
            System.out.println("Reduction refusee !");
            return calculerCoutMensuel();
        }
        return calculerCoutMensuel() * (1 - pourcentage / 100);
    }

    public boolean estEligibleReduction(double pourcentage) {
        return pourcentage <= 30;
    }
}