import java.util.ArrayList;
import java.util.Collections;

public class InventoryDemo {
    public static void main(String[] args) {

        Book book1 = new Book(7495, "Gone Girl", 11.99, "Gillian Flynn", "9780307588364");
        Book book2 = new Book(7743, "Deep Work", 19.00, "Cal Newport", "9780349411903");
        Book book3 = new Book(7563, "Thinking Fast And Slow", 18.50, "Daniel Kahneman", "9780374533557");

        ElectronicItem item1 = new ElectronicItem(4521, "Samsung Galaxy Buds Pro", 149.99, 12);
        ElectronicItem item2 = new ElectronicItem(4374, "Logitech G Pro X Superlight Mouse", 159.99, 24);
        ElectronicItem item3 = new ElectronicItem(4734, "Logitech G735 Wireless Gaming Headset", 199.99, 24);

        ArrayList<Product> products = new ArrayList<>();

        products.add(book1);
        products.add(book2);
        products.add(book3);
        products.add(item1);
        products.add(item2);
        products.add(item3);

        // ispis prije sortiranja
        System.out.println("Product info before sorting:");
        for (Product product : products) {
            System.out.println(product.getProductInfo());
        }

        System.out.println("Description before sorting:");
        for (Product product : products) {
            System.out.println(product.getDescription());
        }

        Collections.sort(products);

        // ispis poslije sortiranja
        System.out.println("Product info after sorting:");
        for (Product product : products) {
            System.out.println(product.getProductInfo());
        }

        System.out.println("Description after sorting:");
        for (Product product : products) {
            System.out.println(product.getDescription());
        }

    }
}