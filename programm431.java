class BankAccount
{//public eg
    public String accountholer;
    public double balance;

    public void showBalance()
    {
        System.out.println("Balance:"+balance);
    }
}
public class programm431 {
 
    public static void main(String[] args) {
        
        BankAccount ba= new BankAccount();

        ba.accountholer= "pruthvi";
        ba.balance=50000;

        ba.showBalance();
    }
}
