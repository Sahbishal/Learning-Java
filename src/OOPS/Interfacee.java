package OOPS;
interface Bicycle {
    int a = 45;// Note: we cannot modify the properties in  interface as they are final

    void applyBrake(int decrement);

    void Speedup(int increment);
}
class

Avoncycle implements Bicycle{
    void Checkquality(){
        System.out.println("Good ");
    }
  public  void applyBrake(int decrement){
        System.out.println("it is very good ");
    }
  public  void Speedup(int increment){
        System.out.println(" it is excellent");
    }
}
public class Interfacee {
    public static void main(String[]args){
        Avoncycle c=new Avoncycle();
        c.applyBrake(1);
    }
}

// Note


//(javac - d . classname( name during making new java file).java)-> used to create package folder and add that file in that package
// (javac -d . *.java)-> organise all file into corresponding package
// (javac classname.java)-> create dot class file of that class