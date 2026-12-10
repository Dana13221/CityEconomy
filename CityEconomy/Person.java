public class Person extends EconomicAgent {

    private double money;

    public Person(String name, double money) {
        super(name);
        this.money = money;
    }

    public void buy(Product product, int amount) {

        double cost = product.getPrice() * amount;

        if (amount > 0 && product.getQuantity() >= amount
                && money >= cost) {

            product.removeQuantity(amount);
            money -= cost;

            System.out.println(getName() + " купил(а) "
                    + amount + " ед. " + product.getName()
                    + " за "
                    + String.format(java.util.Locale.US, "%.2f", cost)
                    + " руб.");

        } else {
            System.out.println(getName() + " не смог(ла) купить "
                    + product.getName());
        }
    }

    public double getMoney() {
        return money;
    }

    @Override
    public void showInfo() {
        System.out.println("Житель: " + getName());
        System.out.println("Деньги: "
                + String.format(java.util.Locale.US, "%.2f", money)
                + " руб.");
    }
}
