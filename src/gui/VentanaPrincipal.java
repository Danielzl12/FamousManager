package gui;

import modelo.CantanteFamoso;
import modelo.GestionCantantes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.Iterator;
import java.util.List;

public class VentanaPrincipal extends JFrame {

    // colores del tema
    private static final Color COLOR_FONDO        = new Color(245, 245, 250);
    private static final Color COLOR_HEADER        = new Color(48, 63, 159);
    private static final Color COLOR_HEADER_TEXTO  = Color.WHITE;
    private static final Color COLOR_BOTON_PRIMARIO = new Color(48, 63, 159);
    private static final Color COLOR_BOTON_PELIGRO  = new Color(198, 40, 40);
    private static final Color COLOR_BOTON_EXITO    = new Color(27, 94, 32);
    private static final Color COLOR_BOTON_INFO     = new Color(1, 87, 155);
    private static final Color COLOR_BOTON_NEUTRO   = new Color(69, 90, 100);
    private static final Color COLOR_FILA_PAR       = new Color(232, 234, 246);
    private static final Color COLOR_FILA_IMPAR     = Color.WHITE;
    private static final Font  FUENTE_TITULO        = new Font("Segoe UI", Font.BOLD, 22);
    private static final Font  FUENTE_SUBTITULO     = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font  FUENTE_BOTON         = new Font("Segoe UI", Font.BOLD, 12);
    private static final Font  FUENTE_TABLA         = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font  FUENTE_HEADER_TABLA  = new Font("Segoe UI", Font.BOLD, 13);

    private GestionCantantes gestion;
    private JTable tablaCantantes;
    private DefaultTableModel modeloTabla;
    private JLabel labelEstado;

    public VentanaPrincipal() {
        gestion = new GestionCantantes();
        construirVentana();
        actualizarTablaConIterador(gestion.obtenerIterador());
        mostrarEstado("Sistema listo. " + gestion.getListaCantantes().size() + " cantantes cargados.");
    }

    private void construirVentana() {
        setTitle("Gestión de Cantantes Famosos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(COLOR_FONDO);

        add(construirPanelHeader(), BorderLayout.NORTH);
        add(construirPanelCentral(), BorderLayout.CENTER);
        add(construirPanelSur(), BorderLayout.SOUTH);

        setSize(860, 540);
        setLocationRelativeTo(null);
    }

    // panel superior con titulo y subtitulo
    private JPanel construirPanelHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COLOR_HEADER);
        panel.setBorder(new EmptyBorder(18, 25, 18, 25));

        JLabel titulo = new JLabel("Cantantes Famosos");
        titulo.setFont(FUENTE_TITULO);
        titulo.setForeground(COLOR_HEADER_TEXTO);

        JLabel subtitulo = new JLabel("Gestión de artistas y sus discos más vendidos");
        subtitulo.setFont(FUENTE_SUBTITULO);
        subtitulo.setForeground(new Color(197, 202, 233));

        JPanel textos = new JPanel(new GridLayout(2, 1, 0, 4));
        textos.setOpaque(false);
        textos.add(titulo);
        textos.add(subtitulo);
        panel.add(textos, BorderLayout.WEST);

        return panel;
    }

    // panel central con la tabla
    private JPanel construirPanelCentral() {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setBackground(COLOR_FONDO);
        panel.setBorder(new EmptyBorder(15, 20, 5, 20));

        String[] columnas = {"Nombre del Cantante", "Disco con más Ventas", "Total de Ventas"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int col) { return false; }
        };

        tablaCantantes = new JTable(modeloTabla);
        tablaCantantes.setFont(FUENTE_TABLA);
        tablaCantantes.setRowHeight(32);
        tablaCantantes.setShowGrid(false);
        tablaCantantes.setIntercellSpacing(new Dimension(0, 0));
        tablaCantantes.setSelectionBackground(new Color(159, 168, 218));
        tablaCantantes.setSelectionForeground(Color.WHITE);
        tablaCantantes.setFocusable(false);
        tablaCantantes.getTableHeader().setReorderingAllowed(false);

        // encabezado de la tabla
        JTableHeader header = tablaCantantes.getTableHeader();
        header.setFont(FUENTE_HEADER_TABLA);
        header.setBackground(COLOR_HEADER);
        header.setForeground(COLOR_HEADER_TEXTO);
        header.setPreferredSize(new Dimension(0, 38));
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(SwingConstants.LEFT);

        // filas alternadas de color
        tablaCantantes.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int fila, int col) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, fila, col);
                setBorder(new EmptyBorder(0, 10, 0, 10));
                if (!isSelected) {
                    setBackground(fila % 2 == 0 ? COLOR_FILA_PAR : COLOR_FILA_IMPAR);
                    setForeground(new Color(33, 33, 33));
                }
                return this;
            }
        });

        // ancho de columnas
        tablaCantantes.getColumnModel().getColumn(0).setPreferredWidth(250);
        tablaCantantes.getColumnModel().getColumn(1).setPreferredWidth(310);
        tablaCantantes.getColumnModel().getColumn(2).setPreferredWidth(150);

        JScrollPane scroll = new JScrollPane(tablaCantantes);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(197, 202, 233), 1));
        scroll.setBackground(COLOR_FONDO);

        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    // panel inferior con botones y barra de estado
    private JPanel construirPanelSur() {
        JPanel panel = new JPanel(new BorderLayout(0, 6));
        panel.setBackground(COLOR_FONDO);
        panel.setBorder(new EmptyBorder(5, 20, 15, 20));

        // fila de botones
        JPanel filaBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        filaBotones.setBackground(COLOR_FONDO);

        JButton btnAgregar    = crearBoton("+ Agregar",          COLOR_BOTON_PRIMARIO);
        JButton btnEliminar   = crearBoton("✕ Eliminar (F)",     COLOR_BOTON_PELIGRO);
        JButton btnModificar  = crearBoton("✎ Modificar (G)",    COLOR_BOTON_NEUTRO);
        JButton btnMayor      = crearBoton("↓ Mayor → Menor (H)",COLOR_BOTON_INFO);
        JButton btnMenor      = crearBoton("↑ Menor → Mayor (I)",COLOR_BOTON_INFO);
        JButton btnBusqueda   = crearBoton("⌕ Búsqueda binaria", COLOR_BOTON_EXITO);
        JButton btnRestablecer= crearBoton("↺ Restablecer",      new Color(97, 97, 97));

        filaBotones.add(btnAgregar);
        filaBotones.add(btnEliminar);
        filaBotones.add(btnModificar);
        filaBotones.add(btnMayor);
        filaBotones.add(btnMenor);
        filaBotones.add(btnBusqueda);
        filaBotones.add(btnRestablecer);

        // barra de estado
        labelEstado = new JLabel(" ");
        labelEstado.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        labelEstado.setForeground(new Color(90, 90, 90));
        labelEstado.setBorder(new EmptyBorder(4, 2, 0, 0));

        panel.add(filaBotones, BorderLayout.CENTER);
        panel.add(labelEstado, BorderLayout.SOUTH);

        // acciones
        btnAgregar.addActionListener(e -> accionAgregar());
        btnEliminar.addActionListener(e -> accionEliminar());
        btnModificar.addActionListener(e -> accionModificar());
        btnMayor.addActionListener(e -> accionMostrarOrdenado(true));
        btnMenor.addActionListener(e -> accionMostrarOrdenado(false));
        btnBusqueda.addActionListener(e -> accionBusquedaBinaria());
        btnRestablecer.addActionListener(e -> {
            actualizarTablaConIterador(gestion.obtenerIterador());
            mostrarEstado("Orden original restablecido.");
        });

        return panel;
    }

    // crea un boton con estilo uniforme
    private JButton crearBoton(String texto, Color colorFondo) {
        JButton btn = new JButton(texto);
        btn.setFont(FUENTE_BOTON);
        btn.setBackground(colorFondo);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(160, 36));
        btn.setOpaque(true);

        // efecto hover: aclara el boton al pasar el mouse
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(colorFondo.brighter());
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(colorFondo);
            }
        });

        return btn;
    }

    // construye el panel de formulario con estilo para los JOptionPane
    private JPanel construirFormulario(String[] etiquetas, JTextField[] campos) {
        JPanel panel = new JPanel(new GridLayout(etiquetas.length, 2, 8, 8));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        for (int i = 0; i < etiquetas.length; i++) {
            JLabel lbl = new JLabel(etiquetas[i]);
            lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            campos[i].setFont(new Font("Segoe UI", Font.PLAIN, 13));
            campos[i].setPreferredSize(new Dimension(220, 28));
            panel.add(lbl);
            panel.add(campos[i]);
        }
        return panel;
    }

    private void actualizarTablaConIterador(Iterator<CantanteFamoso> it) {
        modeloTabla.setRowCount(0);
        while (it.hasNext()) {
            CantanteFamoso c = it.next();
            modeloTabla.addRow(new Object[]{
                c.getNombre(),
                c.getDiscoConMasVentas(),
                c.getTotalDeVentas()
            });
        }
    }

    private void mostrarEstado(String mensaje) {
        labelEstado.setText(mensaje);
    }

    private void accionAgregar() {
        JTextField campoNombre = new JTextField();
        JTextField campoDisco  = new JTextField();
        JTextField campoVentas = new JTextField();

        JPanel form = construirFormulario(
            new String[]{"Nombre del cantante:", "Disco con más ventas:", "Total de ventas:"},
            new JTextField[]{campoNombre, campoDisco, campoVentas}
        );

        int opcion = JOptionPane.showConfirmDialog(this, form,
            "Agregar cantante", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (opcion != JOptionPane.OK_OPTION) return;

        String nombre = campoNombre.getText().trim();
        String disco  = campoDisco.getText().trim();

        if (nombre.isEmpty() || disco.isEmpty() || campoVentas.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int ventas = Integer.parseInt(campoVentas.getText().trim());
            gestion.agregarCantante(new CantanteFamoso(nombre, disco, ventas));
            actualizarTablaConIterador(gestion.obtenerIterador());
            mostrarEstado("Cantante \"" + nombre + "\" agregado correctamente.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El total de ventas debe ser un número entero.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void accionEliminar() {
        int fila = tablaCantantes.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un cantante de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String nombre = (String) modeloTabla.getValueAt(fila, 0);
        int confirmar = JOptionPane.showConfirmDialog(this,
            "¿Eliminar a \"" + nombre + "\"?",
            "Confirmar eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (confirmar == JOptionPane.YES_OPTION) {
            gestion.eliminarCantante(nombre);
            actualizarTablaConIterador(gestion.obtenerIterador());
            mostrarEstado("Cantante \"" + nombre + "\" eliminado.");
        }
    }

    private void accionModificar() {
        int fila = tablaCantantes.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un cantante de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String nombreActual = (String) modeloTabla.getValueAt(fila, 0);
        String discoActual  = (String) modeloTabla.getValueAt(fila, 1);
        int ventasActuales  = (int)    modeloTabla.getValueAt(fila, 2);

        JTextField campoNombre = new JTextField(nombreActual);
        JTextField campoDisco  = new JTextField(discoActual);
        JTextField campoVentas = new JTextField(String.valueOf(ventasActuales));

        JPanel form = construirFormulario(
            new String[]{"Nombre del cantante:", "Disco con más ventas:", "Total de ventas:"},
            new JTextField[]{campoNombre, campoDisco, campoVentas}
        );

        int opcion = JOptionPane.showConfirmDialog(this, form,
            "Modificar cantante", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (opcion != JOptionPane.OK_OPTION) return;

        String nuevoNombre = campoNombre.getText().trim();
        String nuevoDisco  = campoDisco.getText().trim();

        if (nuevoNombre.isEmpty() || nuevoDisco.isEmpty() || campoVentas.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int nuevasVentas = Integer.parseInt(campoVentas.getText().trim());
            boolean ok = gestion.modificarCantante(nombreActual, nuevoNombre, nuevoDisco, nuevasVentas);
            if (ok) {
                actualizarTablaConIterador(gestion.obtenerIterador());
                mostrarEstado("Cantante modificado correctamente.");
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró el cantante.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El total de ventas debe ser un número entero.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void accionMostrarOrdenado(boolean mayorAMenor) {
        List<CantanteFamoso> listaOrdenada = mayorAMenor
            ? gestion.obtenerListaMayorAMenor()
            : gestion.obtenerListaMenorAMayor();
        actualizarTablaConIterador(listaOrdenada.iterator());
        mostrarEstado(mayorAMenor
            ? "Mostrando de mayor a menor ventas. Presiona '↺ Restablecer' para volver."
            : "Mostrando de menor a mayor ventas. Presiona '↺ Restablecer' para volver.");
    }

    private void accionBusquedaBinaria() {
        String entrada = JOptionPane.showInputDialog(this,
            "Ingresa el total de ventas a buscar:", "Búsqueda binaria", JOptionPane.PLAIN_MESSAGE);
        if (entrada == null || entrada.trim().isEmpty()) return;

        try {
            int ventas = Integer.parseInt(entrada.trim());
            List<CantanteFamoso> encontrados = gestion.busquedaBinariaPorVentas(ventas);

            if (encontrados.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "No se encontró ningún cantante con " + ventas + " ventas.",
                    "Sin resultados", JOptionPane.INFORMATION_MESSAGE);
                mostrarEstado("Búsqueda: ningún resultado para " + ventas + " ventas.");
            } else {
                StringBuilder sb = new StringBuilder();
                for (CantanteFamoso c : encontrados) {
                    sb.append("  • ").append(c.getNombre())
                      .append("  —  ").append(c.getDiscoConMasVentas()).append("\n");
                }
                JOptionPane.showMessageDialog(this,
                    "Cantantes con " + ventas + " ventas:\n\n" + sb,
                    "Resultado búsqueda binaria", JOptionPane.INFORMATION_MESSAGE);
                mostrarEstado("Búsqueda completada: " + encontrados.size() + " resultado(s) encontrado(s).");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingresa un número entero válido.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}