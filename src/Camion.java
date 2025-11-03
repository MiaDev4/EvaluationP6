public class Camion extends Vehicule{
    private float capacite;

    public Camion(float capacite,String marque,String modele,int annee,boolean disponible){
        super(marque,modele,annee,disponible);
        this.capacite=capacite;
    }

    public float getCapacite(){return capacite;}

    @Override
    public void afficher_Info() {
        System.out.println("-Marque: "+getMarque());
        System.out.println("-MOdele: "+getModele());
        System.out.println("-Annee: "+getAnnee());
        System.out.println("-Disponibilité: "+isDisponible());
        System.out.println("-Capacité: "+getCapacite());
    }
}