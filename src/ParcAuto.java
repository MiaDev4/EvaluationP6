import java.util.Collections;
import java.util.List;

public class ParcAuto {
    List<Vehicule> vehicules;
    public ParcAuto(List<Vehicule> vehicules){
        this.vehicules= vehicules;
    }

    public List<Vehicule> getVehicules(){return vehicules;}

    public void ajouter_Vehicule(Vehicule v){
        vehicules.add(v);
    }
    public void lister_Disponible(){
        for (int i = 0;i< vehicules.size();i++){
            Vehicule v = vehicules.get(i);
            if (v.est_Disponible()){
                v.afficher_Info();
            } else if (vehicules.isEmpty()) {
                System.out.println("Pas de vehicule disponible");

            }
        }
    }
    public void rechercher(String modele){
        for (int i =0;i< vehicules.size();i++){
            Vehicule v = vehicules.get(i);
            if (modele== v.getModele()){
                v.afficher_Info();
            }else
                System.out.println("Vehicule avec le modele "+modele+" n'existe pas");
        }
    }
}