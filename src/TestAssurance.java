import entity.Assurance;
import entity.AssuranceAuto;
import entity.AssuranceHabitation;
import enumeration.AssuranceEnum;

public class TestAssurance {

    public static void main(String[] args)  {
        Assurance[] ass = new Assurance[5];

        ass[0] = new AssuranceAuto ("A1",1200,200,"Mamadou",2300);
        ass[1] = new AssuranceAuto("A2",2300,200,"Jean",2900);
        ass[2] = new AssuranceHabitation("Karack",2300,true,"Mamadou",2300);
        ass[3] = new AssuranceVie(34,1800,"Adulte","Moussa",8300);
        ass[4] = new AssuranceVie(20,1200,"Jeune","Mamadou",2300);

        GestionnaireAssurance gestionnaireAssurance = new GestionnaireAssurance();
        System.out.println("Affichage individuel avec prime :");
        gestionnaireAssurance.afficherInfos(ass[2]);

        System.out.println("Affichage global :");
        gestionnaireAssurance.afficherInfos(ass);

        System.out.println("Affichage filtré par type ");
        gestionnaireAssurance.afficherInfos(ass, AssuranceEnum.habitat.label);

        System.out.println("Affichage du nombre total de contrats :" + Assurance.getNombreContrats());

        System.out.println("Affichage du chiffre d'Affaire :"+gestionnaireAssurance.calculerChiffreAffaires(ass));

        for(Assurance assurance : ass){
            System.out.println("Prime est :" +assurance.calculerPrime());
        }
    }
}

