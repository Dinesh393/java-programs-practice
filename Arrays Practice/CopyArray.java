class CopyArray{
    public static void main(String args[]){
        int[] source = {1, 3, 56, 4, 35, 7, 2};
        int[] desti = new int[source.length];
        //Copy
        for(int i =0;i<source.length;i++){
            desti[i] = source[i];
        }
        System.out.println("The destination array is: ");
        for(int j:desti){
            System.out.print( j + " ");
        }
    }
}