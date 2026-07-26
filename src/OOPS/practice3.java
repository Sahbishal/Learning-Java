package OOPS;
class Student {
    private String name;
    private int rollNumber;
    private int marks;

    public Student(String name, int rollNumber, int marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    void printdetails(){
        System.out.println("Name:"+name);
        System.out.println(" rollNumber:"+rollNumber);
        System.out.println(" Grade");
        switch(marks/10){
            case 10:
            case 9:
            System.out.println(" A");
            break;
            case 8:
                System.out.println("B");
                break;
            case 7:
                System.out.println(" C");
                break;
            default:
                System.out.println(" F");


        }

    }
}
public class practice3 {
    public static void main(String[]args){
        Student st=new Student(" Rahul",45,84);
        st.printdetails();
    }
}
