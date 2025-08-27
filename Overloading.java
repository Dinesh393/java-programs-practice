class Calc{
    public int add(int n1,int n2,int n3)
    {
        return n1+n2+n3;
    }
    public int add(int n1,int n2)
    {
        return n1+n2;
    }
    public double add(double n1,double n2)
    {
        return n1+n2;
    }
}
class Overloading{
    public static void main(String args[]){
    Calc obj=new Calc();
    double output=obj.add(9.8,6.9);
    System.out.println(output);
    }
}
class Overriding extends Overloading {
    @Override
    public static void main(String args[]) {
        Calc obj = new Calc();
        double output = obj.add(10.5, 7.5);  // Using different numbers to demonstrate override
        System.out.println("Overridden method output: " + output);
    }
}