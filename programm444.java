//interface program
interface camera
{
    void takephoto();
}
interface GPS
{
    void getlocation();
}
class Smartphont implements  camera,GPS
{
    public  void takephoto()
    {
        System.out.println("Photo captured");
    }
    public  void getlocation()
    {
        System.out.println("Location Detected,,");
    }
}
public class programm444 {
 public static void main(String[] args) {
    Smartphont cobj = new Smartphont();

    cobj.takephoto();
    cobj.getlocation();
 }   
}
