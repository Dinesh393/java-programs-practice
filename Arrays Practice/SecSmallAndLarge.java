import java.util.Arrays;
public class SecSmallAndLarge {
    public static void main(String[] args) {
        int[] arr = {1, 45, 6, 7, 89, 54, 34, 23, 15, 3, 4, 6};
        Arrays.sort(arr);
        System.out.println("The sorted Array is: " + Arrays.toString(arr));
        //Printing
        System.out.println("The second smallest element is: " + arr[1]);
        System.out.println("The second largest element is: " + arr[arr.length-2]);
    }
}
