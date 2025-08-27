class EvenNOddCount{
    public static void main(String args[]){
        int[] arr = {1, 3, 4, 6, 5, 7, 8, 13, 12, 56, 43};
        int OddCount = 0;
        int EvenCount = 0;
        for(int i=0; i<arr.length; i++){
            if(arr[i]%2==0){
                EvenCount++;
                
            }
            else{
            OddCount++;
           
        }
        }
        System.out.println("Number of Even Numbers are: " + EvenCount);
        System.out.println("Number of Odd Numbers are: " + OddCount);
    }
}