package ui;

import data.GestorEntidades;
import model.GuiaTuristico;
import model.Vehiculo;
import model.ColaboradorExterno;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Interfaz Gráfica de Usuario (GUI) construida con Swing (JFrame / JOptionPane).
 * Permite ingresar nuevos registros y visualizar el listado polimórfico.
 */
public class VentanaPrincipal extends JFrame {
    private GestorEntidades gestor;
    private JTextArea areaSalida;

    public VentanaPrincipal() {
        gestor = new GestorEntidades();
        cargarDatosSemilla();
        initUI();
    }

    private void cargarDatosSemilla() {
        gestor.agregarEntidad(new GuiaTuristico("G-101", "Carlos Mendoza", "Español/Inglés", "SER-5491"));
        gestor.agregarEntidad(new Vehiculo("V-201", "Sprinter Mercedes Benz", "KKL-882", 19));
        gestor.agregarEntidad(new ColaboradorExterno("C-301", "Lodge Todos Los Santos", "Lodge & Hotel Spa", "Hospedaje de lujo"));
    }

    private void initUI() {
        setTitle("Llanquihue Tour - Sistema de Gestión de Recursos (GUI)");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel Principal
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Título Superior
        JLabel lblTitulo = new JLabel("LLANQUIHUE TOUR - GESTIÓN INTEGRAL DE RECURSOS", JLabel.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setForeground(new Color(0, 102, 153));
        panelPrincipal.add(lblTitulo, BorderLayout.NORTH);

        // Área Central: Salida de texto
        areaSalida = new JTextArea();
        areaSalida.setEditable(false);
        areaSalida.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(areaSalida);
        panelPrincipal.add(scroll, BorderLayout.CENTER);

        // Panel Inferior: Botones de Acción
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton btnGuia = new JButton("+ Registrar Guía");
        JButton btnVehiculo = new JButton("+ Registrar Vehículo");
        JButton btnColaborador = new JButton("+ Registrar Colaborador");
        JButton btnReporte = new JButton("Ver Reporte (instanceof)");

        // Estilos de botones
        btnGuia.setBackground(new Color(230, 245, 255));
        btnVehiculo.setBackground(new Color(230, 255, 230));
        btnColaborador.setBackground(new Color(255, 245, 230));
        btnReporte.setBackground(new Color(0, 102, 153));
        btnReporte.setForeground(Color.WHITE);
        btnReporte.setFont(new Font("Segoe UI", Font.BOLD, 12));

        panelBotones.add(btnGuia);
        panelBotones.add(btnVehiculo);
        panelBotones.add(btnColaborador);
        panelBotones.add(btnReporte);

        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        // Eventos
        btnGuia.addActionListener(e -> registrarGuia());
        btnVehiculo.addActionListener(e -> registrarVehiculo());
        btnColaborador.addActionListener(e -> registrarColaborador());
        btnReporte.addActionListener(e -> actualizarReporte());

        add(panelPrincipal);

        // Mostrar reporte inicial
        actualizarReporte();
    }

    private void registrarGuia() {
        try {
            String id = JOptionPane.showInputDialog(this, "Ingrese ID del Guía (ej: G-102):", "Nuevo Guía Turístico", JOptionPane.QUESTION_MESSAGE);
            if (id == null || id.isEmpty()) return;

            String nombre = JOptionPane.showInputDialog(this, "Ingrese Nombre Completo:", "Nuevo Guía Turístico", JOptionPane.QUESTION_MESSAGE);
            if (nombre == null || nombre.isEmpty()) return;

            String idioma = JOptionPane.showInputDialog(this, "Ingrese Idioma Principal:", "Nuevo Guía Turístico", JOptionPane.QUESTION_MESSAGE);
            String credencial = JOptionPane.showInputDialog(this, "Ingrese Código Credencial SERNATUR:", "Nuevo Guía Turístico", JOptionPane.QUESTION_MESSAGE);

            GuiaTuristico nuevoGuia = new GuiaTuristico(id, nombre, idioma, credencial);
            gestor.agregarEntidad(nuevoGuia);
            JOptionPane.showMessageDialog(this, "¡Guía Turístico registrado exitosamente!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            actualizarReporte();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al registrar guía: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void registrarVehiculo() {
        try {
            String id = JOptionPane.showInputDialog(this, "Ingrese ID del Vehículo (ej: V-202):", "Nuevo Vehículo", JOptionPane.QUESTION_MESSAGE);
            if (id == null || id.isEmpty()) return;

            String nombre = JOptionPane.showInputDialog(this, "Ingrese Modelo / Descripción:", "Nuevo Vehículo", JOptionPane.QUESTION_MESSAGE);
            if (nombre == null || nombre.isEmpty()) return;

            String patente = JOptionPane.showInputDialog(this, "Ingrese Patente:", "Nuevo Vehículo", JOptionPane.QUESTION_MESSAGE);
            String capStr = JOptionPane.showInputDialog(this, "Ingrese Capacidad de Pasajeros:", "Nuevo Vehículo", JOptionPane.QUESTION_MESSAGE);
            int capacidad = Integer.parseInt(capStr);

            Vehiculo nuevoVehiculo = new Vehiculo(id, nombre, patente, capacidad);
            gestor.agregarEntidad(nuevoVehiculo);
            JOptionPane.showMessageDialog(this, "¡Vehículo registrado exitosamente!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            actualizarReporte();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al registrar vehículo: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void registrarColaborador() {
        try {
            String id = JOptionPane.showInputDialog(this, "Ingrese ID del Colaborador (ej: C-302):", "Nuevo Colaborador Externo", JOptionPane.QUESTION_MESSAGE);
            if (id == null || id.isEmpty()) return;

            String nombre = JOptionPane.showInputDialog(this, "Ingrese Nombre / Contacto:", "Nuevo Colaborador Externo", JOptionPane.QUESTION_MESSAGE);
            if (nombre == null || nombre.isEmpty()) return;

            String empresa = JOptionPane.showInputDialog(this, "Ingrese Nombre Empresa Proveedora:", "Nuevo Colaborador Externo", JOptionPane.QUESTION_MESSAGE);
            String servicio = JOptionPane.showInputDialog(this, "Ingrese Servicio Prestado:", "Nuevo Colaborador Externo", JOptionPane.QUESTION_MESSAGE);

            ColaboradorExterno nuevoColaborador = new ColaboradorExterno(id, nombre, empresa, servicio);
            gestor.agregarEntidad(nuevoColaborador);
            JOptionPane.showMessageDialog(this, "¡Colaborador Externo registrado exitosamente!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            actualizarReporte();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al registrar colaborador: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizarReporte() {
        areaSalida.setText(gestor.generarReporteDetallado());
    }
}
