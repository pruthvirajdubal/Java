
class ATM 
{
    private double balance =50000;

    public void withdraw(double amount)
    {
        if(amount<=balance)
        {
            balance = balance -amount;

            System.out.println("withdraw sucesufull..");
            System.out.println("balance:"+balance);
        }
        else 
        {
            System.out.println("insufficient balance:");
        }
    }
}
public class programm436 {
    public static void main(String[] args) {

        ATM arm = new ATM();

        arm.withdraw(5000);
        
    }
    
}
