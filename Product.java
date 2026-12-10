public class Product {

    private String name;
    private double price;
    private double initialPrice;
    private int quantity;

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.initialPrice = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double getInitialPrice() {
        return initialPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        }
    }

    public void addQuantity(int amount) {
        if (amount > 0) {
            quantity += amount;
        }
    }

    public boolean removeQuantity(int amount) {
        if (amount > 0 && quantity >= amount) {
            quantity -= amount;
            return true;
        }

        return false;
    }

    public void showInfo() {
        System.out.println("Товар: " + name);
        System.out.println("Цена: " + price + " руб.");
        System.out.println("Количество: " + quantity);
    }
}
