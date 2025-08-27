class ElementsAvg{
    public static double FindAvg(int[] arr){
        int sum = 0;
        for(int i = 1; i<arr.length; i++){
            sum+=arr[i];
        }
        return (double) sum/arr.length; //It returns the average by dividing sum of elements by no. of elements
    }
    public static void main(String args[]){
        int[] numbers = {1, 3, 56, 4, 35, 7, 2};
        double ArrAvg = FindAvg(numbers);
        System.out.print("Average of elements in array is: " + ArrAvg);
    }
}