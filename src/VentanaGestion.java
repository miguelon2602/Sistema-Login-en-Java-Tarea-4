import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class VentanaGestion extends JFrame {
    private GestorUsuarios gestor;
    private Usuario usuarioActual;

    private DefaultTableModel modeloTabla;
    private JTable tablaUsuarios;

    private JTextField txtUsuario;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtTelefono;
    private JTextField txtCorreo;
    private JPasswordField txtContrasena;

    public VentanaGestion(GestorUsuarios gestor, Usuario usuarioActual) {
        this.gestor = gestor;
        this.usuarioActual = usuarioActual;

        setTitle("Gestión de Usuarios - Sesión: " + usuarioActual.getNombreUsuario());
        setSize(760, 460);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        String[] columnas = {"Usuario", "Nombre", "Apellido", "Teléfono", "Correo"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaUsuarios = new JTable(modeloTabla);
        tablaUsuarios.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarFilaSeleccionada();
            }
        });

        add(new JScrollPane(tablaUsuarios), BorderLayout.CENTER);

        JPanel panelFormulario = new JPanel(new GridLayout(6, 2, 8, 8));

        panelFormulario.add(new JLabel("Usuario:"));
        txtUsuario = new JTextField();
        txtUsuario.setEditable(false);
        panelFormulario.add(txtUsuario);

        panelFormulario.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Apellido:"));
        txtApellido = new JTextField();
        panelFormulario.add(txtApellido);

        panelFormulario.add(new JLabel("Teléfono:"));
        txtTelefono = new JTextField();
        panelFormulario.add(txtTelefono);

        panelFormulario.add(new JLabel("Correo:"));
        txtCorreo = new JTextField();
        panelFormulario.add(txtCorreo);

        panelFormulario.add(new JLabel("Nueva contraseña (opcional):"));
        txtContrasena = new JPasswordField();
        panelFormulario.add(txtContrasena);

        add(panelFormulario, BorderLayout.SOUTH);

        JPanel panelBotones = new JPanel(new GridLayout(5, 1, 8, 8));
        JButton btnNuevo = new JButton("Nuevo");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnCerrarSesion = new JButton("Cerrar sesión");

        btnNuevo.addActionListener(e -> abrirRegistroDesdeGestion());
        btnActualizar.addActionListener(e -> actualizarUsuario());
        btnEliminar.addActionListener(e -> eliminarUsuario());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnCerrarSesion.addActionListener(e -> cerrarSesion());

        panelBotones.add(btnNuevo);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCerrarSesion);

        add(panelBotones, BorderLayout.EAST);

        refrescarTabla();
    }

    private void refrescarTabla() {
        modeloTabla.setRowCount(0);
        for (Usuario u : gestor.obtenerTodos()) {
            Object[] fila = {
                u.getNombreUsuario(),
                u.getNombre(),
                u.getApellido(),
                u.getTelefono(),
                u.getCorreo()
            };
            modeloTabla.addRow(fila);
        }
    }

    private void cargarFilaSeleccionada() {
        int fila = tablaUsuarios.getSelectedRow();
        if (fila >= 0) {
            txtUsuario.setText(modeloTabla.getValueAt(fila, 0).toString());
            txtNombre.setText(modeloTabla.getValueAt(fila, 1).toString());
            txtApellido.setText(modeloTabla.getValueAt(fila, 2).toString());
            txtTelefono.setText(modeloTabla.getValueAt(fila, 3).toString());
            txtCorreo.setText(modeloTabla.getValueAt(fila, 4).toString());
            txtContrasena.setText("");
        }
    }

    private void actualizarUsuario() {
        String usuario = txtUsuario.getText().trim();
        if (usuario.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona un usuario de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String correo = txtCorreo.getText().trim();
        String nuevaContrasena = new String(txtContrasena.getPassword());

        if (nombre.isEmpty() || apellido.isEmpty() || telefono.isEmpty() || correo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nombre, apellido, teléfono y correo son obligatorios.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (gestor.actualizarUsuario(usuario, nombre, apellido, telefono, correo, nuevaContrasena)) {
            JOptionPane.showMessageDialog(this, "Usuario actualizado.");
            refrescarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo actualizar el usuario.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarUsuario() {
        String usuario = txtUsuario.getText().trim();
        if (usuario.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona un usuario de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (usuario.equalsIgnoreCase(usuarioActual.getNombreUsuario())) {
            JOptionPane.showMessageDialog(this, "No puedes eliminar el usuario con la sesión activa.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Eliminar al usuario '" + usuario + "'?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmacion == JOptionPane.YES_OPTION) {
            if (gestor.eliminarUsuario(usuario)) {
                JOptionPane.showMessageDialog(this, "Usuario eliminado.");
                limpiarCampos();
                refrescarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo eliminar el usuario.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void abrirRegistroDesdeGestion() {
        VentanaLogin loginTemp = new VentanaLogin(gestor);
        VentanaRegistro registro = new VentanaRegistro(gestor, loginTemp);
        registro.setVisible(true);
        dispose();
    }

    private void limpiarCampos() {
        tablaUsuarios.clearSelection();
        txtUsuario.setText("");
        txtNombre.setText("");
        txtApellido.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtContrasena.setText("");
    }

    private void cerrarSesion() {
        VentanaLogin login = new VentanaLogin(gestor);
        login.setVisible(true);
        dispose();
    }
}