package Intro.com;

import java.util.Scanner;
public class switch1 {
    public static void main(String[]args){

        System.out.println(" Enter the person name");
        Scanner sc=new Scanner(System.in);
        String var=sc.next();
        switch(var){
            case "Rajan"->System.out.println(" you are good");
            case "subham"->System.out.println(" you are excellent");
            case "Ravi"->System.out.println(" you are very good");
            default ->System.out.println(" you are Amazing");
        }

    }
}
