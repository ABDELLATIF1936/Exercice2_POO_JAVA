import java.util.ArrayList;

public class CompagnieAerienne {
    private ArrayList<Vol> vols;

    public CompagnieAerienne(){
        this.vols=new ArrayList<>();
    }

    public void ajouterVol(Vol vol){
        vols.add(vol);
        System.out.println("vol ajouter !!");
    }

    public void affichierVols(){
        for (Vol v: vols){
            v.affichier();
        }
    }

    public boolean verifierDisponibiliteVol(String numeroVol){
        for (Vol v: vols){
            if (v.getNumero().equals(numeroVol)){
                return v.estDisponible() ;
            }
        }
        return false ;
    }
    public void ajouterReservation(Passager passager, String numeroVol) {
        Vol volTrouve = null;
        for (Vol vol : vols) {
            if (vol.getNumero().equals(numeroVol)) {
                volTrouve = vol;
                break;
            }
        }

        if (volTrouve == null) {
            System.out.println("Erreur: Vol " + numeroVol + " introuvable.");
            return;
        }

        if (!volTrouve.estDisponible()) {
            System.out.println("Erreur: Plus de sièges disponibles pour le vol " + numeroVol);
            return;
        }

        // Vérifier la compatibilité du type de réservation avec la disponibilité
        volTrouve.reserverSiege();
        Reservation reservation = new Reservation(passager, volTrouve);
        reservation.afficheReservation();
        System.out.println("Réservation ajoutée avec succès!");
    }
}

