package OOPS;
class Cylinder{
    public float radius;
    public float height;
    Cylinder (float r,float h){
        this.radius=r;
        this.height=h;
    }
    public void getData(){
        double v=(3.141)*radius*radius*height;
        System.out.println(" The volume is:"+ v);
    }
}
public class pr5 {
    public static void main(String[]args){
        Cylinder s = new Cylinder(2,3);
        s.getData();

    }
}
