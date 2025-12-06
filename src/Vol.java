public class Vol {
    //variables

    private String numero;
    private String destination;
    private String date_depart;
    private int nombre_siege_reserve;
    private int nombre_total_siege;
    //constructor
    public Vol(String num,String dest,String date ,int nbr_total){
        this.numero=num;
        this.destination=dest;
        this.date_depart=date;
        this.nombre_siege_reserve=0;
        this.nombre_total_siege=nbr_total;

    }

    public boolean estDisponible(){
        return nombre_total_siege > nombre_siege_reserve;
    }
    public void reserverSiege(){
        if (estDisponible()){
            nombre_siege_reserve++;
        }
    }
    public void affichier(){
        System.out.println("{Vol:\n numero:"+numero+"\n destination: "+destination+"\n date De Depart: "+date_depart+"\n nombre siege reserver: "+nombre_siege_reserve+" nombre siege total:"+nombre_total_siege);
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getDate_depart() {
        return date_depart;
    }

    public void setDate_depart(String date_depart) {
        this.date_depart = date_depart;
    }

    public int getNombre_siege_reserve() {
        return nombre_siege_reserve;
    }

    public void setNombre_siege_reserve(int nombre_siege_reserve) {
        this.nombre_siege_reserve = nombre_siege_reserve;
    }

    public int getNombre_total_siege() {
        return nombre_total_siege;
    }

    public void setNombre_total_siege(int nombre_total_siege) {
        this.nombre_total_siege = nombre_total_siege;
    }
}
