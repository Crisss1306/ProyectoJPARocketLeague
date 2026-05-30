package daw;

import views.MainFrame;
import javax.swing.SwingUtilities;

public class TareaFinalCristian {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
