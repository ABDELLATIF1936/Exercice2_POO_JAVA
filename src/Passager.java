abstract class Passager {
    private String nom;
    private String numero_passeport;
    private String classReservation;

    public Passager(String nom, String num, String classR) {
        this.nom = nom;
        this.numero_passeport = num;
        this.classReservation = classR;
    }

    public abstract float calculerPrix();

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getClassReservation() {
        return classReservation;
    }

    public void setClassReservation(String classReservation) {
        this.classReservation = classReservation;
    }

    public String getNumero_passeport() {
        return numero_passeport;
    }

    public void setNumero_passeport(String numero_passeport) {
        this.numero_passeport = numero_passeport;
    }
}

class PassagerEconomique extends Passager{
    public PassagerEconomique(String nom,String passport){
        super(nom,passport,"Economique");
    }
    public float calculerPrix(){
        return 100.0f ;
    }

    }

class PassagerBusiness extends Passager{
    public PassagerBusiness(String nom,String passport){
        super(nom,passport,"Business");
    }
    public float calculerPrix(){
        return 200.0f ;
    }

}

class PassagerPremiere extends Passager{
    public PassagerPremiere(String nom,String passport){
        super(nom,passport,"Premiere");
    }
    public float calculerPrix(){
        return 300.0f ;
    }

}


