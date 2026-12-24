import java.io.Serializable;

/**
 * ABSTRACTION: Vehicle is abstract. It keeps what all vehicles share.
 * We can create a Car, a Bike or a Truck, but never just a "Vehicle".
 */
public abstract class Vehicle implements Rentable, Serializable {

    // ENCAPSULATION: private fields
    private String model;
    private double pricePerDay;
    private boolean available = true;

    public Vehicle(String model, double pricePerDay) {
        setModel(model);
        setPricePerDay(pricePerDay);
    }

    // ABSTRACT METHOD: every child class must write its own
    public abstract String getType();

    public String getModel() { return model; }

    public double getPricePerDay() { return pricePerDay; }

    @Override
    public boolean isAvailable() { return available; }

    public void setAvailable(boolean available) { this.available = available; }

    // The setters refuse wrong values
    public void setModel(String model) {
        if (model.trim().isEmpty())
            throw new RentalException("The model cannot be empty.");
        this.model = model;
    }

    public void setPricePerDay(double pricePerDay) {
        if (pricePerDay <= 0)
            throw new RentalException("The price must be more than 0.");
        this.pricePerDay = pricePerDay;
    }

    public String getStatus() {
        if (available) return "Available";
        return "Rented";
    }

    // The text we see in the Rent list
    @Override
    public String toString() {
        return getType() + " - " + model + " (" + getStatus() + ")";
    }
}
