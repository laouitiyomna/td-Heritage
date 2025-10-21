package tdHeritageEx2;

public class Paie {
    public static void main(String[] args) {
        Employe[] employes = new Employe[6];

        employes[0] = new EmployeOrdinaire("Mohamed");
        ((EmployeOrdinaire) employes[0]).setInfosSalaire(42, 10);

        employes[1] = new EmployeResponsable("Fatma", 45, 12);

        employes[2] = new Commerciaux("Ali", 500, 20000);
        employes[3] = new Commerciaux("Sarra", 600, 15000);
        employes[4] = new Commerciaux("Amine", 550, 25000);

        employes[5] = new EmployeOrdinaire("Hichem", 38, 11);

        for (Employe e : employes) {
            System.out.println(e.getNom() + " gagne " + e.calculerSalaire() + " D");
        }
    }
}
