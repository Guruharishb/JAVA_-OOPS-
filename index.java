import java.time.LocalDate;
import java.util.*;

public class index {
    public static void main(String[] args) {

        Database db = new Database();
        Scanner sc = new Scanner(System.in);

        
        db.addFestival(new Festival("Diwali", "2025-10-15", "2025-10-25", 20));
        db.addFestival(new Festival("NewYear", "2025-12-28", "2026-01-02", 15));

       
        db.addProduct(new Product("Laptop", 50000));
        db.addProduct(new Product("Mobile", 20000));
        db.addProduct(new Product("TV", 30000));

        System.out.println("Enter purchase date (yyyy-mm-dd): ");
        String purDate = sc.nextLine();
        LocalDate pDate = LocalDate.parse(purDate);

        System.out.println("Enter product name: ");
        String pname = sc.nextLine();

        System.out.println("Enter quantity: ");
        int qty = sc.nextInt();

        int price = db.getPrice(pname);
        if (price == -1) {
            System.out.println("Product not found");
            return;
        }

        int total = price * qty;

        int discount = 0;
        for(Festival fes : db.getFesdb()) {

            LocalDate sDate = LocalDate.parse(fes.getSdate());
            LocalDate eDate = LocalDate.parse(fes.getEdate());

            if( (pDate.isEqual(sDate) || pDate.isAfter(sDate)) &&
                (pDate.isEqual(eDate) || pDate.isBefore(eDate))
            ){
                discount = fes.getDis();
                break;
            }
        }

        int finalAmount = total - (total * discount / 100);

        System.out.println("Original Amount : " + total);
        System.out.println("Discount Applied: " + discount + "%");
        System.out.println("Final Amount    : " + finalAmount);
    }
}
