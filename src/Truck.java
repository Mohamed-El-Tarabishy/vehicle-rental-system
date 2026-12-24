/** INHERITANCE: a Truck IS-A Vehicle. */
public class Truck extends Vehicle {

    private static final double INSURANCE = 200;

    public Truck(String model, double pricePerDay) {
        super(model, pricePerDay);
    }

    @Override
    public String getType() { return "Truck"; }

    // POLYMORPHISM (overriding): price x days + insurance
    @Override
    public double calculateCost(int days) {
        return getPricePerDay() * days + INSURANCE;
    }
}
