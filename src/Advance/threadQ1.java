// Write a program to to print good morning and welcome continuosly on screen using thread
package Advance;
class  mythread1 extends Thread {
    public mythread1(String name) {
        super(name);
    }

    public void run() {
        while(true){
        System.out.println(" Good morning ");

    }
}
}
class mythread2 extends Thread{
    public mythread2(String name){
        super(name);
    }
    public void run(){
        while(true){
            System.out.println(" Welcome");
        }
    }
}



public class threadQ1 {
    public static void main(String[]args){
        mythread1 t1 =new mythread1("Thread 1");
        mythread2 t2 =new mythread2("Thread 2");
        t1.start();
        t2.start();
    }
}
