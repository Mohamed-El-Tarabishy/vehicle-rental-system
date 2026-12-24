/** INTERFACE: the rules that every vehicle in the agency must follow. */
public interface Rentable {

    double calculateCost(int days);

    boolean isAvailable();
}
