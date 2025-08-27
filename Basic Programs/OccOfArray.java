class OccOfArray{
    public static void main(String args[]){
        int[] array = {1, 1, 1, 1, 1, 2, 3, 4, 5, 5, 5, 6, 7, 7, 8, 8, 9, 9, 0, 9, 0};
        int searchElement = 1;
        int occ = 0;
        for(int i=0; i<array.length; i++){
            if(searchElement == array[i]){
                occ++;
            }
        }
        System.out.print(occ);
    }
}