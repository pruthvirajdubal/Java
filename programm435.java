//PRIVATE

class BankAccount
{
    private int pin;

    public void setpin(int enterpin)
    {
        this.pin=pin;
    }

    public void varifypin(int enterpin)
    {
        if(this.pin==enterpin)
        {
            System.out.println("Login sucessful...");
        }else 
        {
            System.out.println("Invalid pin..");
        }
    }
}

public class programm435 {
    public static void main(String[] args) {
        BankAccount baobj = new BankAccount();

        baobj.setpin(1234);
        baobj.varifypin(1234);
        
    }
    
}
