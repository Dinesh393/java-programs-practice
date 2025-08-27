class SumOfArray{
    public static int FindArraySum(int[] arr){
        int sum = 0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        return sum;
    }
    public static void main(String args[]){
        int[] numbers = {1, 3, 56, 4, 35, 7, 2};
        int SumArray = FindArraySum(numbers);
        System.out.print("Sum of array is: " + SumArray);
    }
}