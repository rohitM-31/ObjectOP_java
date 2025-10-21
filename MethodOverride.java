class Animal{
    public void aninalSound()
    {
        System.out.println("Animal SOund");
    }
}
class Pig extends Animal{
    public void aninalSound()
    {
        System.out.println("Pig SOund");
    }
}
class Cat extends Animal{
    public void aninalSound()
    {
        System.out.println("Cat Sound");
    }
}
class Main{
    public static void main(String args[])
    {
        
        Animal a=new Pig();
         a.aninalSound();
        a=new Cat();
       
        a.aninalSound();
       
        
    }
}