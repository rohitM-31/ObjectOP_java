import java.util.*;
abstract class Student{
    public String name;
    public int roll;
    public Student(String name,int roll)
    {
        this.name=name;
        this.roll=roll;
    }
    abstract void displayInfo();
}
class Undergraduate extends Student{
    public String major;
    public Undergraduate(String name,int roll,String major)
    {
        super(name,roll);
        this.major=major;
    }
    void displayInfo()
    {
        System.out.println(name +" "+roll+" "+major);
    }
}
class PostGraduate extends Student{
    public String topic;
    public String major;
    public PostGraduate(String name,int roll,String major,String topic)
    {
        super(name,roll);
        this.major=major;
        this.topic=topic;
    }
    void displayInfo()
    {
        System.out.println(name+" "+roll+" "+major+" "+topic);
    }
}
class Main{
    public static void main(String args[])
    {
        ArrayList<Student> s1=new ArrayList<>();
        s1.add(new Undergraduate("ROht",1234,"IT"));
         s1.add(new Undergraduate("ROht",1234,"IT")); 
         s1.add(new Undergraduate("ROht",1234,"IT"));
        
       
        s1.add(new PostGraduate("ROhit",1234,"IT","THreat EYE"));
        for(Student s:s1)
        {
            s.displayInfo();
        }
        
    }
}