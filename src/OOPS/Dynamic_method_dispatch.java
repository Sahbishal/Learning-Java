package OOPS;
class Phone{
    public void greet(){
        System.out.println(" Good morning");
    }
    public void on(){
        System.out.println(" Turning on phone");
    }
}
class smartphone extends Phone{
    public void swagat(){
        System.out.println("Welcome");
    }
    public void on(){
        System.out.println(" Turning on smartphone");
    }
}
public class Dynamic_method_dispatch {
    public static void main(String[]args){
        Phone obj=new smartphone();
        //obj.greet();
        obj.on();

;

    }
}
