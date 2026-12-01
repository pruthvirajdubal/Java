
class Employee 
{
    protected String employeename ="pruthvi";

    protected void Displayname()
    {
        System.out.println(employeename);
    }
}
class Manager extends Employee
{
    public void showManger()
    {
        Displayname();;
    }
}

public class programm439 {
    public static void main(String[] args) {
        Manager mobj = new Manager();

        mobj.showManger();
    }
    
}
