import java.util.Arrays;
class MergeWithOutSort {
    public static void main(String args[]) {
        int[] arr1 = { 1, 2, 3, 4 };
        int[] arr2 = { 5, 6, 7, 8 };

        String array1 = Arrays.toString(arr1);
        String array2 = Arrays.toString(arr2);

        System.out.print(array1);
        System.out.print(array2);
        System.out.println();

        String add = array1 + array2;
        System.out.println("Merged Array is: " + add);
    }
}
