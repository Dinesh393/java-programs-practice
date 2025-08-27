import java.util.Scanner;
class OccOfEle{
    public static void main(String args[]){
        Scanner inp = new Scanner(System.in);
        int[] arr = {1, 3, 56, 4, 35, 7, 1 , 1, 2, 1, 4, 5 ,1, 1};
        System.out.print( "Enter an element: ");
        int element = inp.nextInt();
        int occ = 0;
        for(int i = 0; i<arr.length; i++){
            if(element == arr[i]){
                occ++;
            }
        }
        System.out.println("The frequency of given element is: " + occ);
    }
}