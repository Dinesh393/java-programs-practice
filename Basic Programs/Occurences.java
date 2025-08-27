class Occurences{
    public static void main(String args[]){
        int[] num = {1, 1, 1, 1, 3, 2, 2, 4, 5, 3, 2, 2, 1, 1, 1};
        int sample = 1;
        int occ = 0;
        for(int i = 0; i<num.length; i++){
            if(sample == num[i]){
                occ++;
            }
        }
        System.out.print(occ);
    }
}