class paymentService
{
    public void makePayment(double amount)
    {
        System.out.println("Paymrnt sucessful..");
    }
}

public class programm434 {
    public static void main(String[] args) {
        paymentService ps =new paymentService();

        ps.makePayment(2500);
    }
    
}
