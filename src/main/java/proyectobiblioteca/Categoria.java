
package proyectobiblioteca;

import java.util.List;

public class Categoria {
    private String idCategoria;
    private String nombre;
    private String descripcion;

    public Categoria(String idCategoria, String nombre, String descripcion) {
        this.idCategoria = idCategoria;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public void agregarCategoria(int yoid) {
        System.out.println("Categoría agregada con ID: " + yoid);
    }

    public void modificarCategoria(int yoid) {
        System.out.println("Categoría modificada con ID: " + yoid);
    }

    public List<Libro> obtenerLibros(List<Libro> libros) {
        System.out.println("Obteniendo libros de la categoría: " + nombre);
        return libros;
    }

    public String getIdCategoria() { return idCategoria; }
    public void setIdCategoria(String idCategoria) { this.idCategoria = idCategoria; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}