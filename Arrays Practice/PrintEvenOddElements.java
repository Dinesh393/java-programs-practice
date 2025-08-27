class PrintEvenOddElements{
    public static void main(String args[]){
        int[] arr= {1, 24, 12, 35, 47, 56 , 67, 54, 3, 5};
        System.out.print("The even elements are: ");
        for(int i=0; i<arr.length; i++){
            if(arr[i]%2 == 0){
                System.out.print(arr[i] + " ");
            }
        }
        System.out.println();
        System.out.print("The odd elements are: ");
        for(int i=0; i<arr.length; i++){
            if(arr[i]%2 != 0){
                System.out.print(arr[i] + " ");
            }
        }
    }
}