package tdHeritageEx2;

public class EmployeResponsable extends Employe {
    private double heuresTravaillees;
    private double tarifHoraire;

    public EmployeResponsable(String nom) {
        this.nom = nom;
    }

    public EmployeResponsable(String nom, double heures, double tarif) {
        this.nom = nom;
        this.heuresTravaillees = heures;
        this.tarifHoraire = tarif;
    }

    @Override
    public void setInfosSalaire(double... infos) {
        if (infos.length >= 2) {
            this.heuresTravaillees = infos[0];
            this.tarifHoraire = infos[1];
        }
    }

    @Override
    public double calculerSalaire() {
        if (heuresTravaillees <= 39) {
            return heuresTravaillees * tarifHoraire;
        } else {
            return 39 * tarifHoraire + (heuresTravaillees - 39) * tarifHoraire * 1.5;
        }
    }
}
