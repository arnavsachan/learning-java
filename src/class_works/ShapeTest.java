package class_works;

abstract class Shape{

    abstract double area();
    void displayArea(){
        System.out.println("Area = "+area());
    }
}
class circle extends Shape{
    double radius;
    circle(double r){
        this.radius  = r;
    }
    @Override
    double area(){
        return Math.PI*radius*radius;
    }

}
class Rectangle extends Shape{
    double length,width;
    Rectangle(double l,double w){
        this.length = l;
        this.width = w;
    }
    @Override
    double area(){
        return length*width;
    }
}
public class ShapeTest {
    static void main(String[] args) {
        Shape [] shapes = new Shape[2];
        shapes[0] = new circle(5.0);
        shapes[1] = new Rectangle(5.0,10.0);
        for(Shape s:shapes){
            s.displayArea();
        }

    }
}
