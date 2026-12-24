import java.io.Serializable;

/** ENCAPSULATION: the customer's data is private, checked, and the phone is hidden. */
public class Customer implements Serializable {

    private String name;
    private String phone;

    public Customer(String name, String phone) {
        setName(name);
        setPhone(phone);
    }

    public String getName() { return name; }

    // Shows only the last 3 digits
    public String getHiddenPhone() {
        return "********" + phone.substring(8);
    }

    public void setName(String name) {
        if (name.trim().isEmpty())
            throw new RentalException("The name cannot be empty.");
        this.name = name;
    }

    // The phone must be 01 and then 9 more digits
    public void setPhone(String phone) {
        if (!phone.matches("01[0-9]{9}"))
            throw new RentalException("The phone must be 11 digits and start with 01.");
        this.phone = phone;
    }

    @Override
    public String toString() { return name; }
}
