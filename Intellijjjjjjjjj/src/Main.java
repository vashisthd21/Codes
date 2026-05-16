import java.lang.*;
import java.util.*;

class SimpleCircle{
    private double radius;
    SimpleCircle(){
        // When no argument of radius of circle is passed while creating reference to circle then by default make the radius is 1
        this.radius = 1;
    }
    SimpleCircle(double newRadius){
        this.radius = newRadius;
    }
    double getArea(){
        return radius*radius*Math.PI;
    }
    double getPerimeter(){
        return 2 * radius * Math.PI;
    }
    public void setRadius(double newRadius){
        this.radius = newRadius;
    }
}
public class Main {
    public static void main(String[] args) {
        SimpleCircle circle1 = new SimpleCircle(5.23);
        SimpleCircle circle2 = new SimpleCircle(10.453);
        System.out.println("Area of circle 1 is : "+circle1.getArea());
        System.out.println("Area of circle 2 is : "+circle2.getArea());

    }
}