package tp5;

public class TestAbonnements {

    public static void main(String[] args) {

        Abonnement[] abonnements = {
            new AbonnementVideo("Netflix", 100, 4, true, true),
            new AbonnementMusique("Spotify", 80, 3, 25, true),
            new AbonnementJeux("Xbox", 120, 2, 60, 45)
        };

        System.out.println("========== ABONNEMENTS ==========");
        for (Abonnement ab : abonnements) {
            ab.afficherInfos();
            System.out.println("----------------------------");
        }

        Reducible[] reducibles = {
            new AbonnementVideo("Netflix Basic", 70, 1, true, false),
            new AbonnementMusique("Deezer", 60, 2, 15, false)
        };

        System.out.println("========== REDUCTIONS ==========");
        for (Reducible r : reducibles) {
            System.out.println("-- Reduction 20% --");
            System.out.println("Eligible : " + r.estEligibleReduction(20));
            System.out.println("Cout : " + r.appliquerReduction(20) + " DH");

            System.out.println("-- Reduction 50% --");
            System.out.println("Eligible : " + r.estEligibleReduction(50));
            System.out.println("Cout : " + r.appliquerReduction(50) + " DH");
            System.out.println("----------------------------");
        }
    }
}