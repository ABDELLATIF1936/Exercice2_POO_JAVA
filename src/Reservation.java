public class Reservation {
    private  Passager passager;
    private Vol vol;

    public Reservation( Passager p,Vol v){
        this.passager=p;
        this.vol=v;
    }
    public float calculerPrix(){
        return passager.calculerPrix();
    }

    public  void afficheReservation(){
        System.out.println("\n=== Détails de la Réservation ===");
        System.out.println("Passager: "+passager.getNom());
        System.out.println("Passeport: "+passager.getNumero_passeport());
        System.out.println("Classe: "+passager.getClassReservation());
        System.out.println("vol: "+vol.getNumero());
        System.out.println("prix: "+ calculerPrix() +"$");
        System.out.println("================================\n");
    }
}
