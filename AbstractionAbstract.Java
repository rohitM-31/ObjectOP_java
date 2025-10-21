abstract class MotorBike{
    abstract void brake();
}
class Sports extends MotorBike{
    public void brake()
    {
        System.out.println("Sports Bike");
    }
    
}
class Hero extends MotorBike{
    public void brake()
    {
        System.out.println("Hero Bike");
    }
}
class Main{
    public static void main(String args[])
    {
        MotorBike s1=new Sports();
        s1.brake();
        MotorBike h1=new Hero();
        h1.brake();
    }
}