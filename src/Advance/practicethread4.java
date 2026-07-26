package Advance;
// priority in thread
class Myth extends Thread{
    public Myth(String name){
        super(name);
    }
    public void run(){
        int i=6;
        while(true){
           // System.out.println(" Thank you");
            System.out.println(" Thank you"+this.getName());

        }

    }

}
public class practicethread4 {
    public static void main(String[]args){
      Myth t1=new Myth("raj");
        Myth t2=new Myth("ravi");
    Myth t3=new Myth("rajan");
        t1.start();
        t2.setPriority(Thread.MAX_PRIORITY);
        t2.start();
        t3.start();
}
}