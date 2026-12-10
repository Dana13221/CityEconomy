public class Company extends EconomicAgent {

    private Product product;

    public Company(String name, Product product) {
        super(name);
        this.product = product;
    }

    public Product getProduct() {
        return product;
    }

    public void produce(Product product, int amount) {
        if (this.product != product) {
            System.out.println(getName()
                    + " не производит товар " + product.getName());
            return;
        }

        if (amount <= 0) {
            System.out.println("Количество должно быть положительным!");
            return;
        }

        product.addQuantity(amount);

        System.out.println(getName() + " произвела " + amount + " ед. товара " + product.getName());
    }

    @Override
    public void showInfo() {
        System.out.println("Компания: " + getName());
        System.out.println("Производит: " + product.getName());
    }
}
