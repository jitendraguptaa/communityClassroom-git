
package inheritance01;

class Circle
{
    public double radius;
    
    public double area()
    {
        return Math.PI*radius*radius;
    }
    public double perimeter()
    {
        return 2*Math.PI*radius;
    }
    public double circumference()
    {
        return perimeter();
    }
}

class Cylinder extends Circle
{
    public double height;
    
    public double volume()
    {
        return area()*height;
    }
}


public class Inheritance01 {

    
    public static void main(String[] args) {
        
        Cylinder c1 = new Cylinder();
        c1.radius = 6;
        c1.height = 10;
        
        System.out.printf("Area %.2f%n", c1.area());
        System.out.printf("Circumference : %.2f%n", c1.circumference());
        System.out.printf("Volume : %.2f%n", c1.volume());
    }
    
}
