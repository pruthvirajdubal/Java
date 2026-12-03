import java.text.ListFormat.Style;

interface Notification
{
    void sendNotification(String message);
}
class EmailNotification implements Notification
{
    @Override 
    public void sendNotification(String message)
    {
        System.out.println("EmailNotification:"+message);
    }
}
class SMSNotification implements  Notification
{
    @Override 
    public void sendNotification(String message)
    {
        System.out.println("SMS Notification:"+message);
    }
}
class WhtsAppNotification implements Notification
{
    @Override 
    public void sendNotification(String massage)
    {
        System.out.println("WhatsApp Notification:"+massage);
    }
}
public class programm448 {
    public static void main(String[] args) {
        Notification nobj;

        nobj= new EmailNotification();
        nobj.sendNotification("your order comfirm");
        System.out.println("===================================");

        nobj= new SMSNotification();
        nobj.sendNotification("your otp 458245");
        System.out.println("===================================");

        nobj= new WhtsAppNotification();
        nobj.sendNotification("congratulationssssss....");
        System.out.println("===================================");
    }
}
