package org.example.vista;

import org.example.controlador.IncidenciaController;
import org.example.modelo.Incidencia;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FrmIncidencia extends JFrame {

    private JTextField txtId, txtAula, txtFecha, txtBuscar;
    private JTextArea txtDescripcion;
    private JComboBox<String> cbTipo, cbEstado;

    private JTable tabla;
    private DefaultTableModel modelo;

    IncidenciaController controller = new IncidenciaController();

    public FrmIncidencia() {
        setTitle("Gestión de Incidencias Técnicas");
        setSize(850, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        panelFormulario();
        panelTabla();
        listar();
    }

    // ================================
    // PANEL SUPERIOR (FORMULARIO)
    // ================================
    private void panelFormulario() {
        JPanel pnl = new JPanel();
        pnl.setLayout(new GridLayout(7, 2, 10, 10));
        pnl.setBorder(BorderFactory.createTitledBorder("Datos de la incidencia"));

        txtId = new JTextField();
        txtId.setEnabled(false);

        cbTipo = new JComboBox<>(new String[]{"PC", "Proyector", "Conectividad", "Impresora", "Otro"});
        txtAula = new JTextField();
        txtFecha = new JTextField();
        cbEstado = new JComboBox<>(new String[]{"Pendiente", "Procesando", "Resuelto"});

        txtDescripcion = new JTextArea(3, 20);
        JScrollPane scroll = new JScrollPane(txtDescripcion);

        pnl.add(new JLabel("ID:"));
        pnl.add(txtId);

        pnl.add(new JLabel("Tipo:"));
        pnl.add(cbTipo);

        pnl.add(new JLabel("Aula:"));
        pnl.add(txtAula);

        pnl.add(new JLabel("Fecha (YYYY-MM-DD):"));
        pnl.add(txtFecha);

        pnl.add(new JLabel("Estado:"));
        pnl.add(cbEstado);

        pnl.add(new JLabel("Descripción:"));
        pnl.add(scroll);

        JPanel pnlBotones = new JPanel(new FlowLayout());

        JButton btnRegistrar = new JButton("Registrar");
        JButton btnModificar = new JButton("Modificar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");

        btnRegistrar.addActionListener(e -> registrar());
        btnModificar.addActionListener(e -> modificar());
        btnEliminar.addActionListener(e -> eliminar());
        btnLimpiar.addActionListener(e -> limpiar());

        pnlBotones.add(btnRegistrar);
        pnlBotones.add(btnModificar);
        pnlBotones.add(btnEliminar);
        pnlBotones.add(btnLimpiar);

        JPanel contenedor = new JPanel(new BorderLayout());
        contenedor.add(pnl, BorderLayout.CENTER);
        contenedor.add(pnlBotones, BorderLayout.SOUTH);

        add(contenedor, BorderLayout.NORTH);
    }

    // ================================
    // PANEL INFERIOR (TABLA + BUSCAR)
    // ================================
    private void panelTabla() {
        JPanel pnl = new JPanel(new BorderLayout());

        txtBuscar = new JTextField();
        JButton btnBuscar = new JButton("Buscar");

        btnBuscar.addActionListener(e -> buscar());

        JPanel pnlBuscar = new JPanel(new BorderLayout());
        pnlBuscar.add(new JLabel("Buscar (Tipo / Aula / Estado): "), BorderLayout.WEST);
        pnlBuscar.add(txtBuscar, BorderLayout.CENTER);
        pnlBuscar.add(btnBuscar, BorderLayout.EAST);

        modelo = new DefaultTableModel(
                new String[]{"ID", "Tipo", "Aula", "Fecha", "Estado", "Descripción"}, 0
        );

        tabla = new JTable(modelo);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getSelectionModel().addListSelectionListener(e -> cargarDatos());

        JScrollPane scroll = new JScrollPane(tabla);

        pnl.add(pnlBuscar, BorderLayout.NORTH);
        pnl.add(scroll, BorderLayout.CENTER);

        add(pnl, BorderLayout.CENTER);
    }

    // ================================
    // LISTAR DATOS
    // ================================
    private void listar() {
        modelo.setRowCount(0);

        List<Incidencia> lista = controller.listar();

        for (Incidencia i : lista) {
            modelo.addRow(new Object[]{
                    i.getId(),
                    i.getTipo(),
                    i.getAula(),
                    i.getFecha(),
                    i.getEstado(),
                    i.getDescripcion()
            });
        }
    }

    // ================================
    // REGISTRAR
    // ================================
    private void registrar() {

        if (validarCampos()) return;

        Incidencia i = new Incidencia(
                cbTipo.getSelectedItem().toString(),
                txtAula.getText(),
                txtFecha.getText(),
                cbEstado.getSelectedItem().toString(),
                txtDescripcion.getText()
        );

        if (controller.agregar(i)) {
            JOptionPane.showMessageDialog(this, "Incidencia registrada");
            listar();
            limpiar();
        }
    }

    // ================================
    // MODIFICAR
    // ================================
    private void modificar() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un registro");
            return;
        }

        if (validarCampos()) return;

        Incidencia i = new Incidencia(
                Integer.parseInt(txtId.getText()),
                cbTipo.getSelectedItem().toString(),
                txtAula.getText(),
                txtFecha.getText(),
                cbEstado.getSelectedItem().toString(),
                txtDescripcion.getText()
        );

        if (controller.actualizar(i)) {
            JOptionPane.showMessageDialog(this, "Incidencia modificada");
            listar();
            limpiar();
        }
    }

    // ================================
    // ELIMINAR
    // ================================
    private void eliminar() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un registro");
            return;
        }

        int id = Integer.parseInt(txtId.getText());

        if (controller.eliminar(id)) {
            JOptionPane.showMessageDialog(this, "Incidencia eliminada");
            listar();
            limpiar();
        }
    }

    // ================================
    // BUSCAR
    // ================================
    private void buscar() {
        modelo.setRowCount(0);

        List<Incidencia> lista = controller.buscar(txtBuscar.getText());

        for (Incidencia i : lista) {
            modelo.addRow(new Object[]{
                    i.getId(),
                    i.getTipo(),
                    i.getAula(),
                    i.getFecha(),
                    i.getEstado(),
                    i.getDescripcion()
            });
        }
    }

    // ================================
    // CARGAR DATOS AL FORMULARIO
    // ================================
    private void cargarDatos() {
        int fila = tabla.getSelectedRow();

        if (fila == -1) return;

        txtId.setText(tabla.getValueAt(fila, 0).toString());
        cbTipo.setSelectedItem(tabla.getValueAt(fila, 1));
        txtAula.setText(tabla.getValueAt(fila, 2).toString());
        txtFecha.setText(tabla.getValueAt(fila, 3).toString());
        cbEstado.setSelectedItem(tabla.getValueAt(fila, 4));
        txtDescripcion.setText(tabla.getValueAt(fila, 5).toString());
    }

    // ================================
    // LIMPIAR FORMULARIO
    // ================================
    private void limpiar() {
        txtId.setText("");
        txtAula.setText("");
        txtFecha.setText("");
        txtDescripcion.setText("");
        txtBuscar.setText("");
        cbTipo.setSelectedIndex(0);
        cbEstado.setSelectedIndex(0);
        tabla.clearSelection();
    }

    // ================================
    // VALIDACIÓN
    // ================================
    private boolean validarCampos() {
        if (txtAula.getText().isEmpty() || txtFecha.getText().isEmpty() || txtDescripcion.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos");
            return true;
        }
        return false;
    }
}