import java.util.Scanner;

class ATM{
    float Balance;
    int PIN = 7420;

    public void checkPin(){
        System.out.print("Enter your pin: ");
        Scanner sc = new Scanner(System.in);
        int enterpin = sc.nextInt();

        if(enterpin == PIN){
            menu();
        }else{
            System.out.println("Enter a valid pin!");
            checkPin();
        }
    }

    public void menu(){
        System.out.println("Enter Your Choice: ");
        System.out.println("1. Check A/C Balance");
        System.out.println("2. Withdraw Money");
        System.out.println("3. Deposit Money");
        System.out.println("4. Exit");

        Scanner sc = new Scanner(System.in);
        int opt = sc.nextInt();

        if(opt == 1){
            checkBlance();
        }else if(opt == 2){
            withdrawMoney();
        }else if(opt == 3){
            depoistMoney();
        }else if(opt == 4){
            return;
        }else{
            System.out.println("Enter a valid choice!");
        }
    }
    public void checkBlance(){
        System.out.println("Blance: " + Balance);
        menu();
    }
    public void withdrawMoney(){
        System.out.print("Enter Amount To Withdraw: ");
        Scanner sc = new Scanner(System.in);
        float amount = sc.nextFloat();

        if(Balance < amount){
            System.out.println("Insufficient Balance!");
        }else {
            Balance-= amount;
            System.out.println("Money withdraw successfully.");
        }
        menu();
    }
    public void depoistMoney(){
        System.out.print("Enter the Amount: ");
        Scanner sc = new Scanner(System.in);
        float amount = sc.nextFloat();
        Balance+=amount;
        System.out.println("Money Deposit Successfully.");
        menu();

    }
}


public class ATMMachine {
    public static void main(String[] args) {
        ATM atm = new ATM();
        atm.checkPin();
    }
}
