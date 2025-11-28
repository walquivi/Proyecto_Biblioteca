
package proyectobiblioteca;

import java.io.Serializable;

public class Estudiante extends Usuario implements Serializable {
    private static final long serialVersionUID = 2L;

    public Estudiante(int idUsuario, String nombre, String email, int telefono) {
        super(idUsuario, nombre, email, telefono, "Estudiante");
    }
}