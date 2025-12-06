package cl.fernando.evaluacion3.controlador;

import cl.fernando.evaluacion3.modelo.Arma;
import cl.fernando.evaluacion3.modelo.ArmaDAO;
import cl.fernando.evaluacion3.vista.ArmaVista;
import cl.fernando.evaluacion3.vista.ListadoCompletoVista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ArmaControlador implements ActionListener {

    private final ArmaVista vista;
    private final ArmaDAO dao;

    public ArmaControlador(ArmaVista vista) {
        this.vista = vista;
        this.dao = new ArmaDAO();

        this.vista.getBtnGuardar().addActionListener(this);
        this.vista.getBtnLimpiar().addActionListener(this);
        this.vista.getBtnVerTodos().addActionListener(this);
        this.vista.getBtnLimpiarListado().addActionListener(this);


    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.getBtnGuardar()) {
            guardarArma();
        } else if (e.getSource() == vista.getBtnLimpiar()) {
            vista.limpiarCampos();
        } else if (e.getSource() == vista.getBtnVerTodos()) {
            mostrarTodosLosRegistros();
        } else if (e.getSource() == vista.getBtnLimpiarListado()) {
            vista.getTableModel().setRowCount(0);
        }
    }


    private void guardarArma() {
        String nombre = vista.getTxtNombre().getText().trim();
        String precisionStr = vista.getTxtPrecision().getText().trim();


        if (nombre.isEmpty() || precisionStr.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Debe completar ambos campos.", "Error de Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double precision;
        try {
            precision = Double.parseDouble(precisionStr);


            if (precision < 0.0 || precision > 1.0) {
                JOptionPane.showMessageDialog(vista, "La precisión debe ser un valor decimal entre 0.0 y 1.0.", "Error de Validación", JOptionPane.WARNING_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "El campo Precisión debe ser un número decimal válido.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Arma nuevaArma = new Arma(nombre, precision);

        int nuevoId = dao.guardar(nuevaArma);

        if (nuevoId > 0) {
            JOptionPane.showMessageDialog(vista, "Arma registrada exitosamente con ID: " + nuevoId, "Éxito", JOptionPane.INFORMATION_MESSAGE);

            vista.limpiarCampos();
            cargarRegistroGuardado(nuevoId, nuevaArma);
        } else {
            JOptionPane.showMessageDialog(vista, "Error al registrar el arma en la base de datos. Revise su conexión.", "Error de BD", JOptionPane.ERROR_MESSAGE);
        }
    }


    public void cargarRegistroGuardado(int id, Arma arma) {
        DefaultTableModel model = vista.getTableModel();


        Object[] rowData = {
                id,
                arma.getNombre(),
                arma.getPrecision()
        };
        model.addRow(rowData);
    }


    public void mostrarTodosLosRegistros() {

        List<Arma> lista = dao.listar();


        String[] columnNames = {"ID", "Nombre", "Precisión"};
        DefaultTableModel modelCompleto = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };


        for (Arma arma : lista) {
            modelCompleto.addRow(new Object[]{arma.getId(), arma.getNombre(), arma.getPrecision()});
        }


        ListadoCompletoVista listadoVista = new ListadoCompletoVista(vista, modelCompleto);


        listadoVista.getBtnEliminar().addActionListener(e -> {
            eliminarRegistro(listadoVista, modelCompleto);
        });

        listadoVista.setVisible(true);
    }

    private void eliminarRegistro(ListadoCompletoVista listadoVista, DefaultTableModel modelCompleto) {
        JTable tabla = listadoVista.getTblCompleto();
        int filaSeleccionada = tabla.getSelectedRow();

        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(listadoVista, "Debe seleccionar una fila para eliminar.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }


        try {

            Object idValue = modelCompleto.getValueAt(filaSeleccionada, 0);

            int idEliminar;
            if (idValue instanceof Integer) {
                idEliminar = (int) idValue;
            } else if (idValue instanceof Long) {
                idEliminar = ((Long) idValue).intValue();
            } else {
                idEliminar = Integer.parseInt(idValue.toString());
            }

            int confirmacion = JOptionPane.showConfirmDialog(listadoVista,
                    "¿Está seguro de que desea eliminar el registro con ID: " + idEliminar + "?",
                    "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);

            if (confirmacion == JOptionPane.YES_OPTION) {
                if (dao.eliminar(idEliminar)) {
                    modelCompleto.removeRow(filaSeleccionada);
                    JOptionPane.showMessageDialog(listadoVista, "Registro eliminado exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(listadoVista, "Error al eliminar el registro de la base de datos.", "Error de BD", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(listadoVista, "Error al obtener el ID para eliminar. El formato no es válido o la fila está corrupta.", "Error Interno", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
}