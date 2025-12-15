import enumeration.typeFormule;

public class AssuranceSante {

    private typeFormule formule;
    private  int nbBeneficiaires;

    public AssuranceSante(typeFormule formule, int nbBeneficiaires) {
        this.formule = formule;
        this.nbBeneficiaires = nbBeneficiaires;
    }
    public typeFormule getFormule() {
        return formule;
    }
    public int getNbBeneficiaires() {
        return nbBeneficiaires;
    }
}
