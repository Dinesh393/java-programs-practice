import java.util.Scanner;
class SearchElement{
    public static void main(String args[]){
        int[] arr = {1, 3, 56, 4, 35, 7, 2};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the element to search: ");
        int SearchEle = sc.nextInt();
        boolean found = false;
        for(int i=0; i<arr.length;i++){
            if(arr[i] == SearchEle){
                System.out.println("The element found at index: " + i);
                System.out.println("The element is: " + SearchEle);

                found = true;
                break;
            }
        }
        if(!found) {
            System.out.println("Element not found");
        }
    }
}