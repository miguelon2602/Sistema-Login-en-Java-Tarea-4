import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class VentanaLogin extends JFrame {
    private GestorUsuarios gestor;
    private JTextField txtUsuario;
    private JPasswordField txtContrasena;

    public VentanaLogin(GestorUsuarios gestor) {
        this.gestor = gestor;

        setTitle("Inicio de Sesión");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));

        panel.add(new JLabel("Usuario:"));
        txtUsuario = new JTextField();
        panel.add(txtUsuario);

        panel.add(new JLabel("Contraseña:"));
        txtContrasena = new JPasswordField();
        panel.add(txtContrasena);

        JButton btnEntrar = new JButton("Iniciar sesión");
        JButton btnRegistrar = new JButton("Registrarse");

        btnEntrar.addActionListener(e -> validarLogin());
        btnRegistrar.addActionListener(e -> abrirRegistro());

        panel.add(btnEntrar);
        panel.add(btnRegistrar);

        add(panel);
    }

    private void validarLogin() {
        String usuario = txtUsuario.getText().trim();
        String contrasena = new String(txtContrasena.getPassword());

        Usuario encontrado = gestor.iniciarSesion(usuario, contrasena);
        if (encontrado != null) {
            JOptionPane.showMessageDialog(this, "Bienvenido, " + encontrado.obtenerResumen());
            VentanaGestion ventanaGestion = new VentanaGestion(gestor, encontrado);
            ventanaGestion.setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void abrirRegistro() {
        VentanaRegistro ventanaRegistro = new VentanaRegistro(gestor, this);
        ventanaRegistro.setVisible(true);
        setVisible(false);
    }
}