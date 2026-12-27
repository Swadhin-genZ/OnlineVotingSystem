import classes.FrontPage;
import javax.swing.SwingUtilities;

public class Start {
    public static void main(String[] args) {
        // Build the window on Swing's own thread, then show it
        SwingUtilities.invokeLater(() -> new FrontPage().setVisible(true));
    }
}
