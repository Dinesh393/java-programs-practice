import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Reading a string
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        
        // Reading an integer
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        
        // Reading a double
        System.out.print("Enter your salary: ");
        double salary = scanner.nextDouble();
        
        // Output the values
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        
        // Close the scanner
        scanner.close();
    }
}
