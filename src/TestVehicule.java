public class TestVehicule {
    public static void main(String[] args) {
        Voiture v1= new Voiture(13,"Toyota","azer",1990,false);
        Voiture v2= new Voiture(13,"Toyota","azer",1990,false);
        Camion c1 = new Camion(23.3F,"Forge","appe",1990,true);
        Client client = new Client("Awa ndoye",1);
        Date date = new Date(12,9,2023);
        Date date1=new Date(23,12,2025);
        Location l = new Location(date,date1,v1,client);
        v1.afficher_Info();
        c1.afficher_Info();
        client.infos();
        l.afficher();



    }
}