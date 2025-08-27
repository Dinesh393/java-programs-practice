import java.util.Scanner;
class FindIndex{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int[] arr = {1, 3, 4, 6, 5, 7, 8, 13, 12, 56, 43};
        System.out.print("Enter the element: ");
        int Element = sc.nextInt();
        for(int i=0; i<arr.length; i++){
            if(arr[i] == Element){
                System.out.print("The index of the element is: " + i);
            }
        }
    }
}