package recursivelister;

import javax.swing.SwingUtilities;

public class RecursiveListerApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RecursiveListerFrame());
    }
}
