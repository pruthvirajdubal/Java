class vehicle{

    protected int speed= 90;

     protected void Displayspeed()
     {
        System.out.println("Speed:"+speed);
     }
}
class Car extends vehicle
{
    public void CarDetalis()
    {
        speed =150;
        Displayspeed();
    }
}

public class programm440 {
    public static void main(String[] args) {
        Car cr = new Car();

        cr.CarDetalis();
        
    }
    
}
