public class Location {
    private Date date_debut;
    private  Date date_fin;
    private  Vehicule vehicule;
    private  Client client;

    public Location(Date date_debut,Date date_fin,Vehicule vehicule,Client client){
        this.date_debut=date_debut;
        this.date_fin=date_fin;
        this.vehicule=vehicule;
        this.client=client;
    }

    public Date getDate_debut(){return date_debut;}

    public Date getDate_fin(){return date_fin;}

    public Vehicule getVehicule(){return vehicule;}

    public Client getClient(){return client;}

    public void duree(){

    }

    public void afficher(){
        System.out.println("Date debut:"+getDate_debut());
        System.out.println("Date fin:"+getDate_fin());
        System.out.println("Vehicule:"+getVehicule());
        System.out.println("Client:"+getClient());
    }
}