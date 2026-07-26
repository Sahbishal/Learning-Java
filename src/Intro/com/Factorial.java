package Intro.com;//factorial of number by using recursion method
import  java.util.Scanner;
public class Factorial {

        static int fact (int n) {
            if (n == 0 || n == 1) {
                return 1;
            } else {

                return n * fact(n - 1);
            }

        }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter the number ");
        int n = sc.nextInt();
        System.out.println(fact(n));
    }
}
