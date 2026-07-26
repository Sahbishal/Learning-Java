package Intro.com;


public class static1 {
    static int logic(int x,int y) {
        int z;
        if (x > y) {
            z = x + y;
        } else {
            z = (x + y) * 5;
        }
        return z;
    }
    public static void main(String[]args){
        int a=5;
        int b=7;
        int c;
        c=logic(a,b);

        // OR calling by making object
        //static1 obj = new static1();
        //  c=obj.logic(a,b);

        int a1=2;
        int b1=1;
        int c1;
        c1= logic(a1,b1);

        // OR calling by making object
        //static1 obj=new static1();
        // c1=obj.logic(a,b);

        System.out.println(c);
        System.out.println(c1);
    }
}

