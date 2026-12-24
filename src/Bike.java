/** INHERITANCE: a Bike IS-A Vehicle. */
public class Bike extends Vehicle {

    public Bike(String model, double pricePerDay) {
        super(model, pricePerDay);
    }

    @Override
    public String getType() { return "Bike"; }

    // POLYMORPHISM (overriding): 10% discount for 7 days or more
    @Override
    public double calculateCost(int days) {
        double cost = getPricePerDay() * days;
        if (days >= 7)
            cost = cost * 90 / 100;
        return cost;
    }
}
