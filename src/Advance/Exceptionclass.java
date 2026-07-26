package Advance;
import java.util.Scanner;
class MyException extends Exception{
    public String toString(){
        return super.toString()+ "I am to String()";

    }
    public String getMessage(){
        return super.getMessage()+" I am getMessage()";
    }
}
public class Exceptionclass {
    public static void main(String[]args){
        int a;
        Scanner sc=new Scanner(System.in);
        a=sc.nextInt();
        if(a<9){
            try {
                throw new MyException();


            }
            catch(Exception e){
                System.out.println(e.getMessage());
                System.out.println(e.toString());
                e.printStackTrace();
            }
        }

    }
}
