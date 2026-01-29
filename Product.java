public class Product{
    String name;
    private int price;
    Product(String n, int p){
        name=n;
        price=p;
    }
    public String getProname(){
        return name;
    }
    public int getProprice(){
        return price;
    }
}
