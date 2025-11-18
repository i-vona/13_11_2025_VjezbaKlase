public abstract class Product implements Comparable<Product>{
    int productID;
    String name;
    double price;

    public Product(int productID, String name, double price) {
        this.productID = productID;
        this.name = name;
        this.price = price;
    }

    public abstract String getDescription();

    public String getProductInfo() {
        return "ID proizvoda: " + productID + ", Naziv: " + name + ", Cijena: " + price;
    }

    @Override
    public int compareTo(Product o) {
        return Double.valueOf(price).compareTo(o.price);
    }
}
