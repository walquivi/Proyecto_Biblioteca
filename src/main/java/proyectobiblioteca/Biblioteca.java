
package proyectobiblioteca;

import java.io.Serializable;

public class Biblioteca implements Serializable {
    private static final long serialVersionUID = 1L;
    private String nombre;
    private String horario;
    private String telefono;

    public Biblioteca(String nombre, String horario, String telefono) {
        this.nombre = nombre;
        this.horario = horario;
        this.telefono = telefono;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getHorario() { return horario; }
    public void setHorario(String horario) { this.horario = horario; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
}
