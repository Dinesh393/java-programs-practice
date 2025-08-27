class Exam{
    public String marks(int num){
        if(num>=90&&num<=100){
        return "The student grade is A";
        }
        return "The student grade is not A";
    }
}
class Practice{
    public static void main(String args[]){
    Exam obj=new Exam();
    String res=obj.marks(97);
    System.out.println(res);
    }
}