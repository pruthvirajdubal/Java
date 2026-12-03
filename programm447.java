
interface PAymentMetohd
{
    void pay(double amount);
    void refund(double amount);

}
class UPI  implements  PAymentMetohd
{
    @Override 
    public void pay(double amount)
    {
        System.out.println("UPI using:"+amount);
    }
    @Override 
    public  void  refund(double amount)
    {
        System.out.println("Refund amount"+amount+"using amont..");
    }
}
class CreditCard implements PAymentMetohd
{
    @Override 
    public  void pay(double amont)
    {
        System.out.println("Creditcard using paid:"+amont);
    }
    @Override 
    public void  refund(double amount)
    {
        System.out.println("Refund:"+amount+"using Creditcard");
    }
}
class DebitCard implements PAymentMetohd
{
    @Override 
    public  void pay(double amount)
    {
        System.out.println("paid"+amount+"to Debitcard");
    }
    @Override 
    public  void  refund(double amount)
    {
        System.out.println("Refund"+amount+"to cDebitcard");
    }
}
class NETbanking implements  PAymentMetohd
{
    @Override 
    public void pay(double amount)
    {
        System.out.println("paid:"+amount+"using NETBanking..");
    }
    @Override 
    public void refund(double amount)
    {
        System.out.println("Refund:"+amount+"to using NETBanking");
    }
}

public class programm447 {
    public static void main(String[] args) {
        PAymentMetohd paobj ;
        
        paobj = new UPI();
        paobj.pay(1499);
        System.out.println("===================================");

        paobj= new CreditCard();
        paobj.pay(2499);
        System.out.println("===================================");

         paobj = new DebitCard();
         paobj.pay(999);
        System.out.println("===================================");

        paobj = new NETbanking();
        paobj.pay(4999);
        System.out.println("===================================");

        paobj.refund(4999);
    }
    
}
