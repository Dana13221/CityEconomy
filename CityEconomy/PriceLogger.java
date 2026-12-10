public class PriceLogger implements PriceObserver {

    @Override
    public void update(String productName, double oldPrice, double newPrice) {
        System.out.println("\n[УВЕДОМЛЕНИЕ]");
        System.out.println("Изменена цена товара: " + productName);
        System.out.println("Старая цена: " + String.format(java.util.Locale.US, "%.2f", oldPrice) + " руб.");
        System.out.println("Новая цена: " + String.format(java.util.Locale.US, "%.2f", newPrice) + " руб.");
    }
}
