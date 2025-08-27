class ProductOfEle{
    public static void main(String args[]){
        int[] arr= {1, 24, 12, 35, 47, 56 , 67, 54, 3, 5};
        int product = 1;
        for(int i = 0; i<arr.length; i++){
            product*=arr[i];
        }
        System.out.print("The product of elements of an array is: " + product);
    }
}