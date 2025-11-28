package proyectobiblioteca;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {

    public static boolean insertarUsuario(Usuario usuario) {
        String sql = "INSERT INTO Usuario (nombre, email, telefono, tipo_usuario) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, usuario.getNombre());
            pstmt.setString(2, usuario.getEmail());
            pstmt.setString(3, String.valueOf(usuario.getTelefono()));
            pstmt.setString(4, usuario.getTipoUsuario());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al insertar usuario: " + e.getMessage());
            return false;
        }
    }
    
    public static List<Usuario> obtenerUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT id_usuario, nombre, email, telefono, tipo_usuario FROM Usuario WHERE activo = 1";
        
        try (Connection conn = Conexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                int id = rs.getInt("id_usuario");
                String nombre = rs.getString("nombre");
                String email = rs.getString("email");
                int telefono = Integer.parseInt(rs.getString("telefono"));
                String tipo = rs.getString("tipo_usuario");
                
                Usuario usuario;
                if ("Estudiante".equals(tipo)) {
                    usuario = new Estudiante(id, nombre, email, telefono);
                } else {
                    usuario = new Profesor(id, nombre, email, telefono);
                }
                usuarios.add(usuario);
            }
            
        } catch (SQLException e) {
            System.err.println("Error al obtener usuarios: " + e.getMessage());
        }
        
        return usuarios;
    }
    
    public static boolean actualizarUsuario(Usuario usuario) {
        String sql = "UPDATE Usuario SET nombre = ?, email = ?, telefono = ?, tipo_usuario = ? WHERE id_usuario = ?";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, usuario.getNombre());
            pstmt.setString(2, usuario.getEmail());
            pstmt.setString(3, String.valueOf(usuario.getTelefono()));
            pstmt.setString(4, usuario.getTipoUsuario());
            pstmt.setInt(5, usuario.getIdUsuario());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al actualizar usuario: " + e.getMessage());
            return false;
        }
    }
    
    public static boolean eliminarUsuario(int idUsuario) {
        String sql = "UPDATE Usuario SET activo = 0 WHERE id_usuario = ?";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idUsuario);
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al eliminar usuario: " + e.getMessage());
            return false;
        }
    }
    
    // Operaciones para Libro
    public static boolean insertarLibro(Libro libro) {
        String sql = "INSERT INTO Libro (isbn, titulo, autor, editorial, anio_republicacion, categoria, estado) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, libro.getIsbn());
            pstmt.setString(2, libro.getTitulo());
            pstmt.setString(3, libro.getAutor());
            pstmt.setString(4, libro.getEditorial());
            pstmt.setInt(5, libro.getAnioRepublicacion());
            pstmt.setString(6, libro.getCategoria());
            pstmt.setString(7, libro.getEstado());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al insertar libro: " + e.getMessage());
            return false;
        }
    }
    
    public static List<Libro> obtenerLibros() {
        List<Libro> libros = new ArrayList<>();
        String sql = "SELECT isbn, titulo, autor, editorial, anio_republicacion, categoria, estado FROM Libro";
        
        try (Connection conn = Conexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Libro libro = new Libro(
                    rs.getString("isbn"),
                    rs.getString("titulo"),
                    rs.getString("autor"),
                    rs.getString("editorial"),
                    rs.getInt("anio_republicacion"),
                    rs.getString("categoria"),
                    rs.getString("estado")
                );
                libros.add(libro);
            }
            
        } catch (SQLException e) {
            System.err.println("Error al obtener libros: " + e.getMessage());
        }
        
        return libros;
    }
    
    public static boolean actualizarLibro(Libro libro) {
        String sql = "UPDATE Libro SET titulo = ?, autor = ?, editorial = ?, anio_republicacion = ?, categoria = ?, estado = ? WHERE isbn = ?";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, libro.getTitulo());
            pstmt.setString(2, libro.getAutor());
            pstmt.setString(3, libro.getEditorial());
            pstmt.setInt(4, libro.getAnioRepublicacion());
            pstmt.setString(5, libro.getCategoria());
            pstmt.setString(6, libro.getEstado());
            pstmt.setString(7, libro.getIsbn());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al actualizar libro: " + e.getMessage());
            return false;
        }
    }
    
    public static boolean eliminarLibro(String isbn) {
        String sql = "DELETE FROM Libro WHERE isbn = ?";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, isbn);
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al eliminar libro: " + e.getMessage());
            return false;
        }
    }
    
    public static List<Libro> buscarLibros(String criterio, String valor) {
        List<Libro> libros = new ArrayList<>();
        String sql = "";
        
        switch (criterio) {
            case "Título":
                sql = "SELECT * FROM Libro WHERE titulo LIKE ?";
                break;
            case "Autor":
                sql = "SELECT * FROM Libro WHERE autor LIKE ?";
                break;
            case "Categoría":
                sql = "SELECT * FROM Libro WHERE categoria LIKE ?";
                break;
            case "ISBN":
                sql = "SELECT * FROM Libro WHERE isbn LIKE ?";
                break;
        }
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, "%" + valor + "%");
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Libro libro = new Libro(
                    rs.getString("isbn"),
                    rs.getString("titulo"),
                    rs.getString("autor"),
                    rs.getString("editorial"),
                    rs.getInt("anio_republicacion"),
                    rs.getString("categoria"),
                    rs.getString("estado")
                );
                libros.add(libro);
            }
            
        } catch (SQLException e) {
            System.err.println("Error al buscar libros: " + e.getMessage());
        }
        
        return libros;
    }
    
    // Operaciones para Biblioteca
    public static boolean actualizarBiblioteca(Biblioteca biblioteca) {
        String sql = "UPDATE Biblioteca SET nombre = ?, horario = ?, telefono = ?, fecha_actualizacion = GETDATE()";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, biblioteca.getNombre());
            pstmt.setString(2, biblioteca.getHorario());
            pstmt.setString(3, biblioteca.getTelefono());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al actualizar biblioteca: " + e.getMessage());
            return false;
        }
    }
    
    public static Biblioteca obtenerBiblioteca() {
        String sql = "SELECT TOP 1 nombre, horario, telefono FROM Biblioteca ORDER BY id DESC";
        
        try (Connection conn = Conexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return new Biblioteca(
                    rs.getString("nombre"),
                    rs.getString("horario"),
                    rs.getString("telefono")
                );
            }
            
        } catch (SQLException e) {
            System.err.println("Error al obtener biblioteca: " + e.getMessage());
        }
        
        return new Biblioteca("Biblioteca Central UTP", "Lunes a Viernes: 8:00 AM - 8:00 PM", "987-654-321");
    }
    
    // Operaciones para Préstamo
    public static boolean insertarPrestamo(Prestamo prestamo) {
        String sql = "INSERT INTO Prestamo (id_prestamo, fecha_prestamo, fecha_devolucion_esperada, estado, id_usuario, id_libro) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, prestamo.getIdPrestamo());
            pstmt.setTimestamp(2, new Timestamp(prestamo.getFechaPrestamo().getTime()));
            pstmt.setTimestamp(3, new Timestamp(prestamo.getFechaDevolucionEsperada().getTime()));
            pstmt.setString(4, prestamo.getEstado());
            pstmt.setInt(5, prestamo.getIdUsuario());
            pstmt.setString(6, prestamo.getIdLibro());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al insertar préstamo: " + e.getMessage());
            return false;
        }
    }
    
    public static List<Prestamo> obtenerPrestamos() {
        List<Prestamo> prestamos = new ArrayList<>();
        String sql = "SELECT id_prestamo, fecha_prestamo, fecha_devolucion, fecha_devolucion_esperada, estado, id_usuario, id_libro FROM Prestamo";
        
        try (Connection conn = Conexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Prestamo prestamo = new Prestamo(
                    rs.getString("id_prestamo"),
                    new Date(rs.getTimestamp("fecha_prestamo").getTime()),
                    new Date(rs.getTimestamp("fecha_devolucion_esperada").getTime()),
                    rs.getString("estado")
                );
                
                if (rs.getTimestamp("fecha_devolucion") != null) {
                    prestamo.setFechaDevolucion(new Date(rs.getTimestamp("fecha_devolucion").getTime()));
                }
                
                prestamo.setIdUsuario(rs.getInt("id_usuario"));
                prestamo.setIdLibro(rs.getString("id_libro"));
                prestamos.add(prestamo);
            }
            
        } catch (SQLException e) {
            System.err.println("Error al obtener préstamos: " + e.getMessage());
        }
        
        return prestamos;
    }
    
    public static boolean actualizarPrestamo(Prestamo prestamo) {
        String sql = "UPDATE Prestamo SET estado = ?, fecha_devolucion = ? WHERE id_prestamo = ?";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, prestamo.getEstado());
            if (prestamo.getFechaDevolucion() != null) {
                pstmt.setTimestamp(2, new Timestamp(prestamo.getFechaDevolucion().getTime()));
            } else {
                pstmt.setNull(2, Types.TIMESTAMP);
            }
            pstmt.setString(3, prestamo.getIdPrestamo());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al actualizar préstamo: " + e.getMessage());
            return false;
        }
    }
    
    // Operaciones para Reserva
    public static boolean insertarReserva(Reserva reserva) {
        String sql = "INSERT INTO Reserva (id_reserva, fecha_reserva, estado, id_usuario, id_libro) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, reserva.getIdReserva());
            pstmt.setTimestamp(2, new Timestamp(reserva.getFechaReserva().getTime()));
            pstmt.setString(3, reserva.getEstado());
            pstmt.setInt(4, reserva.getIdUsuario());
            pstmt.setString(5, reserva.getIdLibro());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al insertar reserva: " + e.getMessage());
            return false;
        }
    }
    
    public static List<Reserva> obtenerReservas() {
        List<Reserva> reservas = new ArrayList<>();
        String sql = "SELECT id_reserva, fecha_reserva, estado, id_usuario, id_libro FROM Reserva";
        
        try (Connection conn = Conexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Reserva reserva = new Reserva(
                    rs.getString("id_reserva"),
                    new Date(rs.getTimestamp("fecha_reserva").getTime()),
                    rs.getString("estado"),
                    rs.getInt("id_usuario"),
                    rs.getString("id_libro")
                );
                reservas.add(reserva);
            }
            
        } catch (SQLException e) {
            System.err.println("Error al obtener reservas: " + e.getMessage());
        }
        
        return reservas;
    }
    
    public static boolean actualizarReserva(Reserva reserva) {
        String sql = "UPDATE Reserva SET estado = ? WHERE id_reserva = ?";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, reserva.getEstado());
            pstmt.setString(2, reserva.getIdReserva());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al actualizar reserva: " + e.getMessage());
            return false;
        }
    }
    
    // Operaciones para Multa
    public static boolean insertarMulta(Multa multa) {
        String sql = "INSERT INTO Multa (monto, motivo, estado, fecha_generacion, id_usuario, id_prestamo, dias_retraso) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDouble(1, multa.getMonto());
            pstmt.setString(2, multa.getMotivo());
            pstmt.setString(3, multa.getEstado());
            pstmt.setTimestamp(4, new Timestamp(multa.getFechaGeneracion().getTime()));
            pstmt.setInt(5, multa.getIdUsuario());
            pstmt.setString(6, multa.getIdPrestamo());
            pstmt.setInt(7, (int) (multa.getMonto() / 5.0)); // Calcular días de retraso
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al insertar multa: " + e.getMessage());
            return false;
        }
    }
    
    public static List<Multa> obtenerMultas() {
        List<Multa> multas = new ArrayList<>();
        String sql = "SELECT id_multa, monto, motivo, estado, fecha_generacion, fecha_pago, id_usuario, id_prestamo FROM Multa";
        
        try (Connection conn = Conexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Multa multa = new Multa(
                    rs.getInt("id_multa"),
                    rs.getDouble("monto"),
                    rs.getString("motivo"),
                    rs.getString("estado"),
                    new Date(rs.getTimestamp("fecha_generacion").getTime()),
                    rs.getInt("id_usuario"),
                    rs.getString("id_prestamo")
                );
                
                if (rs.getTimestamp("fecha_pago") != null) {
                    multa.setFechaPago(new Date(rs.getTimestamp("fecha_pago").getTime()));
                }
                
                multas.add(multa);
            }
            
        } catch (SQLException e) {
            System.err.println("Error al obtener multas: " + e.getMessage());
        }
        
        return multas;
    }
    
    public static boolean actualizarMulta(Multa multa) {
        String sql = "UPDATE Multa SET estado = ?, fecha_pago = ? WHERE id_multa = ?";
        
        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, multa.getEstado());
            if (multa.getFechaPago() != null) {
                pstmt.setTimestamp(2, new Timestamp(multa.getFechaPago().getTime()));
            } else {
                pstmt.setNull(2, Types.TIMESTAMP);
            }
            pstmt.setInt(3, multa.getIdMulta());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al actualizar multa: " + e.getMessage());
            return false;
        }
    }

    public static void inicializarBaseDatos() {
        // Verifica si la tabla Biblioteca tiene datos
        String sql = "SELECT COUNT(*) as count FROM Biblioteca";
        
        try (Connection conn = Conexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next() && rs.getInt("count") == 0) {
                String insertSql = "INSERT INTO Biblioteca (nombre, horario, telefono) VALUES (?, ?, ?)";
                try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
                    pstmt.setString(1, "Biblioteca Central UTP");
                    pstmt.setString(2, "Lunes a Viernes: 8:00 AM - 8:00 PM");
                    pstmt.setString(3, "987-654-321");
                    pstmt.executeUpdate();
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error al inicializar base de datos: " + e.getMessage());
        }
    }

    public static int contarPrestamosActivos() {
        String sql = "SELECT COUNT(*) as count FROM Prestamo WHERE estado = 'Activo'";
        
        try (Connection conn = Conexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt("count");
            }
            
        } catch (SQLException e) {
            System.err.println("Error al contar préstamos activos: " + e.getMessage());
        }
        
        return 0;
    }
    
    public static int contarReservasActivas() {
        String sql = "SELECT COUNT(*) as count FROM Reserva WHERE estado = 'Activa'";
        
        try (Connection conn = Conexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt("count");
            }
            
        } catch (SQLException e) {
            System.err.println("Error al contar reservas activas: " + e.getMessage());
        }
        
        return 0;
    }
    
    public static int contarMultasPendientes() {
        String sql = "SELECT COUNT(*) as count FROM Multa WHERE estado = 'Pendiente'";
        
        try (Connection conn = Conexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt("count");
            }
            
        } catch (SQLException e) {
            System.err.println("Error al contar multas pendientes: " + e.getMessage());
        }
        
        return 0;
    }
    
    public static int contarLibrosDisponibles() {
        String sql = "SELECT COUNT(*) as count FROM Libro WHERE estado = 'Disponible'";
        
        try (Connection conn = Conexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt("count");
            }
            
        } catch (SQLException e) {
            System.err.println("Error al contar libros disponibles: " + e.getMessage());
        }
        
        return 0;
    }
}