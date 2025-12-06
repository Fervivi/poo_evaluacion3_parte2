package cl.fernando.evaluacion3.vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ListadoCompletoVista extends JDialog {

    private JTable tblCompleto;
    private JButton btnEliminar;


    public ListadoCompletoVista(JFrame parent, DefaultTableModel model) {

        super(parent, "Todos los Registros de la BD", true);


        tblCompleto = new JTable(model);
        btnEliminar = new JButton("Eliminar Registro Seleccionado");


        setLayout(new BorderLayout());


        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBotones.add(btnEliminar);


        add(panelBotones, BorderLayout.NORTH);
        add(new JScrollPane(tblCompleto), BorderLayout.CENTER);


        setSize(700, 500);
        setLocationRelativeTo(parent);
    }


    public JTable getTblCompleto() {
        return tblCompleto;
    }


    public JButton getBtnEliminar() {
        return btnEliminar;
    }
}