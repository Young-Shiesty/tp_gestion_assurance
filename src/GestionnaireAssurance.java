import entity.Assurance;

public class GestionnaireAssurance {


    public  void afficherInfos(Assurance a){
        System.out.println("Type"+a.getTypeAssurance()+" avec une prime de " +a.calculerPrime());
    }

    public  void afficherInfos(Assurance[] assurances){
        for(Assurance ass : assurances){
            System.out.println(" Type :"+ass.getTypeAssurance()+" "+ass.toString());
        }
    }
public  void afficherInfos(Assurance[] assurances, String typeFiltre){

    for(Assurance ass : assurances){
        if(ass.getTypeAssurance().equalsIgnoreCase(typeFiltre)){
            System.out.println(ass.toString());
        }
    }
}
public  double calculerChiffreAffaires(Assurance[] assurances){
    double totalprime=0;
    for(Assurance ass : assurances){
        totalprime += ass.calculerPrime();
    }
    return totalprime ;
}

}
