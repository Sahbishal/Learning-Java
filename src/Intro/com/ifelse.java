package Intro.com;

import java.util.Scanner;
public class ifelse {
    public static void main(String[]args){
       Scanner sc=new Scanner(System.in);
       System.out.println(" Enter the age of person");
       int mark =sc.nextInt();
       if(mark>18) {
           System.out.println(" You are elgible to cast vote");
       }
           else{
               System.out.println(" Not eligible");
           }

       }
    }

