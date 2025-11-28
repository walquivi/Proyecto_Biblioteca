
package proyectobiblioteca;

import java.io.Serializable;

public class Libro implements Serializable {
    private static final long serialVersionUID = 4L;
    
    private String isbn;
    private String titulo;
    private String autor;
    private String editorial;
    private int anioRepublicacion;
    private String categoria;
    private String estado;

    public Libro(String isbn, String titulo, String autor, String editorial, 
                 int anioRepublicacion, String categoria, String estado) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.editorial = editorial;
        this.anioRepublicacion = anioRepublicacion;
        this.categoria = categoria;
        this.estado = estado;
    }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    public String getEditorial() { return editorial; }
    public void setEditorial(String editorial) { this.editorial = editorial; }
    public int getAnioRepublicacion() { return anioRepublicacion; }
    public void setAnioRepublicacion(int anioRepublicacion) { this.anioRepublicacion = anioRepublicacion; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return titulo + " - " + autor + " [" + estado + "]";
    }
}