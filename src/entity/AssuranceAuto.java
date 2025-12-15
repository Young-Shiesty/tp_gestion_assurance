package entity;


public final class AssuranceAuto extends Assurance{

    private String immatriculation;
    private int puissanceFiscale;
    private int bonusMalus;

    public AssuranceAuto(String immatriculation,int puissanceFiscale,int bonusMalus,String nomClient, double montantCotisation) {
        super(nomClient, montantCotisation);
        this.immatriculation=immatriculation;
        this.bonusMalus=bonusMalus;
        this.puissanceFiscale = puissanceFiscale;
    }


    @Override
    public double calculerPrime() {
        return ((double)(getMontantCotisation() * (1 + puissanceFiscale*0.05)*(bonusMalus/100)));
    }

    @Override
    public  String getTypeAssurance() {
        return "entity.AssuranceAuto";
    }
}
