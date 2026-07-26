package Intro.com;

import java.util.Scanner;
public class H2{
    public static void main(String[]args){
        System.out.println(" Taking input from the user");
        Scanner sc=new Scanner(System.in);
        System.out.println(" Enter the firt number");
        int a=sc.nextInt();
        System.out.println(" Enter the second number");
        int b=sc.nextInt();
        int sum=a+b;
        System.out.println(" the sum of two number is ");
        System.out.println(sum);
    }
}

