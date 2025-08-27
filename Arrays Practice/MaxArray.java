class MaxArray{
    public static int FindMax(int[] arr) {
        int max = arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        return max;
    }
    public static void main(String args[]){
        int[] numbers = {1, 3, 56, 4, 35, 7, 2};
        int MaxElement = FindMax(numbers);
        System.out.print("The maximum Element is: " + MaxElement);
    }
}