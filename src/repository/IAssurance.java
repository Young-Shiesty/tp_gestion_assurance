package repository;

import entity.Assurance;

import java.util.List;

public interface IAssurance {

    public List<Assurance> getAssurance();
    public void insertAssurance(Assurance assurance);
    public void deleteAssurance(int assurance);
    public Assurance getAssurance(int id);
    public void updateAssurance(Assurance assurance);

}
