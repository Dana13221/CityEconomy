public class HolidayDemandStrategy implements DemandStrategy {

    @Override
    public int calculateDemand(int people, double price, double initialPrice) {

        int normalDemand = new NormalDemandStrategy()
                .calculateDemand(people, price, initialPrice);

        return (int) Math.ceil(normalDemand * 1.5);
    }
}
