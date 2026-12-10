public interface PriceObserver {
    void update(String productName, double oldPrice, double newPrice);
}
