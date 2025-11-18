import java.util.*;

public class DepartementHashSet implements IDepartement<Departement>{
    Set<Departement> Departements = new HashSet<>();

    @Override
    public void ajouterDepartement(Departement d) {
        Departements.add(d);
    }

    @Override
    public boolean rechercherDepartement(String nomDepartement) {
        for (Departement d : Departements) {
            if (d.getNomDepartement().equals(nomDepartement)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rechercherDepartement(Departement d) {
        return Departements.contains(d);
    }

    @Override
    public void supprimerDepartement(Departement d) {
        Departements.remove(d);
    }

    @Override
    public void afficherDepartement() {
        for (Departement d : Departements) {
            System.out.println(d);
        }
    }

    @Override
    public void trierDepartementsParId() {
        TreeSet<Departement> departementTreeSet = new TreeSet<>(Departements);
        System.out.println(departementTreeSet);
    }

    @Override
    public void trierDepartementsParNomEtNombreEmployes() {
        TreeSet<Departement> departementTreeSet = new TreeSet<>((new NomComparator()).thenComparing(new NombreEmployeComparator()));
        departementTreeSet.addAll(Departements);
        System.out.println(departementTreeSet);

    }
}
