class Employee
{
    public int employeeid;
    public String employeename;

    public void DisplayEmployee()
    {
        System.out.println(employeeid);
        System.out.println(employeename);
    }
}

public class programm432 {
    public static void main(String[] args) {
        
        Employee eobj = new Employee();

        eobj.employeeid=101;
        eobj.employeename="Rahul patil";

        eobj.DisplayEmployee();
    }
    
}
