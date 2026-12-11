package gui;

import java.io.FileNotFoundException;
import java.io.IOException;

import javax.swing.JOptionPane;

import excepciones.ListaTrabajosLlenaException;
import maquinas.LlistaMaquines;
import trabajos.LlistaTreballs;
import usuarios.LlistaUsuaris;


public class AppInterficieGrafica {
    
    private static final String FITXER_MAQUINES = "maquinas.txt";
    private static final String FITXER_TREBALLS = "trabajos.dat";
    private static final String FITXER_USUARIS = "usuarios.txt";

    private static final int CAPACITAT_MAQUINES = 100;
    private static final int CAPACITAT_TREBALLS = 1000;

    public static void main(String[] args) throws Exception {

        LlistaMaquines lm = new LlistaMaquines(CAPACITAT_MAQUINES);
        LlistaTreballs lt = new LlistaTreballs(CAPACITAT_TREBALLS);
        LlistaUsuaris lu = new LlistaUsuaris();
        boolean cargado = false;

        try {
            lm.carregarFitxer(FITXER_MAQUINES);
            lt.cargar(FITXER_TREBALLS);
            lu.carregarFitxer(FITXER_USUARIS);
            cargado = true;
        }
        catch (FileNotFoundException e) {
            mostrarError("No existe el fichero: " + e.getMessage());
        }
        catch (IOException e) {
            mostrarError("El fichero de trabajos contiene una clase desconocida: " +e.getMessage());
        }
        catch (ListaTrabajosLlenaException e) {
            mostrarError("Hay más trabajos en el fichero de los que caben en la lista: " + e.getMessage());
        }

        System.out.println(lm.getNumMaquines() + " maquinas, " + lt.getNumTrabajos() + " trabajos, " + lu.getNumUsuaris() + " usuarios.");
        if (cargado) {
            new Ventana("Taller", lm, lt);
        }
    } 

    /**
     * Muestra un mensaje de error en un cuadro de diálogo.
     * @param msg texto del error a mostrar
     */
    private static void mostrarError(String msg) {
        JOptionPane.showMessageDialog(null, msg, "Error al cargar los datos", JOptionPane.ERROR_MESSAGE);
    }
}