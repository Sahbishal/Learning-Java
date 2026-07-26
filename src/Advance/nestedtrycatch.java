package Advance;
import java.util.Scanner;
public class nestedtrycatch {
    public static void main(String[]args){
        int []marks=new int[3];
        marks [0]=6;
        marks[1]=4;
        marks [2]=8;
        Scanner sc=new Scanner(System.in);
        System.out.println(" Enter the marks");
        int a =sc.nextInt();
        try{
            System.out.println("Welcome");
            try{
                System.out.println(marks[a]);
            }
            catch(ArrayIndexOutOfBoundsException e){
                System.out.println(" Sorry this index doesnot exist");
                System.out.println("Exception in level 2");

            }
        }
        catch(Exception e){
            System.out.println("Exception in level 1");

        }


    }
}
