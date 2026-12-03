//interface program
interface payment
{
    void pay();
}

class UPI implements payment
{
   public   void pay()
    {
        System.out.println("payment using upi.");
    }
}

public class programm442 {

    public static void main(String[] args) {
        payment pobj = new UPI();
        pobj.pay();
    }
    
}
