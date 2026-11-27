import java.util.ArrayList;

public class GestorUsuarios {
    private ArrayList<Usuario> usuarios;

    public GestorUsuarios() {
        this.usuarios = new ArrayList<>();
        // Usuario inicial de prueba
        usuarios.add(new Usuario("admin", "Ana", "Abreu", "809-561-3610", "ana@correo.com", "1234"));
    }

    public boolean registrarUsuario(Usuario nuevo) {
        if (buscarPorNombreUsuario(nuevo.getNombreUsuario()) != null) {
            return false;
        }
        usuarios.add(nuevo);
        return true;
    }

    public Usuario iniciarSesion(String nombreUsuario, String contrasena) {
        Usuario encontrado = buscarPorNombreUsuario(nombreUsuario);
        if (encontrado != null && encontrado.getContrasena().equals(contrasena)) {
            return encontrado;
        }
        return null;
    }

    public Usuario buscarPorNombreUsuario(String nombreUsuario) {
        for (Usuario u : usuarios) {
            if (u.getNombreUsuario().equalsIgnoreCase(nombreUsuario)) {
                return u;
            }
        }
        return null;
    }

    public boolean actualizarUsuario(String nombreUsuarioActual, String nuevoNombre,
                                    String nuevoApellido, String nuevoTelefono,
                                    String nuevoCorreo, String nuevaContrasena) {
        Usuario u = buscarPorNombreUsuario(nombreUsuarioActual);
        if (u == null) {
            return false;
        }
        u.setNombre(nuevoNombre);
        u.setApellido(nuevoApellido);
        u.setTelefono(nuevoTelefono);
        u.setCorreo(nuevoCorreo);
        if (nuevaContrasena != null && !nuevaContrasena.isEmpty()) {
            u.setContrasena(nuevaContrasena);
        }
        return true;
    }

    public boolean eliminarUsuario(String nombreUsuario) {
        Usuario u = buscarPorNombreUsuario(nombreUsuario);
        if (u == null) {
            return false;
        }
        return usuarios.remove(u);
    }

    public ArrayList<Usuario> obtenerTodos() {
        return usuarios;
    }
}