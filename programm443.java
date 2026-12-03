//interface program
interface Bank
{
    void deposit(double amount);
    void withdraw(double amount);
}
class SBI implements Bank
{
    public  void  deposit(double amount)
    {
        System.out.println("Deposit:"+amount);
    }
    public  void withdraw(double amount)
    {
        System.out.println("Withdraw:"+amount);
    }
}
public class programm443 {
    public static void main(String[] args) {
        
        Bank bobj = new SBI();
        bobj.deposit(10000);
        bobj.withdraw(3000);
    }
    
}
