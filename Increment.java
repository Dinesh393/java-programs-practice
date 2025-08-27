class Increment{
    public static void main(String args[]){
        int a=6;
        int b=a++; //Post-increment: output was 6 because in this scenario first a will be fetched as output and then increment opeartion is done
        System.out.println(b);
        int c=10;
        int d=++c;
        System.out.println(d); //Pre-increment: whereas in this scenario first increment is dome and then output will be fetched
    }
}