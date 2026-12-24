import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/** BONUS 2 (GUI): the window of the program. INHERITANCE: our window IS-A JFrame. */
public class RentalGUI extends JFrame implements ActionListener {

    private final RentalAgency agency;

    // The rows of the three tables
    private final DefaultTableModel vehicleRows = new DefaultTableModel(
            new String[]{"Type", "Model", "Price per day", "Status"}, 0);
    private final DefaultTableModel customerRows = new DefaultTableModel(
            new String[]{"Name", "Phone"}, 0);
    private final DefaultTableModel rentalRows = new DefaultTableModel(
            new String[]{"Customer", "Vehicle", "Days", "Total (EGP)", "Status"}, 0);

    private final JLabel incomeLabel = new JLabel();
    private final JButton addVehicleButton = new JButton("Add Vehicle");
    private final JButton addCustomerButton = new JButton("Add Customer");
    private final JButton rentButton = new JButton("Rent");
    private final JButton returnButton = new JButton("Return");

    // ---------- 1. Build the window ----------
    public RentalGUI(RentalAgency agency) {
        super("Vehicle Rental System");
        this.agency = agency;

        JPanel tables = new JPanel(new GridLayout(3, 1));       // 3 tables, one under the other
        tables.add(createTable("Vehicles", vehicleRows));
        tables.add(createTable("Customers", customerRows));
        tables.add(createTable("Rentals", rentalRows));

        JPanel buttons = new JPanel();
        JButton[] allButtons = {addVehicleButton, addCustomerButton, rentButton, returnButton};
        for (JButton button : allButtons) {
            button.addActionListener(this);                     // a click runs actionPerformed()
            buttons.add(button);
        }

        add(incomeLabel, BorderLayout.NORTH);
        add(tables, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
        setSize(850, 680);
        setLocationRelativeTo(null);                            // the middle of the screen
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);             // the X button calls dispose()
        refresh();
    }

    // ---------- 2. Every click comes here ----------
    @Override
    public void actionPerformed(ActionEvent event) {
        try {                                                   // BONUS 3: the program never crashes
            if (event.getSource() == addVehicleButton) addVehicle();
            else if (event.getSource() == addCustomerButton) addCustomer();
            else if (event.getSource() == rentButton) rentVehicle();
            else returnVehicle();
            refresh();
        } catch (NumberFormatException e) {                     // letters instead of a number
            showError("Please write a whole number.");
        } catch (RentalException e) {                           // our own rules
            showError(e.getMessage());
        }
    }

    // ---------- 3. What each button does ----------
    private void addVehicle() {
        JComboBox<String> type = new JComboBox<>(new String[]{"Car", "Bike", "Truck"});
        JTextField model = new JTextField();
        JTextField price = new JTextField();
        Object[] form = {"Type", type, "Model", model, "Price per day", price};
        if (!showForm("Add Vehicle", form)) return;             // the user pressed Cancel

        int pricePerDay = Integer.parseInt(price.getText());
        Vehicle vehicle;                                        // parent variable, child object
        if (type.getSelectedIndex() == 0) vehicle = new Car(model.getText(), pricePerDay);
        else if (type.getSelectedIndex() == 1) vehicle = new Bike(model.getText(), pricePerDay);
        else vehicle = new Truck(model.getText(), pricePerDay);
        agency.add(vehicle);
    }

    private void addCustomer() {
        JTextField name = new JTextField();
        JTextField phone = new JTextField();
        Object[] form = {"Name", name, "Phone (01...)", phone};
        if (!showForm("Add Customer", form)) return;

        agency.add(new Customer(name.getText(), phone.getText()));
    }

    private void rentVehicle() {
        JComboBox<Object> customers = new JComboBox<>(agency.getCustomers().toArray());
        JComboBox<Object> vehicles = new JComboBox<>(agency.getVehicles().toArray());
        JTextField days = new JTextField();
        Object[] form = {"Customer", customers, "Vehicle", vehicles, "Days", days};
        if (!showForm("Rent", form)) return;

        Customer customer = (Customer) customers.getSelectedItem();
        Vehicle vehicle = (Vehicle) vehicles.getSelectedItem();
        agency.rent(customer, vehicle, Integer.parseInt(days.getText()));
    }

    private void returnVehicle() {
        if (agency.getActiveRentals().isEmpty())
            throw new RentalException("No vehicle is rented now.");

        JComboBox<Object> rentals = new JComboBox<>(agency.getActiveRentals().toArray());
        Object[] form = {"Which vehicle came back?", rentals};
        if (!showForm("Return", form)) return;

        Rental rental = (Rental) rentals.getSelectedItem();
        rental.close();
    }

    // ---------- 4. Small helper methods ----------
    // Clears the tables and fills them again from the agency
    private void refresh() {
        vehicleRows.setRowCount(0);
        customerRows.setRowCount(0);
        rentalRows.setRowCount(0);
        for (Vehicle v : agency.getVehicles())
            vehicleRows.addRow(new Object[]{v.getType(), v.getModel(), v.getPricePerDay(), v.getStatus()});
        for (Customer c : agency.getCustomers())
            customerRows.addRow(new Object[]{c.getName(), c.getHiddenPhone()});
        for (Rental r : agency.getRentals())
            rentalRows.addRow(new Object[]{r.getCustomer().getName(), r.getVehicle().getModel(),
                    r.getInvoice().getDays(), r.getInvoice().getTotal(), r.getStatus()});
        incomeLabel.setText(String.format("  Total income: %.2f EGP", agency.getTotalIncome()));
    }

    private JScrollPane createTable(String title, DefaultTableModel rows) {
        JTable table = new JTable(rows);
        table.setRowHeight(26);
        table.setEnabled(false);                                // only for reading
        JScrollPane pane = new JScrollPane(table);
        pane.setBorder(BorderFactory.createTitledBorder(title));
        return pane;
    }

    // Shows a form. true = the user pressed OK
    private boolean showForm(String title, Object[] form) {
        int answer = JOptionPane.showConfirmDialog(this, form, title,
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        return answer == JOptionPane.OK_OPTION;
    }

    private void showError(String text) {
        JOptionPane.showMessageDialog(this, "Error: " + text);
    }

    // Runs when the window closes. BONUS 1: save automatically
    @Override
    public void dispose() {
        FileManager.save(agency);
        super.dispose();
    }

    // Only the colors and the font of the window
    public static void useDarkColors() throws Exception {
        UIManager.put("control", new Color(30, 33, 45));
        UIManager.put("nimbusLightBackground", new Color(20, 22, 31));
        UIManager.put("nimbusBlueGrey", new Color(62, 54, 110));
        UIManager.put("nimbusBase", new Color(20, 12, 60));
        UIManager.put("text", Color.WHITE);
        UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        UIManager.getLookAndFeelDefaults().put("defaultFont", new Font("SansSerif", Font.PLAIN, 15));
    }
}
