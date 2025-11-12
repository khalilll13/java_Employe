import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SocieteArrayList implements IGestion<Employe>, IRechercheAvancee<Employe> {

    private ArrayList<Employe> employes = new ArrayList<>();

    @Override
    public void  ajouterEmploye(Employe e){
        employes.add(e);
    }

    @Override
    public boolean rechercherEmploye(String nom){
        for(Employe e : employes){
            if(e.getNom().equals(nom)){
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rechercherEmploye(Employe e){
        return rechercherEmploye(e.getNom());
    }

    @Override
    public void supprimerEmploye(Employe e){
        employes.remove(e);
    }

    @Override
    public void displayEmploye(){
        for(Employe e : employes){
            System.out.println(e.toString());
        }
    }

    @Override
    public void trierEmployeParId(){
        Collections.sort(employes);
    }

    @Override
    public void trierEmployeParNomDepartementEtGrade(){
        Collections.sort(employes, new DepartementComparator().thenComparing(new GradeComparator()));
    }

    @Override
    public List<Employe> rechercheParDepartement(String nomDepartement){
        List<Employe> res = new ArrayList<>();
        for(Employe e : employes){
            if(e.getNomDepartement().equals(nomDepartement)){
                res.add(e);
            }
        }
        return res;
    }
}
