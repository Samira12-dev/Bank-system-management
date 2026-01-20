import java.util.ArrayList;
import java.util.List;

public class Client extends Persone {
    private int numero_Cl;
    protected   static int count=0;
    private List<Account> acc;

    public Client(String fName, int ageP) {
        super( fName,  ageP);
        this.numero_Cl = count++;
        this.acc = new ArrayList<>();
    }

    public int getNumero_Cl() {
        return numero_Cl;
    }

    public void setNumero_Cl(int numero_Cl) {
        this.numero_Cl = numero_Cl;
    }

    public List<Account> getAcc() {
        return acc;
    }

    public void setAcc(List<Account> acc) {
        this.acc = acc;
    }
}
