public class Client {
    private String nom;
    private int id;

    public Client(String nom,int id){
        this.nom=nom;
        this.id=id;
    }

    public String getNom(){return nom;}

    public int getId(){return id;}

    public void infos(){
        System.out.println("Nom:"+getNom());
        System.out.println("Id: "+getId());

    }
}