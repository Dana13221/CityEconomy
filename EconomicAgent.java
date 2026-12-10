public abstract class EconomicAgent {

    private String name;

    public EconomicAgent(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract void showInfo();
}
