package Intro.com;

// Variable arguments in java
public class Varags {
    static int sum(int ...arr){
        int result=0;
        for(int element:arr){
            result+=element;
        }
        return result;

    }
    public static void main(String[]args){
        System.out.println(" the sum of 4 and 5 is :" + sum(4,5));
        System.out.println(" the sum of 4,6 and 8 :" + sum(4,6,8));
    }

}
