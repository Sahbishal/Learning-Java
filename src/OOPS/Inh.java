package OOPS;
class Base1 {
    Base1() {
        System.out.println(" I am constructor of base class");
    }

    Base1(int x) {  // constructor with arguments a

        System.out.println("I am  overloaded Constuctor with value x as :"+x);
    }
}
class Derived1 extends Base1 {
    Derived1() {
        super(0);    // It is used to run argument type constructor
        System.out.println(" I am constructor of derived1 class");
    }

    Derived1(int x, int y) {
        super(x);
        System.out.println(" I am overloaded of derived class with value y as:" + y);

    }
}

class childofDerived extends Derived1{
    childofDerived (){
           System.out.println("I am child of derived class constructor");

        }
        childofDerived(int x,int y , int z){
           super(x,y);
            System.out.println(" I am overloaded of derived class with value z as:" + z);


    }
}

public class Inh {
    public static void main (String[]args){
       // Base1 b=new Base1(); // It run only base class constructor
       // Derived1 d=new Derived1(); // It run both base and derived  class constructor
        childofDerived cd=new childofDerived(4,5,9);

    }

}
