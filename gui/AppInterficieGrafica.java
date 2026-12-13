package gui;

import java.io.FileNotFoundException;
import java.io.IOException;

import javax.swing.JOptionPane;

import excepciones.ListaTrabajosLlenaException;
import maquinas.LlistaMaquines;
import trabajos.LlistaTreballs;

public class AppInterficieGrafica {
    
    private static final String FITXER_MAQUINES = "maquinas.txt";
    private static final String FITXER_TREBALLS = "trabajos.dat";

    private static final int CAPACITAT_MAQUINES = 100;
    private static final int CAPACITAT_TREBALLS = 1000;

    public static void main(String[] args) throws Exception {

        LlistaMaquines lm = new LlistaMaquines(CAPACITAT_MAQUINES);
        LlistaTreballs lt = new LlistaTreballs(CAPACITAT_TREBALLS);
        boolean cargado = false;

        try {
            lm.carregarFitxer(FITXER_MAQUINES);
            cargado = true;
        }
        catch (FileNotFoundException e) {
            mostrarError("No existe el fichero de maquinas: " + e.getMessage());
        }
        catch (IOException e) {
            mostrarError("Error abriendo el fichero de maquinas " +e.getMessage());
        }

        try {
            lt.cargar(FITXER_TREBALLS);
            cargado = true;
        } catch (FileNotFoundException e) {
            mostrarError("No existe el fichero de trabajos: " +e.getMessage());
        } catch (ClassNotFoundException e) {
            mostrarError("Hay una clase desconocida en el fichero");
        } catch (IOException e) {
            mostrarError("Error abriendo el fichero de trabajos");
        } catch (ListaTrabajosLlenaException e) {
            mostrarError(e.getMessage());
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
        }

        System.out.println(lm.getNumMaquines() + " maquinas, " + lt.getNumTrabajos() + " trabajos.");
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