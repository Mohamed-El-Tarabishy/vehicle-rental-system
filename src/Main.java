/** The program starts here. This is the only file we run. */
public class Main {

    public static void main(String[] args) throws Exception {
        RentalGUI.useDarkColors();
        RentalAgency agency = FileManager.load();       // BONUS 1: load automatically
        RentalGUI window = new RentalGUI(agency);       // BONUS 2: the window
        window.setVisible(true);
    }
}
