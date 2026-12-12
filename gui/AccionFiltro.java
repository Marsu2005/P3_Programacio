package gui;

import java.awt.event.*;
import javax.swing.*;

public class AccionFiltro implements ActionListener{

    Ventana ventana;

    public AccionFiltro(Ventana v) {
        ventana = v;
    }

    public void actionPerformed(ActionEvent evt) {
        JButton b = (JButton) evt.getSource();
        String text = b.getText();
        if(text.equals("Todos los tipos")) {
            ventana.cambiarFiltroTipo("todos");
        } else if(text.equals("Filamento")) {
            ventana.cambiarFiltroTipo("Filamento");
        } else if(text.equals("Resina")) {
            ventana.cambiarFiltroTipo("Resina");
        } else if(text.equals("Laser")) {
            ventana.cambiarFiltroTipo("Laser");
        } else if(text.equals("Filtrar laboratorio")) {
            String nombreLab = ventana.getNombreLab().trim();       // trim() quita todos los espacios que puedan haber al final
            ventana.cambiarFiltroLab(nombreLab);
        }
    }
    
}
