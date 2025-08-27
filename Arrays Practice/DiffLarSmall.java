class DiffLarSmall{
    public static void main(String args[]){
        int[] arr= {1, 24, 12, 35, 47, 56 , 67, 54, 3, 5};
        int max = arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        System.out.println("The max element is: " + max);
        int min = arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min){
                min = arr[i];
            }
        }
        System.out.println("The min element is: " + min);
        int diff = max-min;
        System.out.println("The difference between max and min elements is: " + diff);
    }
}