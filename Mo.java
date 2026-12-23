
package rectangle01;
import java.lang.*;

class Rectangle
{
    public double length;
    public double breadth;
    
    public double area()
    {
        return length*breadth;
    }
    
    public double perimeter()
    {
        return 2*(length+breadth);
    }
}


public class Mo {

    
    public static void main(String[] args) {
        
        Rectangle r1 = new Rectangle();
        
        r1.breadth = 4;
        r1.length = 6;
        
        System.out.println("Area : "+r1.area());
        System.out.println("perimeter : " + r1.perimeter());
       
    }
    
}
