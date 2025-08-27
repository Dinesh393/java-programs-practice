import java.util.Scanner;

public class ThreedArrray {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        int nums[][][] = new int[3][4][5];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                for (int k = 0; k < 5; k++) {
                    System.out.print("Enter value for nums[" + i + "][" + j + "][" + k + "]: ");
                    nums[i][j][k] = scanner.nextInt();
                }
            }
        }

        // Printing
        System.out.println("The 3D array is:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                for (int k = 0; k < 5; k++) {
                    System.out.print(nums[i][j][k] + " ");
                }
                System.out.println();
            }
            System.out.println();  // Add an extra line for better readability
        }

        // Closing the scanner
        scanner.close();
    }
}
