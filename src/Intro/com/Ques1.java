package Intro.com;

import java.util.Scanner;
public class Ques1 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        byte m1,m2,m3;
        System.out.println(" Enter your marks of chemistry");
        m1=sc.nextByte();
        System.out.println(" Enter the marks of  physics");
        m2=sc.nextByte();
        System.out.println(" Enter the marks of mathematics");
        m3=sc.nextByte();
        float avg=(m1+m2+m3)/3.0f;
        System.out.println(" your overall percentage is" + avg);
        if(avg>=40 && m1>35 && m2>35&& m3>35) {
            System.out.println(" Congratulations, you are Excellent");
        }
            else{
                System.out.println(" Satisfactory");
            }
        }

    }

