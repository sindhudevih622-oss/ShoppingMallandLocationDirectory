package mallscape;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MallGUI app = new MallGUI();
            app.setVisible(true);
        });
    }
}