import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class Market {

    private DemandStrategy demandStrategy;
    private SupplyStrategy supplyStrategy;
    private PriceSubject priceSubject;

    private Map<Product, Integer> previousDemand = new HashMap<>();

    public Market(DemandStrategy demandStrategy,
                  SupplyStrategy supplyStrategy,
                  PriceSubject priceSubject) {

        this.demandStrategy = demandStrategy;
        this.supplyStrategy = supplyStrategy;
        this.priceSubject = priceSubject;
    }

    public void setDemandStrategy(DemandStrategy strategy) {
        demandStrategy = strategy;
    }

    public void setSupplyStrategy(SupplyStrategy strategy) {
        supplyStrategy = strategy;
    }

    public void simulate(Product product,
                         Company company,
                         List<Person> people) {

        int demand = demandStrategy.calculateDemand(
                people.size(),
                product.getPrice(),
                product.getInitialPrice()
        );

        int forecast = previousDemand.getOrDefault(
                product, people.size() * 2
        );

        int production = supplyStrategy.calculateSupply(
                forecast,
                product.getQuantity()
        );

        System.out.println("\n========== РЫНОК ==========");
        System.out.println("Товар: " + product.getName());
        System.out.println("Прогноз спроса: " + forecast);
        System.out.println("Фактический спрос: " + demand);
        System.out.println("План производства: " + production);

        if (production > 0) {
            company.produce(product, production);
        }

        int supply = product.getQuantity();

        System.out.println("Предложение: " + supply);

        int sold = 0;
        int remainingDemand = demand;

        for (int i = 0; i < people.size(); i++) {
            Person person = people.get(i);

            // Равномерно распределяем спрос между жителями
            int personDemand = demand / people.size();

            if (i < demand % people.size()) {
				personDemand++;
				}

            int affordable = (int) (
                    person.getMoney() / product.getPrice()
            );

            int amount = Math.min(
                    personDemand,
                    Math.min(affordable, product.getQuantity())
            );

            if (amount > 0) {
                person.buy(product, amount);
                sold += amount;
                remainingDemand -= amount;
            }
        }

        System.out.println("\nПродано товара: " + sold);
        System.out.println("Осталось товара: " + product.getQuantity());

        double oldPrice = product.getPrice();
        double newPrice = oldPrice;

        if (demand > supply) {
            newPrice = oldPrice * 1.2;
            System.out.println("Спрос превышает предложение.");
        } else if (supply > demand) {
            newPrice = oldPrice * 0.9;
            System.out.println("Предложение превышает спрос.");
        } else {
            System.out.println("Спрос и предложение равны.");
        }

        product.setPrice(newPrice);

        if (oldPrice != newPrice) {
            priceSubject.notifyObservers(
                    product.getName(),
                    oldPrice,
                    newPrice
            );
        }

        previousDemand.put(product, demand);

        System.out.println("Новая цена: " + String.format(java.util.Locale.US, "%.2f", product.getPrice()) + " руб.");
    }
}
