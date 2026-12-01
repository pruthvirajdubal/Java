class order
{
    private double amount;

    public void setAmount(double amount)
    {
        if(amount >=0)
        {
            this.amount=amount;
        }else 
        {
            System.out.println("invalid amount..");
        }
    }
    public void Discount(double discount)
    {
        if(discount >0 && discount <= amount)
        {
            amount =amount - discount;
        }
    }
    public double getamount()
    {
        return amount;
    }
}

public class programm438 {
    public static void main(String[] args) {

        order obj = new order();

        obj.setAmount(10000);
        obj.Discount(1000);

        System.out.println("Final amount:"+obj.getamount());
        
    }
    
}
