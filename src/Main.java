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

    }
}