public class NormalDemandStrategy implements DemandStrategy {

    @Override
    public int calculateDemand(int people, double price, double initialPrice) {

        int demandPerPerson;

        if (price <= initialPrice * 0.8) {
            demandPerPerson = 3;
        } else if (price <= initialPrice * 1.2) {
            demandPerPerson = 2;
        } else if (price <= initialPrice * 2) {
            demandPerPerson = 1;
        } else {
            demandPerPerson = 0;
        }

        return people * demandPerPerson;
    }
}
