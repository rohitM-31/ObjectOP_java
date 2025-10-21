class Animal{
    void sound()
    {
      System.out.println("Animal Sound");
    }
}
class Dog extends Animal{
    void sound()
    {
         System.out.println("Dog Sound");
    }
}
class Cat extends Animal{
    void sound()
    {
        System.out.println("Cat sound");
    }
}
class Main{
    public static void main(String args[])
    {
        Animal a=new Animal();
        a.sound();
        Animal a1=new Dog();
        a1.sound();
       Animal a2=new Cat();
        a2.sound();
    }
}