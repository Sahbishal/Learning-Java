package OOPS;
class Employee{
    private int  id;
    private String name;

public void setName(String n){
      name=n;
}
public String getName(){
    return name;
}

public void setId(int i){
    id=i;
}
public int getId(){
    return id;
}
}

public class OOPS1 {
    public static void main(String[]args){
        Employee obj= new Employee();
        obj.setName(" Ramesh");
        obj.setId(123);
        System.out.println(obj.getName());
        System.out.println(obj.getId());

    }
}
