//here if we multiply two byte values and the output is out of range. we can assign output to the int without any error
class Typepromotion{
    public static void main(String args[]){
        byte a=20;
        byte b=30;
        int c=a*b;
        System.out.print("C="+c);
    }
}