import java.util.Arrays;
class ReplaceNeg{
    public static void main(String args[]){
        int[] arr = {12, 81, -9, 57, -5, -9, 61, -34};
        for(int i=0; i<arr.length;i++){
            if(arr[i]<0){
                arr[i]=0;
            }
        }
        System.out.print("Replaced array is: " + Arrays.toString(arr));
    }
}