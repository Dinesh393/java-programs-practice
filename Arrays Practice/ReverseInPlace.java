import java.util.Arrays;
class ReverseInPlace{
    public static void main(String args[]){
        int[] arr = {1, 3, 56, 4, 35, 7, 2};
        int start = 0;
        int end = arr.length-1;
        while(start<end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        System.out.print("Reversed Array: " + Arrays.toString(arr));
    }
}