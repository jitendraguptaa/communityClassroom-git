
package studenttest;

class Student
{
    public long rollNo;
    public String name;
    public String course;
    public int m1 , m2 , m3;
    
    public int total()
    {
        return m1+m2+m3;
    }
    public double average()
    {
        return total()/3.0;
    }
    public char grade()
    {
        if(average()>=80)
            return 'A';
        else if(average()>=60)
            return 'B';
        else if(average()>=40)
            return 'C';
        else
            return 'F';
     
    }
    
    public String details()
    {
        return "Roll Number : "+ rollNo +"\n"+ "Name : "+name+"\n"+"Course : "+course;
    }
}
public class StudentTest {

    
    public static void main(String[] args) {
        
        Student s1 = new Student();
        
        s1.rollNo = 23123;
        s1.name = "Rahul";
        s1.course = "BCA";
        s1.m1 = 80;
        s1.m2 = 50;
        s1.m3 = 70;
        
        System.out.println("Student Details");
        System.out.println(s1.details());
        System.out.println("Total :  "+ s1.total());
        System.out.printf("Average marks is : %.2f%n", s1.average());
        System.out.println("Grade is : "+s1.grade());
        
    }
    
}
