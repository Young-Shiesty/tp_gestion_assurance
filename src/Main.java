import entity.Assurance;
import repository.impl.AssuranceRepository;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        AssuranceRepository assuranceRepository = new AssuranceRepository();

//        assuranceRepository.insertAssurance(new Assurance("Mamadou",120000));
//        assuranceRepository.deleteAssurance(2) ;

//        System.out.println(assuranceRepository.getAssurance(1));

        /*List<Assurance> assurances = assuranceRepository.getAssurance();
        for(Assurance assurance: assurances){
            System.out.println(assurance);
        }*/

        Assurance assurance =assuranceRepository.get(1);
        assurance.setMontantCotisation(210001);
        assurance.setNomClient("Kalssss");
        assuranceRepository.update(assurance);

    }
}