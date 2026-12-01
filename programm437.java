class user
{
    private String passwoord;

    public void setpassword(String password)
    {
        if(password.length() >=7)
        {
            this.passwoord=password;

            System.out.println("Password created..");
        }
        else
        {
            System.out.println("password must be contain 7 charecter..");
        }
    }
}
public class programm437 {
    public static void main(String[] args) {
                        user uobj = new user();
                        uobj.setpassword("java@123");       
    }
    
}
