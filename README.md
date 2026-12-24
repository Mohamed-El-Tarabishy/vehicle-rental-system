<p><img src="docs/cover.svg" width="100%" alt="A car, a bike and a truck, each with its own price rule"></p>

# Vehicle Rental System

A desktop app for a small rental office, written in Java with Swing. It manages cars, bikes, trucks and customers, prices each rental, and keeps its data between runs.

<p><img src="docs/demo.gif" width="100%" alt="Demo: renting a car for 3 days, a bike for 7 days with 10% off, an error when a rented car is picked again, and a return"></p>

## What it does

- Add vehicles and customers through simple forms
- Rent a vehicle for a number of days and return it later
- Price each rental by vehicle type:

| Vehicle | Price rule |
| --- | --- |
| Car | price × days |
| Bike | price × days, with 10% off for 7 days or more |
| Truck | price × days + 200 EGP insurance |

- Show the total income and the status of every vehicle
- Save automatically on exit and load on start
- Show a clear message for wrong input instead of crashing

## Run it

**Download it:** get `vehicle-rental-system-1.0.jar` from the [latest release](https://github.com/Mohamed-El-Tarabishy/vehicle-rental-system/releases/latest). You need Java 8 or newer.

```
java -jar vehicle-rental-system-1.0.jar
```

**Or build it from the source.** You need JDK 8 or newer.

```
javac -d bin src/*.java
java -cp bin Main
```

The app creates `save.data` in the folder you run it from. Delete that file to start again with the sample data.

## How it is built

```mermaid
classDiagram
    direction TB
    class Rentable {
        <<interface>>
        +calculateCost(days) double
        +isAvailable() boolean
    }
    class Vehicle {
        <<abstract>>
        -model
        -pricePerDay
        +getType()* String
    }
    class Rental {
        -active
        +close()
    }
    class RentalAgency {
        +rent(customer, vehicle, days)
        +getTotalIncome() double
    }
    Rentable <|.. Vehicle
    Vehicle <|-- Car
    Vehicle <|-- Bike
    Vehicle <|-- Truck
    RentalAgency o-- Vehicle
    RentalAgency o-- Customer
    RentalAgency o-- Rental
    Rental o-- Vehicle
    Rental o-- Customer
    Rental *-- Invoice
```

| Part | Classes | Idea |
| --- | --- | --- |
| Vehicles | `Rentable`, `Vehicle`, `Car`, `Bike`, `Truck` | One interface and one abstract class; each type overrides its own price rule |
| Rentals | `Customer`, `Rental`, `Invoice` | A rental creates and owns its invoice, but only uses the customer and vehicle |
| Office | `RentalAgency`, `RentalException` | Holds the lists and checks the rules before a rental is created |
| Storage | `FileManager` | Saves and loads the whole agency with Java serialization |
| Window | `RentalGUI`, `Main` | Swing tables, forms and buttons |

## Known limits and next steps

- `RentalAgency.rent()` does not check for a missing customer or vehicle. Add the check and a test for it.
- There are no automated tests yet. Start with the three price rules.
- Prices use `double`; money should use whole piastres or `BigDecimal`.
- There is no search, filter or delete for vehicles and customers.

## Author

**Mohamed El Tarabishy**, Computer Science student at the Arab Academy for Science, Technology and Maritime Transport (AASTMT), College of Computing and Information Technology.

Built for the Object-Oriented Programming course, December 2026, and submitted as a team project.

**AI use:** an AI assistant (Claude) helped with parts of the code and the documentation.
