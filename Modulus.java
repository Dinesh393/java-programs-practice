//Here we see what happens if we try to convert int to byte which is out of range 
//java uses here modulus i.e., it will operate the modulus operator assigned to the int value with its range. Let's see
class Modulus{
    public static void main(String args[]){
        int i=258;
        byte b=(byte)i;
        System.out.println(b);
        //we got 2 as output because the behind process is 258%256. 256 is the range of byte so the remainder will become th outputnwhich is 2
    }
}