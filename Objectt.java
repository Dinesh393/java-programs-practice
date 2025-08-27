import java.util.Scanner;
class Calculator{
    public int add(int n1,int n2){
        int r=n1+n2;
        return r;
    }
}
public class Objectt{
    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num1 = scanner.nextInt();
        System.out.print("Enter a number: ");
        int num2 = scanner.nextInt();
        Calculator calc=new Calculator();
        int result=calc.add(num1,num2);
        System.out.println("The sum of two numbers is: "+result);
    }
}