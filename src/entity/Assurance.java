package entity;

public  class Assurance {

    private   int id ;
    private  String numeroContrat ;
    private String nomClient ;
    private double montantCotisation;
    private static int compteurContrat = 0;

    public void setNomClient(String nomClient) {
        this.nomClient = nomClient;
    }

    public void setMontantCotisation(double montantCotisation) {
        this.montantCotisation = montantCotisation;
    }

    public int getId() {
        return id;
    }

    public Assurance(int id, String numeroContrat, String nomClient, double montantCotisation) {
        this.id = id;
        this.numeroContrat = numeroContrat;
        this.nomClient = nomClient;
        this.montantCotisation = montantCotisation;
    }

    public Assurance(String nomClient, double montantCotisation) {
        this.nomClient = nomClient;
        this.montantCotisation = montantCotisation;
        this.numeroContrat=genereNumcontrat();

    }

    public static int getCompteurContrat() {
        return compteurContrat;
    }

    public String getNumeroContrat() {
        return numeroContrat;
    }

    public String getNomClient() {
        return nomClient;
    }

    public double getMontantCotisation() {
        return montantCotisation;
    }

    public  double calculerPrime(){
        return 0;
    };
    public  String getTypeAssurance(){
        return "Assurance";
    };

    public double  calculerCoutTotal(int nbAnnees) {
    return nbAnnees*calculerPrime();
    }

    private String genereNumcontrat(){
        return String.format("ASS%04d",compteurContrat++);

    }
    @Override
    public String toString() {
        return "entity.Assurance{" +
                "numeroContrat='" + numeroContrat + '\'' +
                ", nomClient=" + nomClient+'\''+
                ", montantCotisation ='" +montantCotisation+ '}';
    }
    public static int getNombreContrats(){
        return compteurContrat;
    };
}