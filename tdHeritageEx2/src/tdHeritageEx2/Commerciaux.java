package tdHeritageEx2;

public class Commerciaux extends Employe {
    private double salaireFixe;
    private double chiffreAffaires;

    public Commerciaux(String nom) {
        this.nom = nom;
    }

    public Commerciaux(String nom, double salaireFixe, double chiffreAffaires) {
        this.nom = nom;
        this.salaireFixe = salaireFixe;
        this.chiffreAffaires = chiffreAffaires;
    }

    @Override
    public void setInfosSalaire(double... infos) {
        if (infos.length >= 2) {
            this.salaireFixe = infos[0];
            this.chiffreAffaires = infos[1];
        }
    }

    @Override
    public double calculerSalaire() {
        return salaireFixe + 0.01 * chiffreAffaires;
    }
}
