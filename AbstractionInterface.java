import java.util.*;
interface Shape
{
    double CalculateArea();
}
class Circle implements Shape{
    private double r;
    Circle(double r)
    {
        this.r=r;
    }
    public double  CalculateArea( )
    {
        return Math.PI*r*r;
        
    }
    
}
class Rectangle implements Shape{
    private double width;
    private double length;
    Rectangle(double width,double length)
    {
        this.width=width;
        this.length=length;
    }
    public double CalculateArea()
    {
        return width*length;
    }
}
class Main{
    public static void main(String args[])
    {
        Shape c=new Circle(10);
        System.out.println(c.CalculateArea());
        Shape r=new Rectangle(6,7);
        System.out.println(r.CalculateArea());
    }
}