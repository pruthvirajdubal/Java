interface SalaryCalculet
{
    double claculatesalary(double salary);
}

class Developer implements SalaryCalculet
{
    @Override 
    public double claculatesalary(double salary)
    {
        double bouns = salary * 0.20;
        return salary + bouns;
    }
}

class Tester implements SalaryCalculet
{
    @Override 
    public double claculatesalary(double salary)
    {
        double bouns = salary * 0.10;
        return salary + bouns;
    }
}

class MAnager implements SalaryCalculet
{
    @Override 
    public double claculatesalary(double salary)
    {
        double bouns = salary * 0.30;
        return salary + bouns;
    }
}

public class programm449 {
    public static void main(String[] args) {
        SalaryCalculet scobj;

        scobj = new Developer();
        System.out.println("Developer salary:" + scobj.claculatesalary(50000));
        System.out.println("===============================================");

        scobj = new Tester();
        System.out.println("Tester salary:" + scobj.claculatesalary(50000));
        System.out.println("===============================================");

        scobj = new MAnager();
        System.out.println("manager salary:" + scobj.claculatesalary(50000));
        System.out.println("===============================================");
    }
}