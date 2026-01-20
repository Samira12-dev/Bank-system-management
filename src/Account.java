import java.time.LocalDate;
import java.util.Scanner;

public class Account {
    private int num_acc;
    private double sold_intial;
    private LocalDate date_open;
    private Client client;


    public Account(int num_acc, double sold_intial, LocalDate date_open, Client client) {
        this.num_acc = num_acc;
        this.sold_intial = sold_intial;
        this.date_open = date_open;
        this.client = client;
    }

    public int getNum_acc() {
        return num_acc;
    }

    public void setNum_acc(int num_acc) {
        this.num_acc = num_acc;
    }

    public double getSold_intial() {
        return sold_intial;
    }

    public void setSold_intial(double sold_intial) {
        this.sold_intial = sold_intial;
    }

    public LocalDate getDate_open() {
        return date_open;
    }

    public void setDate_open(LocalDate date_open) {
        this.date_open = date_open;
    }
    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }


     public void depot( double amount){

         if(amount >0 ){
             sold_intial += amount;
         }else{
             System.out.println("Invalid amount");
         }
    }
      public void retrait(double amount){

          if(amount> sold_intial || amount<100){
              System.out.println(" montant insufficient");
          }else{
               sold_intial -= amount;
          }
    }
      void   consultSolde(){
       // return  sold_intial;
        System.out.println("Total montant :" + sold_intial);
    }


}
