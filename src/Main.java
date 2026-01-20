import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank("CIH");

//        void getAccount(){
//            Account account = bank.getAcount().stream().filter(a->a.getNum_acc() == numC).findFirst().get();
//        }

        Scanner sc = new Scanner(System.in);
        int  choix ;
        do{
            System.out.println(" ------------MENU BANQUE-----------");
            System.out.println("1 : Afficher les comptes");
            System.out.println("2 : Ajouter un client");
            System.out.println("3 : Créer un compte bancaire ");
            System.out.println("4 : Consulter le solde ");
            System.out.println("5 : Déposer de l’argent");
            System.out.println("6 : Retirer de l’argent");
            System.out.println("7 : Supprimer un compte");
            System.out.println("8 : Compte épargne");
            System.out.println("9 :Export fichier excel");
            System.out.println(" 0 : quitter");

            choix =sc.nextInt();
            switch (choix){
                case 1:
                   bank.afficher();
                   break;
                case 2:
                    System.out.print("Full name: ");
                    String nom = sc.next();
                    sc.nextLine();
                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    bank.addClient(nom, age);
                    break;
                case 3:
                    bank.creatAcount();
                    break;
                case 4:
                    System.out.print(" Numero de compte :");
                    int numC = sc.nextInt();
                    Account account = bank.getAcount().stream().filter(a->a.getNum_acc() == numC).findFirst().get();
                    account.consultSolde();
                    break;
                case 5:
                    System.out.print(" Numero de compte :");
                    int numD = sc.nextInt();
                    System.out.print(" Montat :");
                    double montantD =sc.nextDouble();
                    bank.deposer(numD, montantD);
                    break;
                case 6:
                    System.out.print(" Numero de compte :");
                    int numR= sc.nextInt();
                    System.out.print("Montant :");
                    double montantR =sc.nextDouble();
                    bank.retirer(numR,montantR);
                    break;
                case 7:
                    bank.deleteAccount();
                    break;
                case 8 :
                    System.out.print("Numero do compte :");
                    int numAc =sc.nextInt();
                    bank.savingAccountt(numAc);
                    break;
                case 9:
                    System.out.print(" Numero de compte :" );
                    int numAcc= sc.nextInt();
                    Account acc = bank.findAccount(numAcc);
                    ExportFileExcel.exportAccount(acc);
                    break;
                case 0 :
                    System.out.println(" Merci d'avoir utilise CIH bank");
                    break;
                default:
                    System.out.println("Choix Invalid");
            }
        }while (choix !=0 );

sc.close();



    }


}