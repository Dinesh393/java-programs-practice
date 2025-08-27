import java.util.Arrays;
class RevArrWithoutModify{
    public static void main(String args[]){
        int[] arr= {1, 24, 12, 35, 47, 56 , 67, 54, 3, 5};
        System.out.print("Array in reverse order: " + '[');
        for(int i = arr.length-1; i>=0; i--){
            System.out.print(arr[i] + " ");
        }
        System.out.print("]");
        System.out.println();
        System.out.println("Original array is still: " + Arrays.toString(arr));


    }
}