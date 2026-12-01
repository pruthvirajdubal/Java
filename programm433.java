
class product 
{
    public int productid;
    public String productname;
    public double price;


    public void Displayproduct()
    {
        System.out.println("productid:"+productid);
        System.out.println("Productnasme"+productname);
        System.out.println("Prioce"+price);
    }
}
public class programm433 {
 public static void main(String[] args) {
    
    product pboj = new product();

    pboj.productid=202;
    pboj.productname="LEPTOP";
    pboj.price=55000;

    pboj.Displayproduct();
 }   
}
