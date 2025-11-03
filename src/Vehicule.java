public abstract  class Vehicule {
    private String marque;
    private String modele;
    private int annee;
    private boolean disponible;

    public Vehicule(String marque,String modele,int annee,boolean disponible){
        this.marque=marque;
        this.modele=modele;
        this.annee=annee;
        this.disponible=disponible;

    }

    public String getMarque(){return marque;}
    public String getModele(){return modele;}
    public int getAnnee(){return annee;}
    public boolean isDisponible(){return disponible;}

    public void setDisponible(boolean disponible){this.disponible = disponible;}

    public abstract void afficher_Info();

    public void louer(){
        setDisponible(false);
    }
    public void rendre(){
        setDisponible(true);
    }
    public boolean est_Disponible(){
        return isDisponible();
    }

}