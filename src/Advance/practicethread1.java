package Advance;


class thread1 extends Thread{
    public void run(){
        int i=0;
        while(i<20){
            System.out.println(" thread one is running");
            System.out.println(" It is thread one");
            i++;
        }
    }
}
class thread2 extends Thread {
    public void run() {
        int i=0;
        while (i<20) {
            System.out.println(" thead two is running");
            System.out.println(" It is thread two");
            i++;
        }
    }
}
public class practicethread1{
    public static void main(String[]args){
        thread1 t1=new thread1();
        t1.start();
        thread2 t2=new thread2();
        t2.start();
    }
}

