
package cylinder01;


class Cylinder
{
    public double radius;
    public double height;
    
    public double lidArea()
    {
        return Math.PI*radius*radius;
    }
    
    public double totalSurfaceArea()
    {
        return 2*Math.PI*radius*(radius+height);
    }
    public double volume()
    {
        return Math.PI*radius*radius*height;
    }
    public double circumference()
    {
        return 2*Math.PI*radius;
    }
    
}



public class Cylinder01 {

    
    public static void main(String[] args) {
        Cylinder c1 = new Cylinder();
        c1.radius= 4;
        c1.height= 6;
        
        System.out.println("lidArea is: "+c1.lidArea());
        System.out.println("totalSurfaceArea is: "+c1.totalSurfaceArea());
        System.out.println("volume is: "+c1.volume());
        System.out.println("circumference is "+c1.circumference());
    }
    
}
