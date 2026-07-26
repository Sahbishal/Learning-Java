package Advance;

class  Mythr extends Thread {
    public Mythr(String name) {
        super(name);
    }

    public void run() {
        int i=6;
        System.out.println(" Thank you");

    }
}

public class practicethread3 {
    public static void main(String[]args){
        Mythr t=new Mythr("Ranjit");
        t.start();
        System.out.println(" The id of thread t is"+t.getId());
        System.out.println(" The name of thread t is "+t.getName());

    }
}
