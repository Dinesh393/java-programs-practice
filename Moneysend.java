import java.util.Scanner;
class Moneysend{
    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the amount:");
        int cash = scanner.nextInt();
        if(cash>100){
            System.out.println("You can send the money to the number 89197565792");
        }
        else{
            System.out.println("Try to earn bro");
        }
    }
}