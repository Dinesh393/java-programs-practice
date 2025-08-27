class SwapFirstAndLast{
    public static void main(String args[]){
        int[] arr= {1, 24, 12, 35, 47, 56 , 67, 54, 3, 5};
        int start = arr[0];
        int end = arr[arr.length-1];
        int temp = start;
        start = end;
        end = temp;
        System.out.println("The start element is: " + start);
        System.out.println("The end element is: " + end);
    }
}