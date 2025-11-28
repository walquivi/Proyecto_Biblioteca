
package proyectobiblioteca;

import java.io.Serializable;

public class Profesor extends Usuario implements Serializable {
    private static final long serialVersionUID = 3L;

    public Profesor(int idUsuario, String nombre, String email, int telefono) {
        super(idUsuario, nombre, email, telefono, "Profesor");
    }
}