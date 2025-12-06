public class Main {
    public static void main(String[] args) {
        System.out.println("=== Système de Gestion de Réservations Aériennes ===\n");

        // Créer une compagnie aérienne
        CompagnieAerienne compagnie = new CompagnieAerienne();

        // Créer et ajouter des vols
        Vol vol1 = new Vol("AF123", "Paris", "2024-12-15", 150);
        Vol vol2 = new Vol("AF456", "New York", "2024-12-20", 200);
        Vol vol3 = new Vol("AF789", "Tokyo", "2024-12-25", 180);

        compagnie.ajouterVol(vol1);
        compagnie.ajouterVol(vol2);
        compagnie.ajouterVol(vol3);

        // Afficher tous les vols
        compagnie.affichierVols();

        // Créer des passagers de différents types
        PassagerEconomique passager1 = new PassagerEconomique("Ahmed Alami", "P123456");
        PassagerBusiness passager2 = new PassagerBusiness("Fatima Bennis", "P789012");
        PassagerPremiere passager3 = new PassagerPremiere("Mohammed Idrissi", "P345678");

        // Ajouter des réservations
        System.out.println("\n=== Ajout de Réservations ===");
        compagnie.ajouterReservation(passager1, "AF123");
        compagnie.ajouterReservation(passager2, "AF456");
        compagnie.ajouterReservation(passager3, "AF789");

        // Vérifier la disponibilité d'un vol
        System.out.println("\n=== Vérification de Disponibilité ===");
        String numeroVolTest = "AF123";
        boolean disponible = compagnie.verifierDisponibiliteVol(numeroVolTest);
        System.out.println("Vol " + numeroVolTest + " disponible: " + (disponible ? "Oui" : "Non"));

        // Afficher les vols après réservations
        compagnie.affichierVols();

        // Test de réservation sur vol complet
        System.out.println("\n=== Test de Vol Complet ===");
        Vol volComplet = new Vol("AF999", "Londres", "2024-12-30", 1);
        compagnie.ajouterVol(volComplet);
        compagnie.ajouterReservation(new PassagerEconomique("Test 1", "P111111"), "AF999");
        compagnie.ajouterReservation(new PassagerEconomique("Test 2", "P222222"), "AF999"); // Devrait échouer
    }
}