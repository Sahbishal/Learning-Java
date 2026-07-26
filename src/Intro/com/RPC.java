package Intro.com;
import java.util.Scanner;
import java.util.Random;

public class RPC {
    public static void main(String[]args){
// 0 for rock,1 for paper, and 2 for scissor
        Scanner sc=new Scanner(System.in);
        System.out.println(" Enter 0 for Rock 1 for paper and 2 for scissor");
        int userinput=sc.nextInt();

        Random ra=new Random();
        int computerinput =ra.nextInt(3);
        if(userinput==computerinput) {
            System.out.println(" Draw");
        }
            else if(userinput==0 && computerinput==2||userinput==1&&computerinput==0||userinput==2&&computerinput==1){
                System.out.println(" you win");
            }
            else{
                System.out.println("computer win");
        }
            System.out.println("computer choice:"+ computerinput);
            if(computerinput==0){
                System.out.println("Computer choice: Rock");
            }
        else if(computerinput==1){
            System.out.println("Computer choice: Paper");
        }
        else if(computerinput==2){
            System.out.println("Computer choice: Scissor");
        }
    }
}
