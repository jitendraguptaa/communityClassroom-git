
package employeemanagement;

class Employee
{
    private String employeeID;
    private String name;
    private double salary;
    
    public String getEmployeeID()
    {
        return employeeID;        
    }
    public String getName()
    {
        return name;
    }
    public double getSalary()
    {
        return salary;
    }
    public void setSalary(double s)
    {
        this.salary = s;
    }
    
    public Employee()
    {
        employeeID = "GE2333";
        name = "Vivaan Gupta";        
    }
    
    public Employee(String e,String n,double s)
    {
        employeeID = e;
        name = n;
        this.salary = s;
    }
    
    
    
    public String displayDeveloper()
    {
        return "Employee ID : "+ employeeID + "\n"
                + "Name : "+ name + "\n"
                + "Salary : "+ salary;
                
    }
    
    
}

class Developer extends Employee
{
    public String programmingLanguage;
    public String experience;
    
    public Developer()
    {
        this.programmingLanguage = "Java";
        this.experience = "5+";
    }
    public Developer(String id,String name , double salary , String p,String e)
    {
        super(id ,name ,salary);
        this.programmingLanguage = p;
        this.experience = e;
    }
    
    
    public String displayDevloper()
    {
        return displayDeveloper()+"\n"+"Programming Language : "+ programmingLanguage + "\n"
                + "Experience : "+ experience ;
    }
}


public class EmployeeManagement {

    
    public static void main(String[] args) {
        
        
        
        
        
        
        Developer d = new Developer("W93","Moka",30000,"C++","10+");
        System.out.println(d.displayDevloper());
    }
    
    
}
