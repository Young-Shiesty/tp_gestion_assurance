import entity.Assurance;

public class AssuranceVie extends Assurance {

    private int ageAssure;
    private double capitalGaranti;
    private String beneficiare;

    public AssuranceVie(int ageAssure,double capitalGaranti,String beneficiare,String nomClient, double montantCotisation) {
        super(nomClient, montantCotisation);
        this.ageAssure=ageAssure;
        this.beneficiare=beneficiare;
        this.capitalGaranti=capitalGaranti;
    }


    @Override
    public double calculerPrime() {
        return ((double)(getMontantCotisation()*(1 + ageAssure/100)*capitalGaranti/100000));
    }

    @Override
    public String getTypeAssurance() {
        return "AssuranceVie";
    }
}
