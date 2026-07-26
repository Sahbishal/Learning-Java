package Intro.com;

// program to find maximum value in array
public class Array2 {
    public static void main(String[]args){
        int arr[]={45,74,25,96,85,42};
        int max=0;
        for(int element:arr){
            if(element>max){
               max=element;
            }
        }
        System.out.println(max);

    }
}
