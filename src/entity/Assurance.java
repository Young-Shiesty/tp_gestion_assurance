package entity;

public abstract  class Assurance {

    private  String numeroContrat ;
    private String nomClient ;
    private double montantCotisation;

    private static int compteurContrat = 0;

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

    public abstract double calculerPrime();
    public abstract String getTypeAssurance();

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