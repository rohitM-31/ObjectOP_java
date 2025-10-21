class Caluclate{
    static int multiplyInt(int a,int b)
    {
        return a*b;
    }
    static double multiplyFloat(double a,double b)
    {
        return a*b;
    }
}
class Main{
    public static void main(String args[])
    {
       System.out.println(Caluclate.multiplyInt(3,6));
       System.out.println(Caluclate.multiplyFloat(3.1,6.2));
    }
}