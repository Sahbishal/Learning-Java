package OOPS;
//Abstract class is a restricted class that cannot be used to create objects (to access it, it must be inherited from another class)
// auta class ko help le arko class banaunu bhaneko abstract class ho
abstract class Principal{
    public Principal(){
        System.out.println(" I am constructor of principal class ");
    }
    public void sayHello(){
        System.out.println(" Hello");
    }
    abstract public void greet();
    abstract public void greet1();
    }
 class Teacher extends Principal{
    public void greet(){
        System.out.println("Good morning ");
    }
    public void greet1(){
        System.out.println(" Good afternoon");

    }
}
abstract class Teacher1 extends Principal{
    public void method(){
        System.out.println(" I am good");
    }
}
public class abstract1 {
    public static void main(String[]args){
       // Principal p=new Principal();// This line throw error because principal is an abstract class and we cannot make object of abstract class.
        Teacher t=new Teacher();
        //t.greet();

    }
}
