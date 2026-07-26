package Advance;
// about join
class Myth1 extends Thread{
    public Myth1(String name){
        super(name);
    }
    public void run(){
        while(true){

            System.out.println("   Thanks");

        }

    }

}
class Myth2 extends Thread{
    public Myth2(String name){
        super(name);
    }
    public void run(){
        while(true){

            System.out.println("  Thank you");

        }

    }
}
public class practicethread5 {
    public static void main(String[] args) {
        Myth1 t1 = new Myth1("Thread 1");
        Myth2 t2 = new Myth2("Thread 2");
        t1.start();

        try {
            t1.join();  //It doesn't allow t2 to start until t1 finishes
        }
        catch (Exception e) {
        System.out.println(e);

    }
t2.start();
}
}
