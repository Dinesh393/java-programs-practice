class SumEvenElements{
    public static void main(String args[]){
        int[] arr= {1, 24, 12, 35, 47, 56 , 67, 54, 3, 5};
        int sum = 0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                sum+=arr[i];
            }
        }
        System.out.print("The sum of even elements of array is: " + sum);
    }
}