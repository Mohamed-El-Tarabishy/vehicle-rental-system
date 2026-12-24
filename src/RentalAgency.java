import java.io.Serializable;
import java.util.ArrayList;

/** AGGREGATION: the agency HAS vehicles, customers and rentals, saved in ArrayLists. */
public class RentalAgency implements Serializable {

    private final ArrayList<Vehicle> vehicles = new ArrayList<>();
    private final ArrayList<Customer> customers = new ArrayList<>();
    private final ArrayList<Rental> rentals = new ArrayList<>();

    // POLYMORPHISM (overloading): the same name "add", but different parameters
    public void add(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public void add(Customer customer) {
        customers.add(customer);
    }

    // Checks everything, then creates the rental
    public void rent(Customer customer, Vehicle vehicle, int days) {
        if (days < 1)
            throw new RentalException("The days must be 1 or more.");
        if (!vehicle.isAvailable())
            throw new RentalException(vehicle.getModel() + " is already rented.");
        rentals.add(new Rental(customer, vehicle, days));
    }

    // The rentals that are not returned yet
    public ArrayList<Rental> getActiveRentals() {
        ArrayList<Rental> result = new ArrayList<>();
        for (Rental rental : rentals)
            if (rental.isActive())
                result.add(rental);
        return result;
    }

    public double getTotalIncome() {
        double sum = 0;
        for (Rental rental : rentals)
            sum = sum + rental.getInvoice().getTotal();
        return sum;
    }

    public ArrayList<Vehicle> getVehicles() { return vehicles; }

    public ArrayList<Customer> getCustomers() { return customers; }

    public ArrayList<Rental> getRentals() { return rentals; }
}
