package principal;
import gui.VentanaMenu;

public class Principal {
    public static void main(String[] args) {
        try {
            VentanaMenu app = new VentanaMenu();
            app.setVisible(true);
        } catch (Exception e) {
            System.err.println("Error crítico: " + e.getMessage());
        }
    }
}