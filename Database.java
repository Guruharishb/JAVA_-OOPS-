import java.util.ArrayList;
import java.util.List;

public class Database {
   
    private List<Festival> fesdb;
    public List<Festival> getFesdb() {
        return fesdb;
    }
    public void setFesdb(List<Festival> fesdb) {
        this.fesdb = fesdb;
    }
    private List<Product> prodb;
    Database(){
        this.fesdb=new ArrayList<>();
        this.prodb=new ArrayList<>();
    }
    public int getDiscount(String name){
        for(int i=0;i<fesdb.size();i++){
            if(name.equals(fesdb.get(i).getName())){
                return fesdb.get(i).getDis();
            }
        }
        return 0;
        
    }
    public void addFestival(Festival fes){
        fesdb.add(fes);
    }
    public void addProduct(Product pro){
        prodb.add(pro);
    }
    public int getPrice(String name){
        for(int i=0;i<prodb.size();i++){
            if(name.equals(prodb.get(i).getProname())){
                return prodb.get(i).getProprice();
            }
        }
        return -1;
    }

}

