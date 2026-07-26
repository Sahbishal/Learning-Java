package Advance;
class threadRunnable1 implements Runnable {
    public void run() {
        int i = 0;
        while (i < 10) {
            System.out.println(" It is runnable thead one");
            i++;
        }

    }
}
class threadRunnable2 implements Runnable{
    public void run(){
        int i=0;
        while(i<10){
            System.out.println(" It is runnable thread two");
            i++;
        }
    }
}
public class practicethread2 {
    public static void main(String[]args){
        threadRunnable1 r1=new threadRunnable1();
        Thread t1=new Thread(r1);
        threadRunnable2 r2=new threadRunnable2();
        Thread t2=new Thread(r2);
        t1.start();
        t2.start();


    }
}
