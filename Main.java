public class Main {

    public static void main(String[] args) {
		City city = new City();
        ConsoleMenu menu = new ConsoleMenu(city);
        menu.run();
    }
}
