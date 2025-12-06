package cl.fernando.evaluacion3.principal;

import cl.fernando.evaluacion3.controlador.ArmaControlador;
import cl.fernando.evaluacion3.vista.ArmaVista;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ArmaVista vista = new ArmaVista();
            ArmaControlador controlador = new ArmaControlador(vista);
            vista.setVisible(true);
        });
    }
}