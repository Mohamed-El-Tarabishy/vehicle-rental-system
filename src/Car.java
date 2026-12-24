/** INHERITANCE: a Car IS-A Vehicle. */
public class Car extends Vehicle {

    public Car(String model, double pricePerDay) {
        super(model, pricePerDay);      // call the parent constructor
    }

    @Override
    public String getType() { return "Car"; }

    // POLYMORPHISM (overriding): price x days
    @Override
    public double calculateCost(int days) {
        return getPricePerDay() * days;
    }
}
