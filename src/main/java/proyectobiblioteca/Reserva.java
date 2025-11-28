
package proyectobiblioteca;

import java.util.Date;

public class Reserva {
    private String idReserva;
    private Date fechaReserva;
    private String estado;
    private int idUsuario;
    private String idLibro;

    public Reserva(String idReserva, Date fechaReserva, String estado, int idUsuario, String idLibro) {
        this.idReserva = idReserva;
        this.fechaReserva = fechaReserva;
        this.estado = estado;
        this.idUsuario = idUsuario;
        this.idLibro = idLibro;
    }

    public void registrar(int yoid) {
        System.out.println("Reserva registrada con ID: " + yoid);
    }

    public void actualizarDatos(int yoid) {
        System.out.println("Datos de reserva actualizados con ID: " + yoid);
    }

    public void consultaFEstado(String estado) {
        System.out.println("Consultando estado de reserva: " + estado);
    }

    public boolean realizarPrestamo() {
        System.out.println("Préstamo realizado desde reserva");
        return true;
    }

    public String getIdReserva() { return idReserva; }
    public void setIdReserva(String idReserva) { this.idReserva = idReserva; }
    public Date getFechaReserva() { return fechaReserva; }
    public void setFechaReserva(Date fechaReserva) { this.fechaReserva = fechaReserva; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }
    public String getIdLibro() { return idLibro; }
    public void setIdLibro(String idLibro) { this.idLibro = idLibro; }
}