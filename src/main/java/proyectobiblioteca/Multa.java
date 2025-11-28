
package proyectobiblioteca;

import java.io.Serializable;
import java.util.Date;

public class Multa implements Serializable {
    private static final long serialVersionUID = 6L;
    
    private int idMulta;
    private double monto;
    private String motivo;
    private String estado;
    private Date fechaGeneracion;
    private Date fechaPago;
    private int idUsuario;
    private String idPrestamo;

    public Multa(int idMulta, double monto, String motivo, String estado, Date fechaGeneracion, int idUsuario, String idPrestamo) {
        this.idMulta = idMulta;
        this.monto = monto;
        this.motivo = motivo;
        this.estado = estado;
        this.fechaGeneracion = fechaGeneracion;
        this.idUsuario = idUsuario;
        this.idPrestamo = idPrestamo;
    }

    public int getIdMulta() { return idMulta; }
    public void setIdMulta(int idMulta) { this.idMulta = idMulta; }
    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }
    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public Date getFechaGeneracion() { return fechaGeneracion; }
    public void setFechaGeneracion(Date fechaGeneracion) { this.fechaGeneracion = fechaGeneracion; }
    public Date getFechaPago() { return fechaPago; }
    public void setFechaPago(Date fechaPago) { this.fechaPago = fechaPago; }
    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }
    public String getIdPrestamo() { return idPrestamo; }
    public void setIdPrestamo(String idPrestamo) { this.idPrestamo = idPrestamo; }

    public void registrarPago() {
        this.estado = "Pagada";
        this.fechaPago = new Date();
    }

    @Override
    public String toString() {
        return "Multa #" + idMulta + " - $" + monto + " - " + estado + " - " + motivo;
    }
}