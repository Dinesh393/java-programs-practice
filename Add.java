package calculator;

public class Add {
    // Method to add two numbers
    public int add(int a, int b) {
        return a + b;
    }
    
    public static void main(String[] args) {
        Add calc = new Add();
        
        // Example usage of add method
        int num1 = 10;
        int num2 = 20;
        int result = calc.add(num1, num2);
        
        System.out.println("Sum of " + num1 + " and " + num2 + " is: " + result);
    }
}