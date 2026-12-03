interface payment
{
    void pay (double amount);
}
class UPI implements  payment
{
    @Override 
    public  void pay(double amount)
    {
        System.out.println("UPI using payment:"+amount);
    }
}
class CARD implements  payment
{
    @Override 
    public  void  pay(double amount)
    {
        System.out.println("CARD using payment.."+amount);
    }
}
class CASH implements  payment
{
    @Override 
    public  void pay(double amount)
    {
        System.out.println("CASH using payment.."+amount);
    }
}

public class programm445 {
    public static void main(String[] args) {
        payment p;

        p = new UPI();
        p.pay(1500);

        p = new CARD();
        p.pay(25000);

        p = new CASH();
        p.pay(1000);
    }
}
