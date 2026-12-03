
interface Bank
{
    void  deposit(double amount);
    void  withdraw(double amount);
}
class SBIbank implements  Bank 
{
    @Override 
    public  void deposit(double amount)
    {
        System.out.println("SBI Withdraw:"+amount);
    }
    @Override 
    public void withdraw(double amount)
    {
        System.out.println(0);
    }
}
class HDFCbank implements  Bank
{
    @Override 
    public  void deposit(double amount)
    {
        System.out.println("HDFC:Deposit:"+amount);
    }
    @Override 
    public  void withdraw(double amount)
    {
        System.out.println("HDFC withdraw:"+amount);
    }
}

public class programm446 {
    public static void main(String[] args) {
        Bank bobj;

        bobj = new SBIbank();
        bobj.deposit(10000);
        bobj.withdraw(3000);
        System.out.println("=====================================");
        bobj = new HDFCbank();
        bobj.deposit(20000);
        bobj.withdraw(5000);
    }
}
