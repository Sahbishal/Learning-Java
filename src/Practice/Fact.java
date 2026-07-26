package Practice;
import java.util.Scanner;
public class Fact {
    static int factorial(int n){
        if(n==0 || n==1){
            return 1;

        }
        else{
          return n*factorial(n-1);
        }


    }
    public static void main(String[]args){
        System.out.println("Enter the numbers");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        System.out.println(factorial(n));
        sc.close();
    }
}
