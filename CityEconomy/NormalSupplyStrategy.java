public class NormalSupplyStrategy implements SupplyStrategy {

    @Override
    public int calculateSupply(int forecastDemand, int currentStock) {
        return (int) Math.ceil(forecastDemand * 0.7);
    }
}
