package gestion_colegio;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class Gestion_ColegioGUI extends JFrame {

    private final ColegioServicio servicio;
    
    private JPanel panelTarjetas;
    private CardLayout cardLayout;
    private JTextArea areaPantalla;
    private JTable tablaDatos;
    private DefaultTableModel modeloTabla;
    private JLabel lblTotalRegistros;

    private final Color COLOR_SIDEBAR = new Color(24, 24, 27);
    private final Color COLOR_MAIN = new Color(39, 39, 42);
    private final Color COLOR_ACCENT = new Color(37, 99, 235);
    private final Color COLOR_HOVER = new Color(63, 63, 70);
    private final Color COLOR_TEXT = new Color(228, 228, 231);
    private final Font FONT_UI = new Font("Segoe UI", Font.PLAIN, 14);
    private final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 15);

    public Gestion_ColegioGUI() {
        this.servicio = new ColegioServicio();
        configurarVentana();
        inicializarComponentes();
    }

    private void configurarVentana() {
        setTitle("ERP Escolar Pro");
        setSize(1150, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(COLOR_MAIN);
    }

    private void inicializarComponentes() {
        JPanel panelCabecera = new JPanel(new BorderLayout());
        panelCabecera.setBackground(COLOR_ACCENT);
        panelCabecera.setBorder(new EmptyBorder(15, 25, 15, 25));

        JLabel lblTitulo = new JLabel("ERP GESTIÓN ESCOLAR - SAN MARTÍN DE PORRES");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setForeground(Color.WHITE);
        panelCabecera.add(lblTitulo, BorderLayout.WEST);

        lblTotalRegistros = new JLabel("Usuarios Activos: 0");
        lblTotalRegistros.setFont(FONT_TITLE);
        lblTotalRegistros.setForeground(Color.WHITE);
        panelCabecera.add(lblTotalRegistros, BorderLayout.EAST);

        JPanel panelBotones = new JPanel(new GridLayout(12, 1, 0, 5));
        panelBotones.setBackground(COLOR_SIDEBAR);
        panelBotones.setPreferredSize(new Dimension(270, 0));
        panelBotones.setBorder(new EmptyBorder(20, 10, 20, 10));

        String[] etiquetas = {
            " Registrar Alumno", " Registrar Docente", " Registrar Auxiliar",
            " Registrar Subdirector", " Registrar Director", " Vista de Datos (Tabla)",
            " Buscar Perfil", " Consola de Eventos", " Eliminar Registro",
            " Estadísticas", "️ Configuración", " Cerrar Sesión"
        };

        JButton[] botones = new JButton[etiquetas.length];
        for (int i = 0; i < etiquetas.length; i++) {
            botones[i] = crearBoton(etiquetas[i]);
            panelBotones.add(botones[i]);
        }

      
        botones[0].addActionListener(e -> registrarPersonaVisual(1)); 
        botones[1].addActionListener(e -> registrarPersonaVisual(2)); 
        botones[2].addActionListener(e -> registrarPersonaVisual(3)); 
        botones[3].addActionListener(e -> registrarPersonaVisual(4)); 
        botones[4].addActionListener(e -> registrarPersonaVisual(5)); 
        
        botones[5].addActionListener(e -> mostrarVistaTabla());
        botones[6].addActionListener(e -> buscarPersonaVisual());
        botones[7].addActionListener(e -> mostrarVistaConsola());
        botones[8].addActionListener(e -> eliminarPersonaVisual());
        botones[11].addActionListener(e -> System.exit(0));

        cardLayout = new CardLayout();
        panelTarjetas = new JPanel(cardLayout);
        panelTarjetas.setBackground(COLOR_MAIN);
        panelTarjetas.setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel panelConsola = crearPanelConsola();
        JPanel panelTabla = crearPanelTabla();

        panelTarjetas.add(panelConsola, "CONSOLA");
        panelTarjetas.add(panelTabla, "TABLA");

        add(panelCabecera, BorderLayout.NORTH);
        add(panelBotones, BorderLayout.WEST);
        add(panelTarjetas, BorderLayout.CENTER);

        imprimir(">> Sistema Inicializado correctamente.");
        imprimir(">> Conexión local establecida.");
    }

    private JButton crearBoton(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(FONT_UI);
        btn.setBackground(COLOR_SIDEBAR);
        btn.setForeground(COLOR_TEXT);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setMargin(new Insets(0, 20, 0, 0));

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                btn.setBackground(COLOR_HOVER);
                btn.setForeground(Color.WHITE);
            }
            public void mouseExited(MouseEvent evt) {
                btn.setBackground(COLOR_SIDEBAR);
                btn.setForeground(COLOR_TEXT);
            }
        });
        return btn;
    }

    private JPanel crearPanelConsola() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COLOR_MAIN);

        areaPantalla = new JTextArea();
        areaPantalla.setEditable(false);
        areaPantalla.setFont(new Font("Consolas", Font.PLAIN, 15));
        areaPantalla.setBackground(new Color(24, 24, 27));
        areaPantalla.setForeground(new Color(134, 239, 172));
        areaPantalla.setMargin(new Insets(20, 20, 20, 20));

        JScrollPane scrollPane = new JScrollPane(areaPantalla);
        scrollPane.setBorder(new LineBorder(new Color(63, 63, 70), 1));
        scrollPane.getVerticalScrollBar().setBackground(COLOR_SIDEBAR);

        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COLOR_MAIN);

        String[] columnas = {"DNI", "Nombres y Apellidos", "Edad", "Rol / Cargo"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaDatos = new JTable(modeloTabla);
        tablaDatos.setBackground(COLOR_SIDEBAR);
        tablaDatos.setForeground(COLOR_TEXT);
        tablaDatos.setFont(FONT_UI);
        tablaDatos.setRowHeight(35);
        tablaDatos.setShowGrid(true);
        tablaDatos.setGridColor(COLOR_HOVER);
        tablaDatos.setSelectionBackground(COLOR_ACCENT);
        tablaDatos.setSelectionForeground(Color.WHITE);

        JTableHeader header = tablaDatos.getTableHeader();
        header.setBackground(COLOR_ACCENT);
        header.setForeground(Color.WHITE);
        header.setFont(FONT_TITLE);
        header.setPreferredSize(new Dimension(100, 40));

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        tablaDatos.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        tablaDatos.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);

        JScrollPane scrollTabla = new JScrollPane(tablaDatos);
        scrollTabla.setBorder(new LineBorder(new Color(63, 63, 70), 1));
        scrollTabla.getViewport().setBackground(COLOR_SIDEBAR);

        panel.add(scrollTabla, BorderLayout.CENTER);
        return panel;
    }

    private void actualizarMetricas() {
        int total = servicio.obtenerTodos().size();
        lblTotalRegistros.setText("Usuarios Activos: " + total);
    }

    private void mostrarVistaTabla() {
        modeloTabla.setRowCount(0);
        List<Persona> lista = servicio.obtenerTodos();
        for (Persona p : lista) {
            modeloTabla.addRow(new Object[]{
                p.getDni(),
                p.getNombreCompleto(),
                p.getEdad(),
                p.getClass().getSimpleName()
            });
        }
        cardLayout.show(panelTarjetas, "TABLA");
    }

    private void mostrarVistaConsola() {
        cardLayout.show(panelTarjetas, "CONSOLA");
    }

    private void registrarPersonaVisual(int tipo) {
        String titulo = tipo == 1 ? "Matricular Alumno" : "Contratar Docente";
        String[] campos = tipo == 1 
            ? new String[]{"DNI", "Nombres", "Apellidos", "Edad", "Dirección", "Teléfono", "Código", "Grado", "Sección"}
            : new String[]{"DNI", "Nombres", "Apellidos", "Edad", "Dirección", "Teléfono", "Especialidad", "Curso"};

        String[] resultados = mostrarFormulario(titulo, campos);

        if (resultados != null) {
            try {
                int edad = Integer.parseInt(resultados[3]);
                Persona p;
                if (tipo == 1) {
                    p = new Alumno(resultados[0], resultados[1], resultados[2], edad, resultados[4], resultados[5], resultados[6], resultados[7], resultados[8]);
                } else {
                    p = new Docente(resultados[0], resultados[1], resultados[2], edad, resultados[4], resultados[5], resultados[6], resultados[7]);
                }
                servicio.agregarPersona(p);
                actualizarMetricas();
                imprimir(">> [NUEVO INGRESO] " + p.getClass().getSimpleName() + " -> " + resultados[1] + " " + resultados[2]);
                mostrarVistaConsola();
            } catch (Exception ex) {
                mostrarError("Dato inválido: " + ex.getMessage());
            }
        }
    }

    private String[] mostrarFormulario(String titulo, String[] etiquetas) {
        JDialog dialog = new JDialog(this, titulo, true);
        dialog.getContentPane().setBackground(COLOR_MAIN);
        dialog.setLayout(new BorderLayout());

        JPanel panelDatos = new JPanel(new GridLayout(etiquetas.length, 2, 15, 15));
        panelDatos.setBackground(COLOR_MAIN);
        panelDatos.setBorder(new EmptyBorder(30, 30, 30, 30));

        JTextField[] txtCampos = new JTextField[etiquetas.length];

        for (int i = 0; i < etiquetas.length; i++) {
            JLabel lbl = new JLabel(etiquetas[i] + ":");
            lbl.setForeground(COLOR_TEXT);
            lbl.setFont(FONT_TITLE);
            
            txtCampos[i] = new JTextField();
            txtCampos[i].setBackground(COLOR_SIDEBAR);
            txtCampos[i].setForeground(Color.WHITE);
            txtCampos[i].setCaretColor(Color.WHITE);
            txtCampos[i].setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(COLOR_HOVER, 1),
                new EmptyBorder(5, 10, 5, 10)
            ));
            txtCampos[i].setFont(FONT_UI);

            panelDatos.add(lbl);
            panelDatos.add(txtCampos[i]);
        }

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 15));
        panelBotones.setBackground(COLOR_MAIN);

        JButton btnGuardar = new JButton("Confirmar");
        btnGuardar.setBackground(COLOR_ACCENT);
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);
        btnGuardar.setBorderPainted(false);
        btnGuardar.setPreferredSize(new Dimension(120, 40));
        btnGuardar.setFont(FONT_TITLE);

        String[] resultados = new String[etiquetas.length];
        final boolean[] guardado = {false};

        btnGuardar.addActionListener(e -> {
            for (int i = 0; i < etiquetas.length; i++) {
                resultados[i] = txtCampos[i].getText().trim();
                if (resultados[i].isEmpty()) {
                    mostrarError("Falta completar: " + etiquetas[i]);
                    return;
                }
            }
            guardado[0] = true;
            dialog.dispose();
        });

        panelBotones.add(btnGuardar);

        dialog.add(panelDatos, BorderLayout.CENTER);
        dialog.add(panelBotones, BorderLayout.SOUTH);
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);

        return guardado[0] ? resultados : null;
    }

    private void buscarPersonaVisual() {
        String dni = JOptionPane.showInputDialog(this, "Ingrese DNI a buscar:");
        if (dni != null && !dni.isEmpty()) {
            Persona p = servicio.buscarPorDni(dni.trim());
            mostrarVistaConsola();
            if (p != null) {
                imprimir("\n>> RESULTADO DE BÚSQUEDA:");
                imprimir("   [DNI]    " + p.getDni());
                imprimir("   [Nombre] " + p.getNombreCompleto());
                imprimir("   [Perfil] " + p.getClass().getSimpleName());
            } else {
                imprimir("\n>> 404: DNI no encontrado en la base de datos.");
            }
        }
    }

    private void eliminarPersonaVisual() {
        String dni = JOptionPane.showInputDialog(this, "Ingrese DNI a dar de baja:");
        if (dni != null && !dni.isEmpty()) {
            if (servicio.eliminarPorDni(dni.trim())) {
                actualizarMetricas();
                imprimir("\n>> [BAJA] Registro DNI " + dni + " eliminado permanentemente.");
                if (tablaDatos.isShowing()) mostrarVistaTabla();
            } else {
                mostrarError("El DNI no existe.");
            }
        }
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Alerta del Sistema", JOptionPane.WARNING_MESSAGE);
    }

    private void imprimir(String texto) {
        areaPantalla.append(texto + "\n");
        areaPantalla.setCaretPosition(areaPantalla.getDocument().getLength());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Gestion_ColegioGUI().setVisible(true));
    }
}