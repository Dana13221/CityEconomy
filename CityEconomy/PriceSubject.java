import java.util.ArrayList;
import java.util.List;

public class PriceSubject {

    private List<PriceObserver> observers = new ArrayList<>();

    public void addObserver(PriceObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(PriceObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers(String name, double oldPrice, double newPrice) {
        for (PriceObserver observer : observers) {
            observer.update(name, oldPrice, newPrice);
        }
    }
}
