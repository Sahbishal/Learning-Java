package Intro.com;

public class static2 {
    static  void change(int a){
        a=98;
    }
    //Note in case of array refrence is passed so it value is changed
    static void change2(int [] arr){
        arr[0]=98;
    }
    public static void  main(String[]args){
        int marks[]={45,56,67,98,8,34};
        change2(marks);
        System.out.println(marks[0]);
    }
}