package Intro.com;

public class Array {
    public static void main(String[]args){
        //There are three way to declare array in java
        //1.Declaration and memory allocation
       // int [] marks=new int[5];

        //2.Declaration and then memory allocation
        //int [] marks;
       // marks=new int[5];

        //3.Declaration,memory allocation and initialization together
        int [] marks={98,45,80,95,86};
        System.out.println( marks [3] );

        for(int i=0;i<marks.length;i++){
          System.out.println(marks[i]);
        }
        // In reverse pattern
        for(int i=marks.length-1;i>=0;i--){
System.out.println(marks[i]);
        }

        //Using for each loop in java (Note: it is new loop in java for array)
        for(int element:marks){
            System.out.println(element);
        }



    }
}
