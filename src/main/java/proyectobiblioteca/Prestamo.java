
package proyectobiblioteca;

import java.io.Serializable;
import java.util.Date;

public class Prestamo implements Serializable {
    private static final long serialVersionUID = 5L;
    
    private String idPrestamo;
    private Date fechaPrestamo;
    private Date fechaDevolucion;
    private Date fechaDevolucionEsperada;
    private String estado;
    private int idUsuario;
    private String idLibro;

    public Prestamo(String idPrestamo, Date fechaPrestamo, Date fechaDevolucionEsperada, String estado) {
        this.idPrestamo = idPrestamo;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucionEsperada = fechaDevolucionEsperada;
        this.estado = estado;
    }

    public String getIdPrestamo() { return idPrestamo; }
    public void setIdPrestamo(String idPrestamo) { this.idPrestamo = idPrestamo; }
    public Date getFechaPrestamo() { return fechaPrestamo; }
    public void setFechaPrestamo(Date fechaPrestamo) { this.fechaPrestamo = fechaPrestamo; }
    public Date getFechaDevolucion() { return fechaDevolucion; }
    public void setFechaDevolucion(Date fechaDevolucion) { this.fechaDevolucion = fechaDevolucion; }
    public Date getFechaDevolucionEsperada() { return fechaDevolucionEsperada; }
    public void setFechaDevolucionEsperada(Date fechaDevolucionEsperada) { this.fechaDevolucionEsperada = fechaDevolucionEsperada; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }
    public String getIdLibro() { return idLibro; }
    public void setIdLibro(String idLibro) { this.idLibro = idLibro; }
    @Override
public String toString() {
    return "Préstamo ID: " + idPrestamo + " - Libro ID: " + idLibro;
}
}