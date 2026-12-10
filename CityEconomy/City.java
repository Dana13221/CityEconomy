import java.util.ArrayList;
import java.util.List;

public class City {

    private List<Product> products = new ArrayList<>();
    private List<Company> companies = new ArrayList<>();
    private List<Person> people = new ArrayList<>();

    private PriceSubject priceSubject;
    private Market market;
    private boolean demoLoaded = false;

    public City() {
        priceSubject = new PriceSubject();
        priceSubject.addObserver(new PriceLogger());

        market = new Market(
                new NormalDemandStrategy(),
                new NormalSupplyStrategy(),
                priceSubject
        );
    }

    public void addProduct(String name, double price) {
        if (name.trim().isEmpty() || price <= 0) {
            System.out.println("Некорректные данные!");
            return;
        }

        for (Product product : products) {
            if (product.getName().equalsIgnoreCase(name.trim())) {
                System.out.println("Такой товар уже существует!");
                return;
            }
        }

        products.add(new Product(name.trim(), price, 0));
        System.out.println("Товар добавлен!");
    }

    public void addCompany(String name, int productIndex) {
        if (name.trim().isEmpty()
                || !validIndex(productIndex, products.size())) {
            System.out.println("Некорректные данные!");
            return;
        }

        Product selectedProduct = products.get(productIndex - 1);

        for (Company company : companies) {
            if (company.getProduct() == selectedProduct) {
                System.out.println(
                        "У этого товара уже есть производитель!"
                );
                return;
            }
        }

        companies.add(new Company(name.trim(), selectedProduct));

        System.out.println("Компания добавлена!");
    }

    public void addPerson(String name, double money) {
        if (name.trim().isEmpty() || money < 0) {
            System.out.println("Некорректные данные!");
            return;
        }

        people.add(new Person(name.trim(), money));
        System.out.println("Житель зарегистрирован!");
    }

    public void showProducts() {
        System.out.println("\n--- ТОВАРЫ ---");

        if (products.isEmpty()) {
            System.out.println("Товаров пока нет.");
            return;
        }

        for (int i = 0; i < products.size(); i++) {
            System.out.println("\n" + (i + 1) + ".");
            products.get(i).showInfo();
        }
    }

    public void showAgents() {
        System.out.println("\n--- КОМПАНИИ ---");

        if (companies.isEmpty()) {
            System.out.println("Компаний пока нет.");
        }

        for (int i = 0; i < companies.size(); i++) {
            System.out.println("\n" + (i + 1) + ".");
            companies.get(i).showInfo();
        }

        System.out.println("\n--- ЖИТЕЛИ ---");

        if (people.isEmpty()) {
            System.out.println("Жителей пока нет.");
        }

        for (int i = 0; i < people.size(); i++) {
            System.out.println("\n" + (i + 1) + ".");
            people.get(i).showInfo();
        }
    }

    public void produceProduct(int companyIndex,
                               int productIndex,
                               int amount) {

        if (!validIndex(companyIndex, companies.size())
                || !validIndex(productIndex, products.size())
                || amount <= 0) {
            System.out.println("Некорректные данные!");
            return;
        }

        companies.get(companyIndex - 1)
                .produce(products.get(productIndex - 1), amount);
    }

    public void buyProduct(int personIndex,
                           int productIndex,
                           int amount) {

        if (!validIndex(personIndex, people.size())
                || !validIndex(productIndex, products.size())
                || amount <= 0) {
            System.out.println("Некорректные данные!");
            return;
        }

        people.get(personIndex - 1)
                .buy(products.get(productIndex - 1), amount);
    }

    private boolean validIndex(int index, int size) {
        return index >= 1 && index <= size;
    }

    public void simulate(boolean holiday) {
        if (products.isEmpty()) {
            System.out.println("Сначала добавьте товары!");
            return;
        }

        if (companies.isEmpty() || people.isEmpty()) {
            System.out.println(
                    "Добавьте хотя бы одну компанию и одного жителя!"
            );
            return;
        }

        if (holiday) {
            market.setDemandStrategy(new HolidayDemandStrategy());
            System.out.println("\n--- ПРАЗДНИЧНЫЙ ДЕНЬ ---");
        } else {
            market.setDemandStrategy(new NormalDemandStrategy());
            System.out.println("\n--- ОБЫЧНЫЙ ДЕНЬ ---");
        }

        for (Product product : products) {
            Company producer = null;

            for (Company company : companies) {
                if (company.getProduct() == product) {
                    producer = company;
                    break;
                }
            }

            if (producer == null) {
                System.out.println(
                        "\nДля товара " + product.getName()
                                + " пока нет производителя."
                );
                continue;
            }

            market.simulate(product, producer, people);
        }
    }

    public void showEconomy() {
        showProducts();
        showAgents();
    }

    public void loadDemoData() {
		if (demoLoaded) {
			System.out.println("Тестовые данные уже загружены!");
            return;
        }

        Product bread = new Product("Хлеб", 50, 0);
        Product milk = new Product("Молоко", 80, 0);

        products.add(bread);
        products.add(milk);

        companies.add(new Company("Хлебозавод", bread));
        companies.add(new Company("Молочный завод", milk));

        people.add(new Person("Анна", 3000));
        people.add(new Person("Иван", 4000));
        people.add(new Person("Мария", 5000));

        companies.get(0).produce(bread, 5);
        companies.get(1).produce(milk, 5);

        demoLoaded = true;

        System.out.println("Тестовые данные успешно загружены!");
    }
}
