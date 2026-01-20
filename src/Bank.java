import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Bank {
    private String name;
    private List<Account> accounts = new ArrayList<>();
    private List<Client> clients = new ArrayList<>();

    public Bank(String name, List<Account> acount, List<Client> clients) {
        this.name = name;
        this.accounts = acount;
        this.clients = clients;
    }

    public Bank(String nameB) {
        name = nameB;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Account> getAcount() {
        return accounts;
    }

    public void setAcount(List<Account> acount) {
        this.accounts = acount;
    }


    Scanner sc = new Scanner(System.in);
    Random random = new Random();
// add client

    void addClient(String name, int age) {

        Client client = new Client(name, age);
        clients.add(client);
        System.out.println("Client " + client.getFullName() + " added");
    }

    // create account
    void creatAcount() {
        System.out.print("Enter your full name:");
        String name = sc.nextLine();

        for (Account act : accounts) {
            if (act.getClient().getFullName().equals(name)) {
                System.out.println(" this name is already exist.");
                return;
            }
        }

                System.out.print(" Enter your age :");
                int age = sc.nextInt();
                addClient(name, age);

                int accountNumber= random.nextInt(100000);

                Client client = new Client(name, age);
                clients.add(client);

               Account acc = new Account(
                accountNumber,
                0.0,
                LocalDate.now(),
                client
                 );

                   accounts.add(acc);
                // addAcc = new Account(accountNumber,LocalDate.now(),name, age);



              System.out.println("Welcome " + name + " your number account is " + accountNumber);
               System.out.println("Your account has been created.");





    }

    //deleteAccount
    void deleteAccount (){
        System.out.print("Numero de compte : ");
        int numAccount= sc.nextInt();
       Account toRemove = null;
        for (Account ac : accounts){
            if (ac.getNum_acc() == numAccount){
                toRemove = ac;
                break;
            }
        }
        if(toRemove != null){
            accounts.remove((toRemove));
            System.out.println(" Account removed successfully");
        }else {
            System.out.println(" Account introvable");
        }

    }

    // afficher les comptes
    void afficher(){

        if (accounts.size() == 0){
            System.out.println(" Aucun compte créé pour le moment");
        }else {
            for( Account  count : accounts){
                System.out.println(" Id "+ count.getNum_acc() + " full name "+ count.getClient().getFullName());
            }
        }


    }
    Account findAccount(int numAcc) {
        for (Account acc : accounts) {
            if (acc.getNum_acc() == numAcc) {
                return acc;
            }
        }
        return null;
    }

    public void deposer(int numAcc , double amount){
        Account acc = findAccount(numAcc);
        if(acc != null){
            acc.depot(amount);
            System.out.println("Depot effectue");
        }else {
            System.out.println("Compte introuvable");
        }
    }

    public void retirer(int numAcc, double amount){
        Account acc = findAccount(numAcc);
        if(acc != null){
            acc.retrait(amount);
            System.out.println(" Total montant :" + acc.getSold_intial());
        }else {
            System.out.println("Compte introuvable");
        }
    }
    public void consulterSold(int numAcc){
        Account acc=findAccount(numAcc);
        if(acc != null){
            acc.consultSolde();
        }else {
            System.out.println(" Compte introuvable");
        }
    }


    public void savingAccountt( int numAc){
        Account ac= findAccount(numAc);
        if(ac != null){
            if(ac instanceof SavingAccount){
                ((SavingAccount) ac).calcInterest();
            }else {
                System.out.println("Ce compte n'est pas un compte épargne.");
            }
        }else {
            System.out.println("Compte introuvable");
        }

    }
}