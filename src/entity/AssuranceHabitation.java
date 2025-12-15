package entity;


public class AssuranceHabitation extends Assurance{

    private String adresse;
    private double supeficie;
    private boolean zoneRisque;

    public AssuranceHabitation(String adresse,double supeficie,boolean zoneRisque,String nomClient, double montantCotisation) {
        super(nomClient, montantCotisation);
        this.adresse = adresse;
        this.supeficie=supeficie;
        this.zoneRisque=zoneRisque;
    }

    @Override
    public double calculerPrime() {
        return getMontantCotisation() * (1 + supeficie/1000) * (zoneRisque ? 1.3 : 1.0);
    }

    @Override
    public String getTypeAssurance() {
        return "entity.AssuranceHabitation";
    }
}
