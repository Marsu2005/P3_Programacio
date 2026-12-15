package gui;

import java.io.FileNotFoundException;
import java.io.IOException;

import javax.swing.JOptionPane;

import excepciones.CodigoRepetidoException;
import excepciones.ListaTrabajosLlenaException;
import maquinas.LlistaMaquines;
import trabajos.LlistaTreballs;

public class AppInterficieGrafica {
    
    private static final String FITXER_MAQUINES = "maquinas.txt";
    private static final String FITXER_TREBALLS = "trabajos.dat";

    private static final int CAPACITAT_MAQUINES = 100;
    private static final int CAPACITAT_TREBALLS = 1000;

    public static void main(String[] args) {

        LlistaMaquines lm = new LlistaMaquines(CAPACITAT_MAQUINES);
        LlistaTreballs lt = new LlistaTreballs(CAPACITAT_TREBALLS);
        boolean maquinaCargada = false;
        boolean treballCargado = false;

        try {
            lm.carregarFitxer(FITXER_MAQUINES);
            maquinaCargada = true;
        }
        catch (FileNotFoundException e) {
            mostrarError("No existeix el fitxer de maquines: " + e.getMessage());
        }
        catch (IOException e) {
            mostrarError("Error obrint el fitxer de maquines " +e.getMessage());
        }

        try {
            lt.cargar(FITXER_TREBALLS);
            treballCargado = true;
        } catch (FileNotFoundException e) {
            mostrarError("No existeix el fitxer de treballs: " +e.getMessage());
        } catch (ClassNotFoundException e) {
            mostrarError("Hi ha una classe desconeguda al fitxer");
        } catch (IOException e) {
            mostrarError("Error obrint el fitxer de treballs");
        } catch (ListaTrabajosLlenaException e) {
            mostrarError(e.getMessage());
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
        } catch (CodigoRepetidoException e) {
            mostrarError(e.getMessage());
        }

        System.out.println(lm.getNumMaquines() + " maquines, " + lt.getNumTrabajos() + " treballs.");
        if (maquinaCargada && treballCargado) {
            new Ventana("Taller", lm, lt);
        }
    } 

    /**
     * Muestra un mensaje de error en un cuadro de diálogo.
     * @param msg texto del error a mostrar
     */
    private static void mostrarError(String msg) {
        JOptionPane.showMessageDialog(null, msg, "Error al carregar les dades", JOptionPane.ERROR_MESSAGE);
    }
}