package cl.fernando.evaluacion3.vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ArmaVista extends JFrame {


    private JTextField txtNombre;
    private JTextField txtPrecision;
    private JButton btnGuardar;
    private JButton btnLimpiar;
    private JButton btnVerTodos;
    private JButton btnLimpiarListado;
    private JTable tblArmas;
    private DefaultTableModel tableModel;

    public ArmaVista() {
        setTitle("Administración de Armas - DSY1102");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLayout(new BorderLayout(10, 10));

        initComponents();
        addComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        // Formulario
        txtNombre = new JTextField(25);
        txtPrecision = new JTextField(25);

        // Botones de Acción
        btnGuardar = new JButton("Guardar Arma");
        btnLimpiar = new JButton("Limpiar Campos");
        btnVerTodos = new JButton("Ver Todos los Registros");
        btnLimpiarListado = new JButton("Limpiar Listado");


        String[] columnNames = {"ID", "Nombre", "Precisión"};

        tableModel = new DefaultTableModel(columnNames, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblArmas = new JTable(tableModel);
    }

    private void addComponents() {

        JPanel panelInput = new JPanel(new GridBagLayout());
        panelInput.setBorder(BorderFactory.createTitledBorder("Registro de Nueva Arma"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;


        gbc.gridx = 0; gbc.gridy = 0; panelInput.add(new JLabel("Nombre del Arma:"), gbc);
        gbc.gridx = 1; panelInput.add(txtNombre, gbc);


        gbc.gridx = 0; gbc.gridy = 1; panelInput.add(new JLabel("Precisión (0.00 a 1.00):"), gbc);
        gbc.gridx = 1; panelInput.add(txtPrecision, gbc);


        JPanel panelBotonesFormulario = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 10));
        panelBotonesFormulario.add(btnGuardar);
        panelBotonesFormulario.add(btnLimpiar);


        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        panelInput.add(panelBotonesFormulario, gbc);

        add(panelInput, BorderLayout.NORTH);


        JPanel panelListado = new JPanel(new BorderLayout());

        panelListado.setBorder(BorderFactory.createTitledBorder("Listado de Armas Registradas (Nuevos Ingresos)"));


        JPanel panelBotonesListado = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        panelBotonesListado.add(btnLimpiarListado);
        panelBotonesListado.add(btnVerTodos);

        panelListado.add(panelBotonesListado, BorderLayout.NORTH);
        panelListado.add(new JScrollPane(tblArmas), BorderLayout.CENTER);

        add(panelListado, BorderLayout.CENTER);
    }


    public JTextField getTxtNombre() { return txtNombre; }
    public JTextField getTxtPrecision() { return txtPrecision; }
    public JButton getBtnGuardar() { return btnGuardar; }
    public JButton getBtnLimpiar() { return btnLimpiar; }
    public JButton getBtnVerTodos() { return btnVerTodos; }
    public JButton getBtnLimpiarListado() { return btnLimpiarListado; }
    public DefaultTableModel getTableModel() { return tableModel; }


    public void limpiarCampos() {
        txtNombre.setText("");
        txtPrecision.setText("");
        txtNombre.requestFocus();
    }
}