import java.io.Serializable;

/** The bill of one rental. It is created only inside a Rental. */
public class Invoice implements Serializable {

    private final int days;
    private final double total;

    public Invoice(int days, double total) {
        this.days = days;
        this.total = total;
    }

    public int getDays() { return days; }

    public double getTotal() { return total; }
}
