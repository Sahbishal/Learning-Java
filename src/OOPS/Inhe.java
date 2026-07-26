package OOPS;
class Base {
    Base() {
        System.out.println(" I am constructor of base class");
    }
    Base(int a){    // constructor with argument a
        System.out.println(" I am  overloaded constructor with arguments as :"+a);

    }
}
    class Derived extends Base{
    Derived (){
        super(0);// It is used to run argument type constructor

        System.out.println("  I am constructor of derived class");
    }
    }




public class Inhe {
    public static void main(String[]args){
       // Base b=new Base();         // It call only base class constructor
        Derived d=new Derived();   // It call both base and derived class constructor
    }
}
