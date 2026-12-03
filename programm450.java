
interface Authentication
{
    void login(String username,String password);
    void logout();
}
class AdminLogin implements Authentication
{
    @Override 
    public  void login(String username,String password)
    {
        if(username.equals("Admin") && password.equals("Admin123"))
        {
            System.out.println("login sucesuful");
        }
        else 
        {
            System.out.println("Login unsecesfull");
        }
    }
    @Override 
    public void logout()
    {
        System.out.println("Admin loged out:");

    }
}
class CustomerLogin implements Authentication
{
    @Override 
    public void  login(String username,String password)
    {
        if(username.equals("customer") && password.equals("customer123"))
        {
            System.out.println("Customer login sucessful..");
        }
        else 
        {
            System.out.println("Invslid customer login:");
        }
    }
    @Override 
    public void logout()
    {
        System.out.println("Customer logedout."); 
    }
}

class EmplyeeLogin implements Authentication
{
    @Override 
    public void login(String username,String password)
    {
        if(username.equals("Employee") && password.equals("Employee@123"))
        {
            System.out.println("Employee login Sucessful..");
        }
        else 
        {
            System.out.println("Invalid login Employee");
        }
    }
    @Override 
    public void logout()
    {
        System.out.println("Employee logged out:");
    }
}

public class programm450 {
    public static void main(String[] args) {
        
        Authentication aut;

        aut = new AdminLogin();
        aut.login("Admin", "Admin123");
        aut.logout();
        System.out.println("============================================================");

        aut = new CustomerLogin();
        aut.login("customer", "customer123");
        aut.logout();
        System.out.println("============================================================");

         aut = new EmplyeeLogin();
        aut.login("Emplyoee", "Employee@123");
        aut.logout();
        System.out.println("============================================================");    
    }
    
}
