public class ElectronicItem extends Product {
    private int warrantyMonths;

    public ElectronicItem(int productID, String name, double price, int warrantyMonths) {
        super(productID, name, price);
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public String getDescription() {
        return super.getProductInfo() + ", Trajanje jamstva: " + warrantyMonths;
    }

    @Override
    public int compareTo(Product o) {
        return Double.valueOf(price).compareTo(o.price);
    }
}
