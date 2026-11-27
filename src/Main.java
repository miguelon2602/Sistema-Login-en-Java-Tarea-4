import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GestorUsuarios gestor = new GestorUsuarios();
            VentanaLogin ventanaLogin = new VentanaLogin(gestor);
            ventanaLogin.setVisible(true);
        });
    }
}