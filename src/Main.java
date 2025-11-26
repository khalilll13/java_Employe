//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        SocieteArrayList list = new SocieteArrayList();

        Employe e = new Employe(1,"Mahmoud","Messadi","Marketing", 10);
        list.ajouterEmploye(e);

        Employe e1 = new Employe(2,"Salim","Ben Brahim","Sales", 69);
        list.ajouterEmploye(e1);

        Employe e2 = new Employe(3,"Khalil","Elmnari","Marketing", 99);
        list.ajouterEmploye(e2);

        Employe e3 = new Employe(4,"Myriam","Bouziri","Sales", 22);
        list.ajouterEmploye(e3);

        list.rechercheParDepartement("Marketing");

        //test map prosit 11
        AffectationHashMap aff = new AffectationHashMap();

        Employe e4 = new Employe(1, "mahmoud","mahmoud","Marketing", 10);
        Employe e5 = new Employe(2, "khalil", "khalil", "Sales", 13);
        Employe e6 = new Employe(3, "Myriam","Myriam" , "Sales", 22);

        Departement d1 = new Departement(10, "Informatique", 30);
        Departement d2 = new Departement(20, "Finance", 15);

        // Ajout
        aff.ajouterEmployeDepartement(e4, d1);
        aff.ajouterEmployeDepartement(e5, d1);
        aff.ajouterEmployeDepartement(e6, d2);

        aff.afficherEmployesEtDepartements();

        aff.ajouterEmployeDepartement(e1, d2);
        aff.afficherEmployesEtDepartements();

        System.out.println(aff.trierMap());
    }

    }