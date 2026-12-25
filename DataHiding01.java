
package datahiding01;

class Rectangle
{
    private int length;
    private int breadth;
    
    public int getLength()
    {
        return length;
    }
    public void setLength(int l)
    {
        if( l > 0)
            length = l;
        else
            length = 0;
    }
    
    public int getBreadth()
    {
        return breadth;
    }
    public void setBreadth(int b)
    {
        if (b > 0)
            breadth = b;
        else
            breadth = 0;
    }
    
    public int area()
    {
        return length*breadth;
    }
    public int perimeter()
    {
        return 2*(length+breadth);
    }
    
    public boolean isSqure()
    {
        if (length == breadth)
            return true;
        else 
            return false;
    }
}

public class DataHiding01 {
       
    
    public static void main(String[] args) {
        
        Rectangle r = new Rectangle();
        
        r.setLength(20);
        r.setBreadth(10);
        System.out.println("Is Squre : "+r.isSqure());
        System.out.println("Area of rectangle is : "+r.area());
        System.out.println("Perimeter of rectangle is : "+r.perimeter());
    }
    
}
