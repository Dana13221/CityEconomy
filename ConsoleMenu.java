import java.util.Scanner;

public class ConsoleMenu {

    private Scanner scanner = new Scanner(System.in);
    private City city;

    public ConsoleMenu(City city) {
        this.city = city;
    }

    public void run() {
        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("         ЭКОНОМИКА ГОРОДА");
            System.out.println("================================");
            System.out.println("1. Добавить товар");
            System.out.println("2. Создать компанию");
            System.out.println("3. Зарегистрировать жителя");
            System.out.println("4. Произвести товар");
            System.out.println("5. Купить товар");
            System.out.println("6. Обычный день");
            System.out.println("7. Праздничный день");
            System.out.println("8. Состояние экономики");
            System.out.println("9. Участники экономики");
            System.out.println("10. Загрузить тестовые данные");
            System.out.println("0. Выход");
            System.out.println("================================");

            choice = readInt("Ваш выбор: ");

            switch (choice) {
                case 1:
                    addProduct();
                    break;

                case 2:
                    addCompany();
                    break;

                case 3:
                    addPerson();
                    break;

                case 4:
                    produce();
                    break;

                case 5:
                    buy();
                    break;

                case 6:
                    city.simulate(false);
                    break;

                case 7:
                    city.simulate(true);
                    break;

                case 8:
                    city.showEconomy();
                    break;

                case 9:
                    city.showAgents();
                    break;

                case 10:
                    city.loadDemoData();
                    break;

                case 0:
                    System.out.println("Работа программы завершена!");
                    break;

                default:
                    System.out.println("Неверный пункт меню!");
            }

        } while (choice != 0);

        scanner.close();
    }

    private void addProduct() {
        System.out.print("Название товара: ");
        String name = scanner.nextLine();

        double price = readDouble("Начальная цена: ");

        city.addProduct(name, price);
    }

    private void addCompany() {
		city.showProducts();

        System.out.print("Название компании: ");
        String name = scanner.nextLine();

        int product = readInt("Номер производимого товара: ");

        city.addCompany(name, product);
    }

    private void addPerson() {
        System.out.print("Имя жителя: ");
        String name = scanner.nextLine();

        double money = readDouble("Начальное количество денег: ");

        city.addPerson(name, money);
    }

    private void produce() {
        city.showAgents();
        city.showProducts();

        int company = readInt("\nНомер компании: ");
        int product = readInt("Номер товара: ");
        int amount = readInt("Количество: ");

        city.produceProduct(company, product, amount);
    }

    private void buy() {
        city.showAgents();
        city.showProducts();

        int person = readInt("\nНомер жителя: ");
        int product = readInt("Номер товара: ");
        int amount = readInt("Количество: ");

        city.buyProduct(person, product, amount);
    }

    private int readInt(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число!");
            }
        }
    }

    private double readDouble(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Double.parseDouble(
                        scanner.nextLine().replace(',', '.')
                );
            } catch (NumberFormatException e) {
                System.out.println("Введите корректное число!");
            }
        }
    }
}
