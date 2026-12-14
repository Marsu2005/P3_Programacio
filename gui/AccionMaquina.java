package gui;

import javax.swing.*;
import java.awt.event.*;

/**
 * Clase AccionMaquina
 * Es la acción que ocurre al clicar sobre una máquina.
 * Detecta qué máquina se ha pulsado y muestra sus detalles.
 */
public class AccionMaquina implements ActionListener {
    
    Ventana ventana;

    public AccionMaquina(Ventana v) {
        ventana = v;
    }

    public void actionPerformed(ActionEvent evt) {
        JButton b = (JButton) evt.getSource();
        String texto = b.getText();
        String[] tokens = texto.split(" ");
        String id = tokens[0];
        ventana.mostrarDetall(id);
    }
}
