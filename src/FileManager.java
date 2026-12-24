import java.io.*;
import javax.swing.JOptionPane;

/** BONUS 1 (save and load): all the data is in one file, save.data. */
public class FileManager {

    private static final String FILE = "save.data";

    // Called automatically when the window closes
    public static void save(RentalAgency agency) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE))) {
            out.writeObject(agency);
            System.out.println("Data saved to " + FILE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error: the data could not be saved.");
        }
    }

    // Called automatically when the program starts
    public static RentalAgency load() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE))) {
            RentalAgency agency = (RentalAgency) in.readObject();
            System.out.println("Data loaded from " + FILE);
            return agency;
        } catch (FileNotFoundException e) {             // first run: there is no file yet
            return sampleData();
        } catch (Exception e) {                         // the file is damaged
            JOptionPane.showMessageDialog(null, "Error: save.data is damaged. Starting with sample data.");
            return sampleData();
        }
    }

    // Some data, so the program is not empty the first time
    private static RentalAgency sampleData() {
        RentalAgency agency = new RentalAgency();
        agency.add(new Car("Toyota Corolla", 900));
        agency.add(new Car("Hyundai Elantra", 1000));
        agency.add(new Bike("Yamaha MT-07", 400));
        agency.add(new Truck("Isuzu NPR", 1500));
        agency.add(new Customer("Omar Hassan", "01012345678"));
        agency.add(new Customer("Sara Mahmoud", "01198765432"));
        return agency;
    }
}
