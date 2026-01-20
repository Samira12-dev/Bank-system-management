import java.time.LocalDate;
import java.util.Date;

public class SavingAccount extends Account{
    private double taux_interes ;


    public SavingAccount(int num_acc, double sold_intial, LocalDate date_open, double taux_interes,Client client) {
        super(num_acc, sold_intial, date_open, client);
        this.taux_interes = taux_interes;
    }

    public double getInteres() {
        return taux_interes;
    }

    public void setInteres(double interes) {
        this.taux_interes = interes;
    }

    // clc
    public void calcInterest(){
        double sold_interes = getSold_intial() * taux_interes / 100;
       setSold_intial(getSold_intial() + sold_interes);
        System.out.println("Intérêts appliqués : " + taux_interes + " | Nouveau solde : " + getSold_intial());
    }

}
