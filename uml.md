# UML-диаграмма проекта

Диаграмма показывает структуру классов и связи между ними.

```mermaid
classDiagram

    class EconomicAgent {
        <<abstract>>
        -String name
        +EconomicAgent(String name)
        +getName() String
        +showInfo()*
    }

    class Company {
        -Product product
        +Company(String name, Product product)
        +getProduct() Product
        +produce(Product product, int amount)
        +showInfo()
    }

    class Person {
        -double money
        +Person(String name, double money)
        +buy(Product product, int amount)
        +getMoney() double
        +showInfo()
    }

    class Product {
        -String name
        -double price
        -double initialPrice
        -int quantity
        +getName() String
        +getPrice() double
        +getQuantity() int
        +setPrice(double price)
        +addQuantity(int amount)
        +removeQuantity(int amount) boolean
        +showInfo()
    }

    class City {
        -List~Product~ products
        -List~Company~ companies
        -List~Person~ people
        -Market market
        +addProduct()
        +addCompany()
        +addPerson()
        +simulate(boolean holiday)
        +showEconomy()
    }

    class Market {
        -DemandStrategy demandStrategy
        -SupplyStrategy supplyStrategy
        -PriceSubject priceSubject
        -Map~Product, Integer~ previousDemand
        +setDemandStrategy()
        +setSupplyStrategy()
        +simulate()
    }

    class DemandStrategy {
        <<interface>>
        +calculateDemand(int people, double price, double initialPrice) int
    }

    class NormalDemandStrategy {
        +calculateDemand() int
    }

    class HolidayDemandStrategy {
        +calculateDemand() int
    }

    class SupplyStrategy {
        <<interface>>
        +calculateSupply(int demand, int currentStock) int
    }

    class NormalSupplyStrategy {
        +calculateSupply() int
    }

    class PriceObserver {
        <<interface>>
        +update(String productName, double oldPrice, double newPrice)
    }

    class PriceLogger {
        +update(String productName, double oldPrice, double newPrice)
    }

    class PriceSubject {
        -List~PriceObserver~ observers
        +addObserver(PriceObserver observer)
        +removeObserver(PriceObserver observer)
        +notifyObservers()
    }

    class ConsoleMenu {
        +showMenu()
    }

    class Main {
        +main(String[] args)
    }

    EconomicAgent <|-- Company
    EconomicAgent <|-- Person

    DemandStrategy <|.. NormalDemandStrategy
    DemandStrategy <|.. HolidayDemandStrategy

    SupplyStrategy <|.. NormalSupplyStrategy

    PriceObserver <|.. PriceLogger

    Company --> Product : производит
    Person --> Product : покупает

    City o-- Product
    City o-- Company
    City o-- Person
    City --> Market

    Market --> DemandStrategy
    Market --> SupplyStrategy
    Market --> PriceSubject

    PriceSubject o-- PriceObserver

    ConsoleMenu --> City
    Main --> ConsoleMenu
