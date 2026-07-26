package OOPS;
interface one{
    void method1();
        void method2();

}
interface two extends one{
    void method3();
    void method4();
}
class myclass implements two{
    public   void method1(){  // Note:here if we not mention method1 and method2 of interface one then it show an error
        System.out.println("method1");
    }
    public   void method2(){
        System.out.println("method2");
    }
  public   void method3(){
      System.out.println("method3");
  }
        public void method4(){
   System.out.println("method4");
    }

}
public class Inter {
    public static void  main(String[]args){
        myclass sl=new myclass();
        sl.method1();
        sl.method2();
        sl.method3();
        sl.method4();




    }
}
