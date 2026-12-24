import java.io.Serializable;

/** One rental: which customer took which vehicle, and the invoice. */
public class Rental implements Serializable {

    private final Customer customer;    // AGGREGATION: exists without the rental
    private final Vehicle vehicle;      // AGGREGATION: exists without the rental
    private final Invoice invoice;      // COMPOSITION: created here, belongs to this rental
    private boolean active = true;

    public Rental(Customer customer, Vehicle vehicle, int days) {
        this.customer = customer;
        this.vehicle = vehicle;
        // POLYMORPHISM: Java uses the price rule of the real vehicle (Car, Bike or Truck)
        this.invoice = new Invoice(days, vehicle.calculateCost(days));
        vehicle.setAvailable(false);
    }

    // The customer brings the vehicle back
    public void close() {
        active = false;
        vehicle.setAvailable(true);
    }

    public Customer getCustomer() { return customer; }

    public Vehicle getVehicle() { return vehicle; }

    public Invoice getInvoice() { return invoice; }

    public boolean isActive() { return active; }

    public String getStatus() {
        if (active) return "Active";
        return "Returned";
    }

    // The text we see in the Return list
    @Override
    public String toString() {
        return vehicle.getModel() + " - " + customer.getName();
    }
}
