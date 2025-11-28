package proyectobiblioteca;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.table.DefaultTableModel;
import java.awt.image.BufferedImage;

public class SistemaBiblioteca {
    private JFrame frame;
    private JTabbedPane tabbedPane;
    private List<Usuario> usuarios;
    private List<Libro> libros;
    private List<Prestamo> prestamos;
    private List<Reserva> reservas;
    private List<Multa> multas;
    private Biblioteca biblioteca;
    
    private static final double TARIFA_MULTA_POR_DIA = 5.0;

    private Map<String, ImageIcon> iconos;
    private static final int ICON_SIZE = 20;
    
    private static final String ICONO_INICIO = "inicio";
    private static final String ICONO_USUARIOS = "usuarios";
    private static final String ICONO_LIBROS = "libros";
    private static final String ICONO_PRESTAMOS = "prestamos";
    private static final String ICONO_RESERVAS = "reservas";
    private static final String ICONO_MULTAS = "multas";
    private static final String ICONO_REPORTES = "reportes";
    private static final String ICONO_REGISTRAR = "registrar";
    private static final String ICONO_GESTIONAR = "gestionar";
    private static final String ICONO_BUSCAR = "buscar";

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new SistemaBiblioteca();
            }
        });
    }

    public SistemaBiblioteca() {
        cargarIconos();
        inicializarDatos();
        crearInterfaz();
        
        // WindowListener sirve para guardar datos al cerrar
        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                guardarDatos();
            }
        });
    }
    

    private void cargarIconos() {
        iconos = new HashMap<>();
        
        // Cargar todos los iconos necesarios
        cargarIcono(ICONO_INICIO, "inicio.png");
        cargarIcono(ICONO_USUARIOS, "usuarios.png");
        cargarIcono(ICONO_LIBROS, "libros.png");
        cargarIcono(ICONO_PRESTAMOS, "prestamos.png");
        cargarIcono(ICONO_RESERVAS, "reservas.png");
        cargarIcono(ICONO_MULTAS, "multas.png");
        cargarIcono(ICONO_REPORTES, "reportes.png");
        cargarIcono(ICONO_REGISTRAR, "registrar.png");
        cargarIcono(ICONO_GESTIONAR, "gestionar.png");
        cargarIcono(ICONO_BUSCAR, "buscar.png");
    }

    private void cargarIcono(String nombreIcono, String nombreArchivo) {
        try {
            java.net.URL imageURL = getClass().getResource("/images/" + nombreArchivo);
            if (imageURL != null) {
                ImageIcon originalIcon = new ImageIcon(imageURL);
                Image scaledImage = originalIcon.getImage().getScaledInstance(ICON_SIZE, ICON_SIZE, Image.SCALE_SMOOTH);
                iconos.put(nombreIcono, new ImageIcon(scaledImage));
            } else {
                System.out.println("Icono no encontrado: " + nombreArchivo);
                
            }
        } catch (Exception e) {
            System.out.println("Error al cargar icono " + nombreArchivo + ": " + e.getMessage());
        }
    }

    private ImageIcon obtenerIcono(String nombreIcono) {
        return iconos.get(nombreIcono);
    }

    

    private void inicializarDatos() {
        // Inicializar base de datos
        DatabaseManager.inicializarBaseDatos();
        
        // Cargar datos desde SQL Server
        usuarios = DatabaseManager.obtenerUsuarios();
        libros = DatabaseManager.obtenerLibros();
        prestamos = DatabaseManager.obtenerPrestamos();
        multas = DatabaseManager.obtenerMultas();
        reservas = DatabaseManager.obtenerReservas();
        biblioteca = DatabaseManager.obtenerBiblioteca();
        
        System.out.println("Datos cargados desde SQL Server:");
        System.out.println("- Usuarios: " + usuarios.size());
        System.out.println("- Libros: " + libros.size());
        System.out.println("- Préstamos: " + prestamos.size());
        System.out.println("- Reservas: " + reservas.size());
        System.out.println("- Multas: " + multas.size());
    }

    private void crearInterfaz() {
        frame = new JFrame("Sistema de Biblioteca - Universidad UTP");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1200, 800);
        frame.setLocationRelativeTo(null);

        crearMenu();

        tabbedPane = new JTabbedPane();

        tabbedPane.addTab("Inicio", obtenerIcono(ICONO_INICIO), crearPanelInicio());
        tabbedPane.addTab("Usuarios", obtenerIcono(ICONO_USUARIOS), crearPanelUsuarios());
        tabbedPane.addTab("Libros", obtenerIcono(ICONO_LIBROS), crearPanelLibros());
        tabbedPane.addTab("Préstamos", obtenerIcono(ICONO_PRESTAMOS), crearPanelPrestamos());
        tabbedPane.addTab("Reservas", obtenerIcono(ICONO_RESERVAS), crearPanelReservas());
        tabbedPane.addTab("Multas", obtenerIcono(ICONO_MULTAS), crearPanelMultas());
        tabbedPane.addTab("Reportes", obtenerIcono(ICONO_REPORTES), crearPanelReportes());

        frame.add(tabbedPane);
        frame.setVisible(true);
    }

    private void crearMenu() {
        JMenuBar menuBar = new JMenuBar();

        JMenu menuArchivo = new JMenu("Archivo");
        JMenuItem itemGuardar = new JMenuItem("Guardar");
        JMenuItem itemSalir = new JMenuItem("Salir");
        
        itemGuardar.addActionListener(e -> {
            guardarDatos();
            JOptionPane.showMessageDialog(frame, 
                "Todos los datos han sido guardados exitosamente",
                "Guardado Completado", JOptionPane.INFORMATION_MESSAGE);
        });
        
        itemSalir.addActionListener(e -> {
            guardarDatos();
            System.exit(0);
        });
        
        menuArchivo.add(itemGuardar);
        menuArchivo.addSeparator();
        menuArchivo.add(itemSalir);

        JMenu menuBiblioteca = new JMenu("Biblioteca");
        JMenuItem itemInfoBiblioteca = new JMenuItem("Información de la Biblioteca");
        
        itemInfoBiblioteca.addActionListener(e -> gestionarInformacionBiblioteca());
        
        menuBiblioteca.add(itemInfoBiblioteca);

        menuBar.add(menuArchivo);
        menuBar.add(menuBiblioteca);
        frame.setJMenuBar(menuBar);
    }

    private void gestionarInformacionBiblioteca() {
        JDialog dialog = new JDialog(frame, "Información de la Biblioteca", true);
        dialog.setLayout(new BorderLayout(10, 10));
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(frame);

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Datos de la Biblioteca"));

        JTextField txtNombre = new JTextField(biblioteca.getNombre());
        JTextField txtHorario = new JTextField(biblioteca.getHorario());
        JTextField txtTelefono = new JTextField(biblioteca.getTelefono());

        formPanel.add(new JLabel("Nombre:"));
        formPanel.add(txtNombre);
        formPanel.add(new JLabel("Horario:"));
        formPanel.add(txtHorario);
        formPanel.add(new JLabel("Teléfono:"));
        formPanel.add(txtTelefono);

        JButton btnGuardar = new JButton("Guardar Cambios");
        btnGuardar.addActionListener(e -> {
            biblioteca.setNombre(txtNombre.getText());
            biblioteca.setHorario(txtHorario.getText());
            biblioteca.setTelefono(txtTelefono.getText());

            DatabaseManager.actualizarBiblioteca(biblioteca);
            
            JOptionPane.showMessageDialog(dialog, 
                "Información de la biblioteca actualizada y guardada exitosamente");
            dialog.dispose();

            actualizarInterfazConNuevaInformacion();
        });

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> dialog.dispose());

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(btnGuardar);
        buttonPanel.add(btnCancelar);

        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    private void actualizarInterfazConNuevaInformacion() {
        int inicioIndex = 0;
        tabbedPane.setComponentAt(inicioIndex, crearPanelInicio());
        tabbedPane.setSelectedIndex(inicioIndex);

        System.out.println("Interfaz actualizada con la nueva información de la biblioteca");
    }

    private JPanel crearPanelInicio() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        JPanel infoPanel = new JPanel(new GridLayout(3, 1));
        infoPanel.setBorder(BorderFactory.createTitledBorder("Información de la Biblioteca"));

        JLabel lblNombre = new JLabel("Nombre: " + biblioteca.getNombre());
        JLabel lblHorario = new JLabel("Horario: " + biblioteca.getHorario());
        JLabel lblTelefono = new JLabel("Teléfono: " + biblioteca.getTelefono());
        
        infoPanel.add(lblNombre);
        infoPanel.add(lblHorario);
        infoPanel.add(lblTelefono);
        
        JLabel lblTitulo = new JLabel("Sistema de Gestión de Biblioteca", JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitulo.setForeground(new Color(0, 102, 204));

        int prestamosActivos = DatabaseManager.contarPrestamosActivos();
        int reservasActivas = DatabaseManager.contarReservasActivas();
        int multasPendientes = DatabaseManager.contarMultasPendientes();
        int librosDisponibles = DatabaseManager.contarLibrosDisponibles();
        
        JLabel lblEstadisticas = new JLabel("<html><div style='text-align: center;'>"
                + "Estadísticas del Sistema:<br>"
                + "• Usuarios registrados: " + usuarios.size() + "<br>"
                + "• Libros en inventario: " + libros.size() + "<br>"
                + "• Préstamos activos: " + prestamosActivos + "<br>"
                + "• Reservas activas: " + reservasActivas + "<br>"
                + "• Multas activas: " + multasPendientes + "<br>"
                + "• Libros disponibles: " + librosDisponibles + "<br>"
                + "</div></html>", JLabel.CENTER);
        
        JLabel lblInstrucciones = new JLabel("<html><div style='text-align: center;'>"
                + "Instrucciones:<br>"
                + "1. Use la pestaña 'Usuarios' para gestionar estudiantes y profesores<br>"
                + "2. Use 'Libros' para administrar el inventario<br>"
                + "3. Use 'Préstamos' para gestionar préstamos y devoluciones<br>"
                + "4. Use 'Reservas' para gestionar reservas de libros<br>"
                + "5. Use 'Multas' para gestionar sanciones por retrasos<br>"
                + "6. Genere reportes en la pestaña 'Reportes'<br>"
                + "7. Use el menú 'Biblioteca' para gestionar la información institucional"
                + "</div></html>", JLabel.CENTER);
        
        JPanel welcomePanel = new JPanel(new BorderLayout());
        welcomePanel.setBorder(BorderFactory.createTitledBorder("Bienvenido al Sistema de Biblioteca"));
        welcomePanel.add(lblTitulo, BorderLayout.NORTH);
        welcomePanel.add(lblEstadisticas, BorderLayout.CENTER);
        
        mainPanel.add(infoPanel, BorderLayout.NORTH);
        mainPanel.add(welcomePanel, BorderLayout.CENTER);
        mainPanel.add(lblInstrucciones, BorderLayout.SOUTH);
        
        panel.add(mainPanel, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelUsuarios() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTabbedPane userTabbedPane = new JTabbedPane();
        userTabbedPane.addTab("Registrar Usuario", obtenerIcono(ICONO_REGISTRAR), crearPanelRegistroUsuario());
        userTabbedPane.addTab("Gestionar Usuarios", obtenerIcono(ICONO_GESTIONAR), crearPanelGestionUsuarios());

        panel.add(userTabbedPane, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelRegistroUsuario() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Formulario de Registro"));

        JTextField txtNombre = new JTextField();
        JTextField txtEmail = new JTextField();
        JTextField txtTelefono = new JTextField();
        JComboBox<String> cmbTipo = new JComboBox<>(new String[]{"Estudiante", "Profesor"});

        formPanel.add(new JLabel("Nombre:"));
        formPanel.add(txtNombre);
        formPanel.add(new JLabel("Email:"));
        formPanel.add(txtEmail);
        formPanel.add(new JLabel("Teléfono:"));
        formPanel.add(txtTelefono);
        formPanel.add(new JLabel("Tipo:"));
        formPanel.add(cmbTipo);

        JButton btnRegistrar = new JButton("Registrar Usuario");
        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registrarUsuario(txtNombre, txtEmail, txtTelefono, cmbTipo, panel);
            }
        });

        JButton btnLimpiar = new JButton("Limpiar Formulario");
        btnLimpiar.addActionListener(e -> {
            limpiarFormulario(txtNombre, txtEmail, txtTelefono);
            JOptionPane.showMessageDialog(panel, "Formulario limpiado");
        });

        agregarValidacionesUsuario(txtNombre, txtEmail, txtTelefono);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(btnRegistrar);
        buttonPanel.add(btnLimpiar);

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelGestionUsuarios() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        DefaultListModel<Usuario> listModel = new DefaultListModel<>();
        for (Usuario usuario : usuarios) {
            listModel.addElement(usuario);
        }
        JList<Usuario> userList = new JList<>(listModel);
        userList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        userList.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Usuario) {
                    Usuario usuario = (Usuario) value;
                    setText("U" + usuario.getIdUsuario() + " - " + usuario.getNombre() + " (" + usuario.getTipoUsuario() + ")");
                }
                return this;
            }
        });
        JScrollPane scrollPane = new JScrollPane(userList);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 5, 5));

        JButton btnEditar = new JButton("Editar Usuario");
        btnEditar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Usuario usuarioSeleccionado = userList.getSelectedValue();
                if (usuarioSeleccionado != null) {
                    editarUsuario(usuarioSeleccionado, listModel, panel);
                } else {
                    JOptionPane.showMessageDialog(panel, "Seleccione un usuario para editar");
                }
            }
        });

        JButton btnEliminar = new JButton("Eliminar Usuario");
        btnEliminar.addActionListener(e -> {
            Usuario usuarioSeleccionado = userList.getSelectedValue();
            if (usuarioSeleccionado != null) {
                int confirm = JOptionPane.showConfirmDialog(panel, 
                    "¿Está seguro de eliminar al usuario: " + usuarioSeleccionado.getNombre() + "?",
                    "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    if (DatabaseManager.eliminarUsuario(usuarioSeleccionado.getIdUsuario())) {
                        usuarios.remove(usuarioSeleccionado);
                        listModel.removeElement(usuarioSeleccionado);
                        JOptionPane.showMessageDialog(panel, "Usuario eliminado exitosamente");
                    } else {
                        JOptionPane.showMessageDialog(panel, "Error al eliminar usuario");
                    }
                }
            } else {
                JOptionPane.showMessageDialog(panel, "Seleccione un usuario para eliminar");
            }
        });

        JButton btnActualizar = new JButton("Actualizar Lista");
        btnActualizar.addActionListener(e -> {
            listModel.clear();
            usuarios = DatabaseManager.obtenerUsuarios();
            for (Usuario usuario : usuarios) {
                listModel.addElement(usuario);
            }
        });

        buttonPanel.add(btnEditar);
        buttonPanel.add(btnEliminar);
        buttonPanel.add(btnActualizar);

        panel.add(new JLabel("Usuarios Registrados:"), BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void editarUsuario(Usuario usuario, DefaultListModel<Usuario> listModel, JPanel parentPanel) {
        JDialog dialog = new JDialog(frame, "Editar Usuario", true);
        dialog.setLayout(new BorderLayout(10, 10));
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(parentPanel);

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 5, 5));

        JTextField txtNombre = new JTextField(usuario.getNombre());
        JTextField txtEmail = new JTextField(usuario.getEmail());
        JTextField txtTelefono = new JTextField(String.valueOf(usuario.getTelefono()));
        JComboBox<String> cmbTipo = new JComboBox<>(new String[]{"Estudiante", "Profesor"});
        cmbTipo.setSelectedItem(usuario.getTipoUsuario());

        formPanel.add(new JLabel("Nombre:"));
        formPanel.add(txtNombre);
        formPanel.add(new JLabel("Email:"));
        formPanel.add(txtEmail);
        formPanel.add(new JLabel("Teléfono:"));
        formPanel.add(txtTelefono);
        formPanel.add(new JLabel("Tipo:"));
        formPanel.add(cmbTipo);

        JButton btnGuardar = new JButton("Guardar Cambios");
        btnGuardar.addActionListener(e -> {
            try {
                if (!validarNombre(txtNombre.getText()) || !validarEmail(txtEmail.getText()) || 
                    !validarTelefono(txtTelefono.getText())) {
                    JOptionPane.showMessageDialog(dialog, "Por favor corrija los errores en los datos");
                    return;
                }

                usuario.setNombre(txtNombre.getText());
                usuario.setEmail(txtEmail.getText());
                usuario.setTelefono(Integer.parseInt(txtTelefono.getText()));
                usuario.setTipoUsuario((String) cmbTipo.getSelectedItem());

                if (DatabaseManager.actualizarUsuario(usuario)) {
                    listModel.removeElement(usuario);
                    listModel.addElement(usuario);
                    JOptionPane.showMessageDialog(dialog, "Usuario actualizado exitosamente");
                    dialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(dialog, "Error al actualizar usuario");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error: " + ex.getMessage());
            }
        });

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> dialog.dispose());

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(btnGuardar);
        buttonPanel.add(btnCancelar);

        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    private JPanel crearPanelLibros() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTabbedPane bookTabbedPane = new JTabbedPane();
        bookTabbedPane.addTab("Registrar Libro", obtenerIcono(ICONO_REGISTRAR), crearPanelRegistroLibro());
        bookTabbedPane.addTab("Gestionar Libros", obtenerIcono(ICONO_GESTIONAR), crearPanelGestionLibros());
        bookTabbedPane.addTab("Buscar Libros", obtenerIcono(ICONO_BUSCAR), crearPanelBuscarLibros());

        panel.add(bookTabbedPane, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelRegistroLibro() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formPanel = new JPanel(new GridLayout(7, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Formulario de Registro de Libro"));

        JTextField txtIsbn = new JTextField();
        JTextField txtTitulo = new JTextField();
        JTextField txtAutor = new JTextField();
        JTextField txtEditorial = new JTextField();
        JTextField txtAnio = new JTextField();
        JTextField txtCategoria = new JTextField();
        JComboBox<String> cmbEstado = new JComboBox<>(new String[]{"Disponible", "Prestado", "Reservado"});

        formPanel.add(new JLabel("ISBN:"));
        formPanel.add(txtIsbn);
        formPanel.add(new JLabel("Título:"));
        formPanel.add(txtTitulo);
        formPanel.add(new JLabel("Autor:"));
        formPanel.add(txtAutor);
        formPanel.add(new JLabel("Editorial:"));
        formPanel.add(txtEditorial);
        formPanel.add(new JLabel("Año:"));
        formPanel.add(txtAnio);
        formPanel.add(new JLabel("Categoría:"));
        formPanel.add(txtCategoria);
        formPanel.add(new JLabel("Estado:"));
        formPanel.add(cmbEstado);

        JButton btnRegistrar = new JButton("Registrar Libro");
        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String isbn = txtIsbn.getText().trim();
                    String titulo = txtTitulo.getText().trim();
                    String autor = txtAutor.getText().trim();
                    String editorial = txtEditorial.getText().trim();
                    int anio = Integer.parseInt(txtAnio.getText().trim());
                    String categoria = txtCategoria.getText().trim();
                    String estado = (String) cmbEstado.getSelectedItem();

                    if (isbn.isEmpty() || titulo.isEmpty() || autor.isEmpty()) {
                        JOptionPane.showMessageDialog(panel, "ISBN, Título y Autor son campos obligatorios");
                        return;
                    }

                    Libro libro = new Libro(isbn, titulo, autor, editorial, anio, categoria, estado);
                    
                    if (DatabaseManager.insertarLibro(libro)) {
                        libros.add(libro);
                        JOptionPane.showMessageDialog(panel, 
                            "Libro registrado exitosamente!\n" +
                            "Título: " + titulo + "\n" +
                            "Autor: " + autor + "\n" +
                            "ISBN: " + isbn);
                        limpiarFormulario(txtIsbn, txtTitulo, txtAutor, txtEditorial, txtAnio, txtCategoria);
                    } else {
                        JOptionPane.showMessageDialog(panel, "Error al registrar libro");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(panel, "Error en los datos: " + ex.getMessage());
                }
            }
        });

        JButton btnLimpiar = new JButton("Limpiar Formulario");
        btnLimpiar.addActionListener(e -> limpiarFormulario(txtIsbn, txtTitulo, txtAutor, txtEditorial, txtAnio, txtCategoria));

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(btnRegistrar);
        buttonPanel.add(btnLimpiar);

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelGestionLibros() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        DefaultListModel<Libro> listModel = new DefaultListModel<>();
        for (Libro libro : libros) {
            listModel.addElement(libro);
        }
        JList<Libro> bookList = new JList<>(listModel);
        bookList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(bookList);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 5, 5));

        JButton btnEditar = new JButton("Editar Libro");
        btnEditar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Libro libroSeleccionado = bookList.getSelectedValue();
                if (libroSeleccionado != null) {
                    editarLibro(libroSeleccionado, listModel, panel);
                } else {
                    JOptionPane.showMessageDialog(panel, "Seleccione un libro para editar");
                }
            }
        });

        JButton btnEliminar = new JButton("Eliminar Libro");
        btnEliminar.addActionListener(e -> {
            Libro libroSeleccionado = bookList.getSelectedValue();
            if (libroSeleccionado != null) {
                int confirm = JOptionPane.showConfirmDialog(panel, 
                    "¿Está seguro de eliminar el libro: " + libroSeleccionado.getTitulo() + "?",
                    "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    if (DatabaseManager.eliminarLibro(libroSeleccionado.getIsbn())) {
                        libros.remove(libroSeleccionado);
                        listModel.removeElement(libroSeleccionado);
                        JOptionPane.showMessageDialog(panel, "Libro eliminado exitosamente");
                    } else {
                        JOptionPane.showMessageDialog(panel, "Error al eliminar libro");
                    }
                }
            } else {
                JOptionPane.showMessageDialog(panel, "Seleccione un libro para eliminar");
            }
        });

        JButton btnActualizar = new JButton("Actualizar Lista");
        btnActualizar.addActionListener(e -> {
            listModel.clear();
            libros = DatabaseManager.obtenerLibros();
            for (Libro libro : libros) {
                listModel.addElement(libro);
            }
        });

        buttonPanel.add(btnEditar);
        buttonPanel.add(btnEliminar);
        buttonPanel.add(btnActualizar);

        panel.add(new JLabel("Libros Registrados:"), BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel crearPanelBuscarLibros() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel searchPanel = new JPanel(new FlowLayout());
        JTextField txtBusqueda = new JTextField(20);
        JButton btnBuscar = new JButton("Buscar");
        JComboBox<String> cmbCriterio = new JComboBox<>(new String[]{"Título", "Autor", "Categoría", "ISBN"});

        searchPanel.add(new JLabel("Buscar por:"));
        searchPanel.add(cmbCriterio);
        searchPanel.add(txtBusqueda);
        searchPanel.add(btnBuscar);

        DefaultListModel<Libro> resultModel = new DefaultListModel<>();
        JList<Libro> resultList = new JList<>(resultModel);
        JScrollPane scrollPane = new JScrollPane(resultList);

        btnBuscar.addActionListener(e -> {
            String busqueda = txtBusqueda.getText().trim();
            String criterio = (String) cmbCriterio.getSelectedItem();
            if (!busqueda.isEmpty()) {
                resultModel.clear();
                List<Libro> librosEncontrados = DatabaseManager.buscarLibros(criterio, busqueda);
                for (Libro libro : librosEncontrados) {
                    resultModel.addElement(libro);
                }
                if (resultModel.isEmpty()) {
                    JOptionPane.showMessageDialog(panel, "No se encontraron libros");
                }
            }
        });

        panel.add(searchPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }

    private void editarLibro(Libro libro, DefaultListModel<Libro> listModel, JPanel parentPanel) {
        JDialog dialog = new JDialog(frame, "Editar Libro", true);
        dialog.setLayout(new BorderLayout(10, 10));
        dialog.setSize(400, 350);
        dialog.setLocationRelativeTo(parentPanel);

        JPanel formPanel = new JPanel(new GridLayout(7, 2, 5, 5));

        JTextField txtTitulo = new JTextField(libro.getTitulo());
        JTextField txtAutor = new JTextField(libro.getAutor());
        JTextField txtEditorial = new JTextField(libro.getEditorial());
        JTextField txtAnio = new JTextField(String.valueOf(libro.getAnioRepublicacion()));
        JTextField txtCategoria = new JTextField(libro.getCategoria());
        JComboBox<String> cmbEstado = new JComboBox<>(new String[]{"Disponible", "Prestado", "Reservado"});
        cmbEstado.setSelectedItem(libro.getEstado());

        formPanel.add(new JLabel("Título:"));
        formPanel.add(txtTitulo);
        formPanel.add(new JLabel("Autor:"));
        formPanel.add(txtAutor);
        formPanel.add(new JLabel("Editorial:"));
        formPanel.add(txtEditorial);
        formPanel.add(new JLabel("Año:"));
        formPanel.add(txtAnio);
        formPanel.add(new JLabel("Categoría:"));
        formPanel.add(txtCategoria);
        formPanel.add(new JLabel("Estado:"));
        formPanel.add(cmbEstado);

        JButton btnGuardar = new JButton("Guardar Cambios");
        btnGuardar.addActionListener(e -> {
            try {
                libro.setTitulo(txtTitulo.getText());
                libro.setAutor(txtAutor.getText());
                libro.setEditorial(txtEditorial.getText());
                libro.setAnioRepublicacion(Integer.parseInt(txtAnio.getText()));
                libro.setCategoria(txtCategoria.getText());
                libro.setEstado((String) cmbEstado.getSelectedItem());

                if (DatabaseManager.actualizarLibro(libro)) {
                    listModel.removeElement(libro);
                    listModel.addElement(libro);
                    JOptionPane.showMessageDialog(dialog, "Libro actualizado exitosamente");
                    dialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(dialog, "Error al actualizar libro");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error: " + ex.getMessage());
            }
        });

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> dialog.dispose());

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(btnGuardar);
        buttonPanel.add(btnCancelar);

        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    private JPanel crearPanelPrestamos() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTabbedPane loanTabbedPane = new JTabbedPane();
        loanTabbedPane.addTab("Realizar Préstamo", obtenerIcono(ICONO_REGISTRAR), crearPanelRealizarPrestamo());
        loanTabbedPane.addTab("Préstamos Activos", obtenerIcono(ICONO_GESTIONAR), crearPanelPrestamosActivos());

        panel.add(loanTabbedPane, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelRealizarPrestamo() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Nuevo Préstamo"));

        JComboBox<Usuario> cmbUsuarios = new JComboBox<>();
        for (Usuario usuario : usuarios) {
            cmbUsuarios.addItem(usuario);
        }

        JComboBox<Libro> cmbLibros = new JComboBox<>();
        for (Libro libro : libros) {
            if ("Disponible".equals(libro.getEstado())) {
                cmbLibros.addItem(libro);
            }
        }

        JTextField txtDias = new JTextField("15");

        formPanel.add(new JLabel("Usuario:"));
        formPanel.add(cmbUsuarios);
        formPanel.add(new JLabel("Libro:"));
        formPanel.add(cmbLibros);
        formPanel.add(new JLabel("Días de préstamo:"));
        formPanel.add(txtDias);

        JButton btnRealizarPrestamo = new JButton("Realizar Préstamo");
        btnRealizarPrestamo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Usuario usuario = (Usuario) cmbUsuarios.getSelectedItem();
                Libro libro = (Libro) cmbLibros.getSelectedItem();
                
                if (usuario != null && libro != null) {
                    try {
                        String diasTexto = txtDias.getText().trim();
                        if (diasTexto.isEmpty()) {
                            JOptionPane.showMessageDialog(panel, "Ingrese la cantidad de días");
                            return;
                        }
                        
                        diasTexto = diasTexto.split("\\.")[0];
                        int dias = Integer.parseInt(diasTexto);
                        
                        if (dias <= 0) {
                            JOptionPane.showMessageDialog(panel, "Los días deben ser un número positivo");
                            return;
                        }

                        String idPrestamo = "P" + System.currentTimeMillis();
                        Date fechaPrestamo = new Date();
                        Date fechaDevolucionEsperada = new Date(fechaPrestamo.getTime() + 
                            dias * 24 * 60 * 60 * 1000L);

                        Prestamo prestamo = new Prestamo(idPrestamo, fechaPrestamo, fechaDevolucionEsperada, "Activo");
                        prestamo.setIdUsuario(usuario.getIdUsuario());
                        prestamo.setIdLibro(libro.getIsbn());
                        
                        if (DatabaseManager.insertarPrestamo(prestamo)) {
                            prestamos.add(prestamo);
                            libro.setEstado("Prestado");
                            DatabaseManager.actualizarLibro(libro);
                            
                            JOptionPane.showMessageDialog(panel, 
                                "Préstamo realizado exitosamente!\n" +
                                "Usuario: " + usuario.getNombre() + "\n" +
                                "Libro: " + libro.getTitulo() + "\n" +
                                "Fecha de devolución: " + fechaDevolucionEsperada);

                            // Actualizar combo box de libros
                            cmbLibros.removeAllItems();
                            libros = DatabaseManager.obtenerLibros();
                            for (Libro lib : libros) {
                                if ("Disponible".equals(lib.getEstado())) {
                                    cmbLibros.addItem(lib);
                                }
                            }
                        } else {
                            JOptionPane.showMessageDialog(panel, "Error al realizar préstamo");
                        }
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(panel, 
                            "Error: Los días deben ser un número entero válido\n" +
                            "Ejemplo: 15, 30, etc.");
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(panel, 
                            "Error inesperado: " + ex.getMessage());
                    }
                } else {
                    JOptionPane.showMessageDialog(panel, 
                        "Seleccione un usuario y un libro válidos");
                }
            }
        });

        JButton btnActualizarListas = new JButton("Actualizar Listas");
        btnActualizarListas.addActionListener(e -> {
            cmbUsuarios.removeAllItems();
            cmbLibros.removeAllItems();
            usuarios = DatabaseManager.obtenerUsuarios();
            libros = DatabaseManager.obtenerLibros();
            for (Usuario usuario : usuarios) {
                cmbUsuarios.addItem(usuario);
            }
            for (Libro libro : libros) {
                if ("Disponible".equals(libro.getEstado())) {
                    cmbLibros.addItem(libro);
                }
            }
        });

        txtDias.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && c != KeyEvent.VK_BACK_SPACE && c != KeyEvent.VK_DELETE) {
                    e.consume();
                }
            }
        });

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(btnRealizarPrestamo);
        buttonPanel.add(btnActualizarListas);

        formPanel.add(btnRealizarPrestamo);
        formPanel.add(btnActualizarListas);

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelPrestamosActivos() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] columnNames = {"ID Préstamo", "Usuario", "Libro", "Fecha Préstamo", "Fecha Devolución", "Estado"};

        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        Runnable actualizarTabla = () -> {
            tableModel.setRowCount(0);
            prestamos = DatabaseManager.obtenerPrestamos();
            
            for (Prestamo prestamo : prestamos) {
                if ("Activo".equals(prestamo.getEstado())) {
                    Usuario usuario = encontrarUsuario(prestamo.getIdUsuario());
                    Libro libro = encontrarLibro(prestamo.getIdLibro());
                    
                    tableModel.addRow(new Object[]{
                        prestamo.getIdPrestamo(),
                        usuario != null ? usuario.getNombre() : "N/A",
                        libro != null ? libro.getTitulo() : "N/A",
                        prestamo.getFechaPrestamo(),
                        prestamo.getFechaDevolucionEsperada(),
                        prestamo.getEstado()
                    });
                }
            }
        };

        actualizarTabla.run();

        JButton btnRegistrarDevolucion = new JButton("Registrar Devolución");
        btnRegistrarDevolucion.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                String idPrestamo = (String) tableModel.getValueAt(selectedRow, 0);
                Prestamo prestamo = encontrarPrestamo(idPrestamo);
                if (prestamo != null) {
                    prestamo.setEstado("Devuelto");
                    prestamo.setFechaDevolucion(new Date());
                    
                    if (DatabaseManager.actualizarPrestamo(prestamo)) {
                        Libro libro = encontrarLibro(prestamo.getIdLibro());
                        if (libro != null) {
                            libro.setEstado("Disponible");
                            DatabaseManager.actualizarLibro(libro);
                        }
                        
                        JOptionPane.showMessageDialog(panel, "Devolución registrada exitosamente");
                        tableModel.removeRow(selectedRow);
                    } else {
                        JOptionPane.showMessageDialog(panel, "Error al registrar devolución");
                    }
                }
            } else {
                JOptionPane.showMessageDialog(panel, "Seleccione un préstamo para registrar devolución");
            }
        });

        JButton btnActualizar = new JButton("Actualizar Lista");
        btnActualizar.addActionListener(e -> actualizarTabla.run());

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(btnRegistrarDevolucion);
        buttonPanel.add(btnActualizar);

        panel.add(new JLabel("Préstamos Activos:"), BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel crearPanelReservas() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTabbedPane reservasTabbedPane = new JTabbedPane();
        reservasTabbedPane.addTab("Realizar Reserva", obtenerIcono(ICONO_REGISTRAR), crearPanelRealizarReserva());
        reservasTabbedPane.addTab("Reservas Activas", obtenerIcono(ICONO_GESTIONAR), crearPanelReservasActivas());

        panel.add(reservasTabbedPane, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelRealizarReserva() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Nueva Reserva"));

        JComboBox<Usuario> cmbUsuarios = new JComboBox<>();
        for (Usuario usuario : usuarios) {
            cmbUsuarios.addItem(usuario);
        }

        JComboBox<Libro> cmbLibros = new JComboBox<>();
        for (Libro libro : libros) {
            if ("Disponible".equals(libro.getEstado())) {
                cmbLibros.addItem(libro);
            }
        }

        formPanel.add(new JLabel("Usuario:"));
        formPanel.add(cmbUsuarios);
        formPanel.add(new JLabel("Libro:"));
        formPanel.add(cmbLibros);

        JButton btnRealizarReserva = new JButton("Realizar Reserva");
        btnRealizarReserva.addActionListener(e -> {
            Usuario usuario = (Usuario) cmbUsuarios.getSelectedItem();
            Libro libro = (Libro) cmbLibros.getSelectedItem();
            
            if (usuario != null && libro != null) {
                String idReserva = "R" + System.currentTimeMillis();
                Date fechaReserva = new Date();

                Reserva reserva = new Reserva(idReserva, fechaReserva, "Activa", usuario.getIdUsuario(), libro.getIsbn());
                
                if (DatabaseManager.insertarReserva(reserva)) {
                    reservas.add(reserva);
                    libro.setEstado("Reservado");
                    DatabaseManager.actualizarLibro(libro);
                    
                    JOptionPane.showMessageDialog(panel, 
                        "Reserva realizada exitosamente!\n" +
                        "Usuario: " + usuario.getNombre() + "\n" +
                        "Libro: " + libro.getTitulo() + "\n" +
                        "ID Reserva: " + idReserva);

                    // Actualizar combo box de libros
                    cmbLibros.removeAllItems();
                    libros = DatabaseManager.obtenerLibros();
                    for (Libro lib : libros) {
                        if ("Disponible".equals(lib.getEstado())) {
                            cmbLibros.addItem(lib);
                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(panel, "Error al realizar reserva");
                }
            } else {
                JOptionPane.showMessageDialog(panel, "Seleccione un usuario y un libro válidos");
            }
        });

        JButton btnActualizarListas = new JButton("Actualizar Listas");
        btnActualizarListas.addActionListener(e -> {
            cmbUsuarios.removeAllItems();
            cmbLibros.removeAllItems();
            usuarios = DatabaseManager.obtenerUsuarios();
            libros = DatabaseManager.obtenerLibros();
            for (Usuario usuario : usuarios) {
                cmbUsuarios.addItem(usuario);
            }
            for (Libro libro : libros) {
                if ("Disponible".equals(libro.getEstado())) {
                    cmbLibros.addItem(libro);
                }
            }
        });

        formPanel.add(btnRealizarReserva);
        formPanel.add(btnActualizarListas);

        panel.add(formPanel, BorderLayout.NORTH);
        return panel;
    }

    private JPanel crearPanelReservasActivas() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] columnNames = {"ID Reserva", "Usuario", "Libro", "Fecha Reserva", "Estado"};
        
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        Runnable actualizarTabla = () -> {
            tableModel.setRowCount(0);
            reservas = DatabaseManager.obtenerReservas();
            
            for (Reserva reserva : reservas) {
                if ("Activa".equals(reserva.getEstado())) {
                    Usuario usuario = encontrarUsuario(reserva.getIdUsuario());
                    Libro libro = encontrarLibro(reserva.getIdLibro());
                    
                    tableModel.addRow(new Object[]{
                        reserva.getIdReserva(),
                        usuario != null ? usuario.getNombre() : "N/A",
                        libro != null ? libro.getTitulo() : "N/A",
                        reserva.getFechaReserva(),
                        reserva.getEstado()
                    });
                }
            }
        };

        actualizarTabla.run();

        JButton btnConvertirPrestamo = new JButton("Convertir a Préstamo");
        btnConvertirPrestamo.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                String idReserva = (String) tableModel.getValueAt(selectedRow, 0);
                Reserva reserva = encontrarReserva(idReserva);
                if (reserva != null) {
                    String idPrestamo = "P" + System.currentTimeMillis();
                    Date fechaPrestamo = new Date();
                    Date fechaDevolucionEsperada = new Date(fechaPrestamo.getTime() + 15 * 24 * 60 * 60 * 1000L);

                    Prestamo prestamo = new Prestamo(idPrestamo, fechaPrestamo, fechaDevolucionEsperada, "Activo");
                    prestamo.setIdUsuario(reserva.getIdUsuario());
                    prestamo.setIdLibro(reserva.getIdLibro());
                    
                    if (DatabaseManager.insertarPrestamo(prestamo)) {
                        prestamos.add(prestamo);
                        reserva.setEstado("Completada");
                        DatabaseManager.actualizarReserva(reserva);
                        
                        Libro libro = encontrarLibro(reserva.getIdLibro());
                        if (libro != null) {
                            libro.setEstado("Prestado");
                            DatabaseManager.actualizarLibro(libro);
                        }
                        
                        JOptionPane.showMessageDialog(panel, "Reserva convertida a préstamo exitosamente");
                        actualizarTabla.run();
                    } else {
                        JOptionPane.showMessageDialog(panel, "Error al convertir reserva a préstamo");
                    }
                }
            } else {
                JOptionPane.showMessageDialog(panel, "Seleccione una reserva para convertir a préstamo");
            }
        });

        JButton btnCancelarReserva = new JButton("Cancelar Reserva");
        btnCancelarReserva.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                String idReserva = (String) tableModel.getValueAt(selectedRow, 0);
                Reserva reserva = encontrarReserva(idReserva);
                if (reserva != null) {
                    reserva.setEstado("Cancelada");
                    if (DatabaseManager.actualizarReserva(reserva)) {
                        Libro libro = encontrarLibro(reserva.getIdLibro());
                        if (libro != null) {
                            libro.setEstado("Disponible");
                            DatabaseManager.actualizarLibro(libro);
                        }
                        
                        JOptionPane.showMessageDialog(panel, "Reserva cancelada exitosamente");
                        actualizarTabla.run();
                    } else {
                        JOptionPane.showMessageDialog(panel, "Error al cancelar reserva");
                    }
                }
            } else {
                JOptionPane.showMessageDialog(panel, "Seleccione una reserva para cancelar");
            }
        });

        JButton btnActualizar = new JButton("Actualizar Lista");
        btnActualizar.addActionListener(e -> actualizarTabla.run());

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(btnConvertirPrestamo);
        buttonPanel.add(btnCancelarReserva);
        buttonPanel.add(btnActualizar);

        panel.add(new JLabel("Reservas Activas:"), BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel crearPanelMultas() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTabbedPane multasTabbedPane = new JTabbedPane();
        multasTabbedPane.addTab("Multas Activas", obtenerIcono(ICONO_GESTIONAR), crearPanelMultasActivas());
        multasTabbedPane.addTab("Generar Multas", obtenerIcono(ICONO_REGISTRAR), crearPanelGenerarMultas());
        multasTabbedPane.addTab("Pagar Multas", obtenerIcono(ICONO_BUSCAR), crearPanelPagarMultas());

        panel.add(multasTabbedPane, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelMultasActivas() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] columnNames = {"ID Multa", "Usuario", "Monto", "Motivo", "Fecha Generación", "Estado"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        actualizarTablaMultas(tableModel);

        JButton btnActualizar = new JButton("Actualizar Lista");
        btnActualizar.addActionListener(e -> actualizarTablaMultas(tableModel));

        JButton btnVerDetalle = new JButton("Ver Detalle");
        btnVerDetalle.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int idMulta = (int) tableModel.getValueAt(selectedRow, 0);
                Multa multa = encontrarMulta(idMulta);
                if (multa != null) {
                    mostrarDetalleMulta(multa, panel);
                }
            } else {
                JOptionPane.showMessageDialog(panel, "Seleccione una multa para ver detalles");
            }
        });

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(btnActualizar);
        buttonPanel.add(btnVerDetalle);

        panel.add(new JLabel("Multas Registradas:"), BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel crearPanelGenerarMultas() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Generar Multa por Retraso"));

        JComboBox<Prestamo> cmbPrestamosVencidos = new JComboBox<>();
        JTextField txtDiasRetraso = new JTextField();
        JLabel lblMontoCalculado = new JLabel("$0.00");

        actualizarPrestamosVencidos(cmbPrestamosVencidos);

        formPanel.add(new JLabel("Préstamo Vencido:"));
        formPanel.add(cmbPrestamosVencidos);
        formPanel.add(new JLabel("Días de retraso:"));
        formPanel.add(txtDiasRetraso);
        formPanel.add(new JLabel("Monto calculado:"));
        formPanel.add(lblMontoCalculado);

        txtDiasRetraso.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                try {
                    int dias = Integer.parseInt(txtDiasRetraso.getText());
                    double monto = dias * TARIFA_MULTA_POR_DIA;
                    lblMontoCalculado.setText("$" + String.format("%.2f", monto));
                } catch (NumberFormatException ex) {
                    lblMontoCalculado.setText("$0.00");
                }
            }
        });

        JButton btnGenerarMulta = new JButton("Generar Multa");
        btnGenerarMulta.addActionListener(e -> {
            Prestamo prestamo = (Prestamo) cmbPrestamosVencidos.getSelectedItem();
            if (prestamo != null) {
                try {
                    int diasRetraso = Integer.parseInt(txtDiasRetraso.getText());
                    if (diasRetraso <= 0) {
                        JOptionPane.showMessageDialog(panel, "Los días de retraso deben ser mayores a 0");
                        return;
                    }

                    double monto = diasRetraso * TARIFA_MULTA_POR_DIA;
                    String motivo = "Retraso en devolución - " + diasRetraso + " días";

                    int nuevoId = multas.isEmpty() ? 1 : multas.stream()
                            .mapToInt(Multa::getIdMulta)
                            .max().orElse(0) + 1;

                    Multa multa = new Multa(nuevoId, monto, motivo, "Pendiente", 
                                           new Date(), prestamo.getIdUsuario(), prestamo.getIdPrestamo());
                    
                    if (DatabaseManager.insertarMulta(multa)) {
                        multas.add(multa);
                        JOptionPane.showMessageDialog(panel,
                            "Multa generada exitosamente!\n" +
                            "Usuario: " + encontrarUsuario(prestamo.getIdUsuario()).getNombre() + "\n" +
                            "Monto: $" + String.format("%.2f", monto) + "\n" +
                            "Motivo: " + motivo);

                        txtDiasRetraso.setText("");
                        lblMontoCalculado.setText("$0.00");
                        actualizarPrestamosVencidos(cmbPrestamosVencidos);
                    } else {
                        JOptionPane.showMessageDialog(panel, "Error al generar multa");
                    }

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(panel, "Ingrese un número válido de días");
                }
            } else {
                JOptionPane.showMessageDialog(panel, "No hay préstamos vencidos seleccionados");
            }
        });

        JButton btnCalcularAutomatico = new JButton("Calcular Retraso Automático");
        btnCalcularAutomatico.addActionListener(e -> {
            Prestamo prestamo = (Prestamo) cmbPrestamosVencidos.getSelectedItem();
            if (prestamo != null) {
                int diasRetraso = calcularDiasRetrasoAutomatico(prestamo);
                txtDiasRetraso.setText(String.valueOf(diasRetraso));
                double monto = diasRetraso * TARIFA_MULTA_POR_DIA;
                lblMontoCalculado.setText("$" + String.format("%.2f", monto));
            }
        });

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(btnGenerarMulta);
        buttonPanel.add(btnCalcularAutomatico);

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelPagarMultas() {
    JPanel panel = new JPanel(new BorderLayout(10, 10));
    panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

    DefaultListModel<Multa> listModel = new DefaultListModel<>();
    multas = DatabaseManager.obtenerMultas();
    for (Multa multa : multas) {
        if ("Pendiente".equals(multa.getEstado())) {
            listModel.addElement(multa);
        }
    }
    JList<Multa> multasList = new JList<>(listModel);
    multasList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    JScrollPane scrollPane = new JScrollPane(multasList);

    JButton btnPagarMulta = new JButton("Pagar Multa y Registrar Devolución");
    btnPagarMulta.addActionListener(e -> {
        Multa multaSeleccionada = multasList.getSelectedValue();
        if (multaSeleccionada != null) {
            int confirm = JOptionPane.showConfirmDialog(panel,
                "¿Está seguro de pagar la multa y registrar la devolución?\n" +
                "Usuario: " + encontrarUsuario(multaSeleccionada.getIdUsuario()).getNombre() + "\n" +
                "Monto: $" + String.format("%.2f", multaSeleccionada.getMonto()) + "\n" +
                "Motivo: " + multaSeleccionada.getMotivo() + "\n\n" +
                "Esta acción también registrará la devolución del libro.",
                "Confirmar Pago y Devolución", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                multaSeleccionada.registrarPago();
                
                Prestamo prestamo = encontrarPrestamo(multaSeleccionada.getIdPrestamo());
                if (prestamo != null && "Activo".equals(prestamo.getEstado())) {
                    prestamo.setEstado("Devuelto");
                    prestamo.setFechaDevolucion(new Date());
                    
                    Libro libro = encontrarLibro(prestamo.getIdLibro());
                    if (libro != null) {
                        libro.setEstado("Disponible");

                        boolean exitoMulta = DatabaseManager.actualizarMulta(multaSeleccionada);
                        boolean exitoPrestamo = DatabaseManager.actualizarPrestamo(prestamo);
                        boolean exitoLibro = DatabaseManager.actualizarLibro(libro);
                        
                        if (exitoMulta && exitoPrestamo && exitoLibro) {
                            listModel.removeElement(multaSeleccionada);
                            JOptionPane.showMessageDialog(panel, 
                                "Multa pagada y devolución registrada exitosamente\n" +
                                "Libro: " + libro.getTitulo() + " ahora está disponible");
                        } else {
                            JOptionPane.showMessageDialog(panel, 
                                "Error al completar la operación. Verifique los datos.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(panel, "Error: Libro no encontrado");
                    }
                } else {
                    JOptionPane.showMessageDialog(panel, 
                        "Error: Préstamo no encontrado o ya fue devuelto");
                }
            }
        } else {
            JOptionPane.showMessageDialog(panel, "Seleccione una multa para pagar");
        }
    });

    JButton btnActualizar = new JButton("Actualizar Lista");
    btnActualizar.addActionListener(e -> {
        listModel.clear();
        multas = DatabaseManager.obtenerMultas();
        for (Multa multa : multas) {
            if ("Pendiente".equals(multa.getEstado())) {
                listModel.addElement(multa);
            }
        }
    });

    JPanel buttonPanel = new JPanel(new FlowLayout());
    buttonPanel.add(btnPagarMulta);
    buttonPanel.add(btnActualizar);

    panel.add(new JLabel("Multas Pendientes de Pago:"), BorderLayout.NORTH);
    panel.add(scrollPane, BorderLayout.CENTER);
    panel.add(buttonPanel, BorderLayout.SOUTH);

    return panel;
}
    private JPanel crearPanelReportes() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextArea areaReporte = new JTextArea(20, 50);
        areaReporte.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(areaReporte);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 4, 5, 5));

        JButton btnReporteGeneral = new JButton("Reporte General");
        btnReporteGeneral.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                generarReporteGeneral(areaReporte);
            }
        });

        JButton btnReporteUsuarios = new JButton("Reporte Usuarios");
        btnReporteUsuarios.addActionListener(e -> generarReporteUsuarios(areaReporte));

        JButton btnReporteLibros = new JButton("Reporte Libros");
        btnReporteLibros.addActionListener(e -> generarReporteLibros(areaReporte));

        JButton btnReportePrestamos = new JButton("Reporte Préstamos");
        btnReportePrestamos.addActionListener(e -> generarReportePrestamos(areaReporte));

        buttonPanel.add(btnReporteGeneral);
        buttonPanel.add(btnReporteUsuarios);
        buttonPanel.add(btnReporteLibros);
        buttonPanel.add(btnReportePrestamos);

        panel.add(buttonPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void generarReporteGeneral(JTextArea areaReporte) {
        StringBuilder reporte = new StringBuilder();
        reporte.append("=== REPORTE GENERAL DE BIBLIOTECA ===\n\n");
        reporte.append("INFORMACIÓN DE LA BIBLIOTECA:\n");
        reporte.append("Nombre: ").append(biblioteca.getNombre()).append("\n");
        reporte.append("Horario: ").append(biblioteca.getHorario()).append("\n");
        reporte.append("Teléfono: ").append(biblioteca.getTelefono()).append("\n\n");

        reporte.append("USUARIOS REGISTRADOS: ").append(usuarios.size()).append("\n");
        reporte.append("• Estudiantes: ").append(usuarios.stream().filter(u -> "Estudiante".equals(u.getTipoUsuario())).count()).append("\n");
        reporte.append("• Profesores: ").append(usuarios.stream().filter(u -> "Profesor".equals(u.getTipoUsuario())).count()).append("\n\n");

        reporte.append("LIBROS EN SISTEMA: ").append(libros.size()).append("\n");
        long disponibles = libros.stream().filter(l -> "Disponible".equals(l.getEstado())).count();
        long prestados = libros.stream().filter(l -> "Prestado".equals(l.getEstado())).count();
        long reservados = libros.stream().filter(l -> "Reservado".equals(l.getEstado())).count();
        reporte.append("• Disponibles: ").append(disponibles).append("\n");
        reporte.append("• Prestados: ").append(prestados).append("\n");
        reporte.append("• Reservados: ").append(reservados).append("\n\n");

        int prestamosActivos = DatabaseManager.contarPrestamosActivos();
        long prestamosCompletados = prestamos.stream().filter(p -> "Devuelto".equals(p.getEstado())).count();
        
        reporte.append("PRÉSTAMOS ACTIVOS: ").append(prestamosActivos).append("\n");
        reporte.append("PRÉSTAMOS COMPLETADOS: ").append(prestamosCompletados).append("\n\n");

        int reservasActivas = DatabaseManager.contarReservasActivas();
        long reservasCompletadas = reservas.stream().filter(r -> "Completada".equals(r.getEstado())).count();
        reporte.append("RESERVAS ACTIVAS: ").append(reservasActivas).append("\n");
        reporte.append("RESERVAS COMPLETADAS: ").append(reservasCompletadas).append("\n\n");

        reporte.append("MULTAS:\n");
        int multasPendientes = DatabaseManager.contarMultasPendientes();
        long multasPagadas = multas.stream().filter(m -> "Pagada".equals(m.getEstado())).count();
        double totalRecaudado = multas.stream().filter(m -> "Pagada".equals(m.getEstado())).mapToDouble(Multa::getMonto).sum();
        reporte.append("• Pendientes: ").append(multasPendientes).append("\n");
        reporte.append("• Pagadas: ").append(multasPagadas).append("\n");
        reporte.append("• Total recaudado: $").append(String.format("%.2f", totalRecaudado)).append("\n");

        areaReporte.setText(reporte.toString());
    }

    private void generarReporteUsuarios(JTextArea areaReporte) {
        StringBuilder reporte = new StringBuilder();
        reporte.append("=== REPORTE DETALLADO DE USUARIOS ===\n\n");
        
        reporte.append("ESTUDIANTES:\n");
        reporte.append("------------\n");
        usuarios.stream()
                .filter(u -> "Estudiante".equals(u.getTipoUsuario()))
                .forEach(u -> reporte.append("• U").append(u.getIdUsuario())
                                   .append(" - ").append(u.getNombre())
                                   .append(" - ").append(u.getEmail())
                                   .append(" - ").append(u.getTelefono())
                                   .append("\n"));
        
        reporte.append("\nPROFESORES:\n");
        reporte.append("-----------\n");
        usuarios.stream()
                .filter(u -> "Profesor".equals(u.getTipoUsuario()))
                .forEach(u -> reporte.append("• U").append(u.getIdUsuario())
                                   .append(" - ").append(u.getNombre())
                                   .append(" - ").append(u.getEmail())
                                   .append(" - ").append(u.getTelefono())
                                   .append("\n"));

        areaReporte.setText(reporte.toString());
    }

    private void generarReporteLibros(JTextArea areaReporte) {
        StringBuilder reporte = new StringBuilder();
        reporte.append("=== REPORTE DETALLADO DE LIBROS ===\n\n");
        
        reporte.append("POR CATEGORÍA:\n");
        reporte.append("--------------\n");
        
        libros.stream()
              .map(Libro::getCategoria)
              .distinct()
              .forEach(categoria -> {
                  long count = libros.stream().filter(l -> categoria.equals(l.getCategoria())).count();
                  reporte.append("• ").append(categoria).append(": ").append(count).append(" libros\n");
              });
        
        reporte.append("\nDETALLE COMPLETO:\n");
        reporte.append("-----------------\n");
        for (Libro libro : libros) {
            reporte.append("• ").append(libro.getTitulo())
                   .append(" - ").append(libro.getAutor())
                   .append(" (").append(libro.getIsbn()).append(")")
                   .append(" [").append(libro.getEstado()).append("]\n");
        }

        areaReporte.setText(reporte.toString());
    }

    private void generarReportePrestamos(JTextArea areaReporte) {
        StringBuilder reporte = new StringBuilder();
        reporte.append("=== REPORTE DETALLADO DE PRÉSTAMOS ===\n\n");
        
        reporte.append("PRÉSTAMOS ACTIVOS:\n");
        reporte.append("------------------\n");
        prestamos.stream()
                .filter(p -> "Activo".equals(p.getEstado()))
                .forEach(p -> {
                    Usuario usuario = encontrarUsuario(p.getIdUsuario());
                    Libro libro = encontrarLibro(p.getIdLibro());
                    reporte.append("• ").append(p.getIdPrestamo())
                           .append(" - ").append(usuario != null ? usuario.getNombre() : "N/A")
                           .append(" - ").append(libro != null ? libro.getTitulo() : "N/A")
                           .append(" - ").append(p.getFechaDevolucionEsperada())
                           .append("\n");
                });
        
        reporte.append("\nPRÉSTAMOS COMPLETADOS:\n");
        reporte.append("----------------------\n");
        prestamos.stream()
                .filter(p -> "Devuelto".equals(p.getEstado()))
                .forEach(p -> {
                    Usuario usuario = encontrarUsuario(p.getIdUsuario());
                    Libro libro = encontrarLibro(p.getIdLibro());
                    reporte.append("• ").append(p.getIdPrestamo())
                           .append(" - ").append(usuario != null ? usuario.getNombre() : "N/A")
                           .append(" - ").append(libro != null ? libro.getTitulo() : "N/A")
                           .append(" - ").append(p.getFechaDevolucion())
                           .append("\n");
                });

        areaReporte.setText(reporte.toString());
    }

    private void registrarUsuario(JTextField txtNombre, JTextField txtEmail, 
                                 JTextField txtTelefono, JComboBox<String> cmbTipo, JPanel panel) {
        try {
            String nombre = txtNombre.getText().trim();
            if (!validarNombre(nombre)) {
                JOptionPane.showMessageDialog(panel, 
                    "Nombre inválido. No debe contener números y debe tener al menos 2 caracteres.",
                    "Error de Validación", JOptionPane.ERROR_MESSAGE);
                txtNombre.requestFocus();
                return;
            }

            String email = txtEmail.getText().trim();
            if (!validarEmail(email)) {
                JOptionPane.showMessageDialog(panel, 
                    "Email inválido. Debe seguir la estructura: usuario@dominio.com",
                    "Error de Validación", JOptionPane.ERROR_MESSAGE);
                txtEmail.requestFocus();
                return;
            }

            String telefonoStr = txtTelefono.getText().trim();
            if (!validarTelefono(telefonoStr)) {
                JOptionPane.showMessageDialog(panel, 
                    "Teléfono inválido. Debe contener exactamente 9 números.",
                    "Error de Validación", JOptionPane.ERROR_MESSAGE);
                txtTelefono.requestFocus();
                return;
            }
            int telefono = Integer.parseInt(telefonoStr);

            String tipo = (String) cmbTipo.getSelectedItem();
           
            Usuario usuario;
            if ("Estudiante".equals(tipo)) {
                usuario = new Estudiante(0, nombre, email, telefono);
            } else {
                usuario = new Profesor(0, nombre, email, telefono);
            }

            if (DatabaseManager.insertarUsuario(usuario)) {
                usuarios = DatabaseManager.obtenerUsuarios();
                JOptionPane.showMessageDialog(panel, 
                    "Usuario registrado exitosamente!\n" +
                    "Nombre: " + nombre + "\n" +
                    "Tipo: " + tipo + "\n" +
                    "Email: " + email + "\n" +
                    "Teléfono: " + telefonoStr);
                
                limpiarFormulario(txtNombre, txtEmail, txtTelefono);
            } else {
                JOptionPane.showMessageDialog(panel, "Error al registrar usuario");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(panel, "Error inesperado: " + ex.getMessage());
        }
    }

    private void agregarValidacionesUsuario(JTextField txtNombre, 
                                           JTextField txtEmail, JTextField txtTelefono) {
        txtNombre.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String texto = txtNombre.getText();
                if (!texto.isEmpty()) {
                    txtNombre.setBackground(texto.matches(".*\\d.*") ? Color.PINK : Color.WHITE);
                } else {
                    txtNombre.setBackground(Color.WHITE);
                }
            }
        });

        txtEmail.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String texto = txtEmail.getText();
                if (!texto.isEmpty()) {
                    txtEmail.setBackground(!validarEmail(texto) ? Color.PINK : Color.WHITE);
                } else {
                    txtEmail.setBackground(Color.WHITE);
                }
            }
        });

        txtTelefono.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String texto = txtTelefono.getText();
                if (!texto.isEmpty()) {
                    txtTelefono.setBackground(!texto.matches("\\d{0,9}") ? Color.PINK : Color.WHITE);
                } else {
                    txtTelefono.setBackground(Color.WHITE);
                }
            }
        });
    }

    private boolean validarNombre(String nombre) {
        return nombre != null && nombre.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]{2,}$") && !nombre.matches(".*\\d.*");
    }

    private boolean validarEmail(String email) {
        return email != null && email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
    }

    private boolean validarTelefono(String telefono) {
        return telefono != null && telefono.matches("^\\d{9}$");
    }

    private Usuario encontrarUsuario(int idUsuario) {
        return usuarios.stream().filter(u -> u.getIdUsuario() == idUsuario).findFirst().orElse(null);
    }

    private Libro encontrarLibro(String isbn) {
        return libros.stream().filter(l -> l.getIsbn().equals(isbn)).findFirst().orElse(null);
    }

    private Prestamo encontrarPrestamo(String idPrestamo) {
        return prestamos.stream().filter(p -> p.getIdPrestamo().equals(idPrestamo)).findFirst().orElse(null);
    }

    private Reserva encontrarReserva(String idReserva) {
        return reservas.stream().filter(r -> r.getIdReserva().equals(idReserva)).findFirst().orElse(null);
    }

    private Multa encontrarMulta(int idMulta) {
        return multas.stream().filter(multa -> multa.getIdMulta() == idMulta).findFirst().orElse(null);
    }

    private void limpiarFormulario(JTextField... campos) {
        for (JTextField campo : campos) {
            campo.setText("");
        }
    }

    private void actualizarPrestamosVencidos(JComboBox<Prestamo> comboBox) {
        comboBox.removeAllItems();
        Date hoy = new Date();
        
        for (Prestamo prestamo : prestamos) {
            if ("Activo".equals(prestamo.getEstado()) && 
                prestamo.getFechaDevolucionEsperada() != null &&
                hoy.after(prestamo.getFechaDevolucionEsperada())) {
                comboBox.addItem(prestamo);
            }
        }
    }

    private int calcularDiasRetrasoAutomatico(Prestamo prestamo) {
        Date hoy = new Date();
        if (prestamo.getFechaDevolucionEsperada() != null && 
            hoy.after(prestamo.getFechaDevolucionEsperada())) {
            long diff = hoy.getTime() - prestamo.getFechaDevolucionEsperada().getTime();
            return (int) (diff / (1000 * 60 * 60 * 24));
        }
        return 0;
    }

    private void actualizarTablaMultas(DefaultTableModel tableModel) {
        tableModel.setRowCount(0);
        multas = DatabaseManager.obtenerMultas();
        for (Multa multa : multas) {
            Usuario usuario = encontrarUsuario(multa.getIdUsuario());
            tableModel.addRow(new Object[]{
                multa.getIdMulta(),
                usuario != null ? usuario.getNombre() : "N/A",
                "$" + String.format("%.2f", multa.getMonto()),
                multa.getMotivo(),
                multa.getFechaGeneracion(),
                multa.getEstado()
            });
        }
    }

    private void mostrarDetalleMulta(Multa multa, JPanel parentPanel) {
        Usuario usuario = encontrarUsuario(multa.getIdUsuario());
        Prestamo prestamo = encontrarPrestamo(multa.getIdPrestamo());
        Libro libro = prestamo != null ? encontrarLibro(prestamo.getIdLibro()) : null;

        String mensaje = "Detalle de Multa\n\n" +
                        "ID Multa: " + multa.getIdMulta() + "\n" +
                        "Usuario: " + (usuario != null ? usuario.getNombre() : "N/A") + "\n" +
                        "Libro: " + (libro != null ? libro.getTitulo() : "N/A") + "\n" +
                        "Monto: $" + String.format("%.2f", multa.getMonto()) + "\n" +
                        "Motivo: " + multa.getMotivo() + "\n" +
                        "Estado: " + multa.getEstado() + "\n" +
                        "Fecha Generación: " + multa.getFechaGeneracion() + "\n" +
                        (multa.getFechaPago() != null ? 
                         "Fecha Pago: " + multa.getFechaPago() : "");

        JOptionPane.showMessageDialog(parentPanel, mensaje, "Detalle de Multa", JOptionPane.INFORMATION_MESSAGE);
    }

    private void guardarDatos() {
        
        System.out.println("Datos guardados en SQL Server");
    }
}