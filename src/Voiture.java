public class Voiture extends Vehicule{
    private int nb_portes;

    public Voiture(int nb_portes,String marque,String modele,int annee,boolean disponible){
        super(marque,modele,annee,disponible);
        this.nb_portes=nb_portes;
    }

    public int getNb_portes(){return nb_portes;}

    @Override
    public void afficher_Info() {
        System.out.println("-Marque: "+getMarque());
        System.out.println("-Modele: "+getModele());
        System.out.println("-Annee: "+getAnnee());
        System.out.println("-Disponibilité: "+isDisponible());
        System.out.println("-Nombres de portes: "+getNb_portes());
    }
}