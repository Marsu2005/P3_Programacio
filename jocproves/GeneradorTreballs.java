package jocproves;

import java.io.IOException;
import java.time.LocalDateTime;

import excepciones.EstadoTrabajoIncorrectoException;
import excepciones.ListaTrabajosLlenaException;
import excepciones.MaquinaSaturadaException;
import excepciones.MaquinaVaciaException;
import trabajos.LlistaTreballs;
import trabajos.Treball;

/**
 * Programa que genera el fichero serializado de trabajos para el juego de pruebas.
 * Se ejecuta una vez ( o cada vez que se quiera generar el fichero).
 * Crea los trabajos, inicia y finaliza algunos para tener máquinas ocupadas y libres,
 * y guarda la lista en el fichero.
 */
public class GeneradorTreballs {
    private static final String FITXER_TREBALLS = "trabajos.dat";
    public static void main(String[] args) {
        LlistaTreballs lt = new LlistaTreballs(1000);

        try {
            // Trabajos en filamento
            lt.afegir(new Treball(1, "F01", "anna", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 9, 0), 2, 50));
            lt.afegir(new Treball(2, "F01", "pere", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 10, 0), 3, 80));
            lt.afegir(new Treball(3, "F01", "joan", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 11, 0), 1, 10));
            lt.afegir(new Treball(4, "F01", "marta", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 12, 0), 5, 120));
            lt.afegir(new Treball(5, "F02", "anna", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 9, 30), 4, 90));
            lt.afegir(new Treball(6, "F03", "laura", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 2, 8, 0), 6, 150));
            lt.afegir(new Treball(7, "F03", "pere", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 2, 9, 0), 2, 40));

            // Trabajos en resina
            lt.afegir(new Treball(8, "R01", "marta", Treball.Material.RESINA, LocalDateTime.of(2026, 12, 1, 10, 0), 4, 200));
            lt.afegir(new Treball(9, "R01", "joan", Treball.Material.RESINA, LocalDateTime.of(2026, 12, 1, 13, 0), 3, 150));
            lt.afegir(new Treball(10, "R02", "laura", Treball.Material.RESINA, LocalDateTime.of(2026, 12, 2, 10, 0), 2, 80));

            // Trabajos en láser
            lt.afegir(new Treball(11, "L01", "pere", Treball.Material.NINGUNO, LocalDateTime.of(2026, 12, 1, 9, 0), 1.5, 0));
            lt.afegir(new Treball(12, "L02", "anna", Treball.Material.NINGUNO, LocalDateTime.of(2026, 12, 2, 9, 0), 1, 0));
            lt.afegir(new Treball(13, "L02", "joan", Treball.Material.NINGUNO, LocalDateTime.of(2026, 12, 2, 10, 0), 2, 0));
            lt.afegir(new Treball(14, "L02", "marta", Treball.Material.NINGUNO, LocalDateTime.of(2026, 12, 2, 11, 0), 0.5, 0));

            // Trabajos que dejamos en curso (máquina ocupada)
            lt.iniciarSiguiente("F01", LocalDateTime.of(2026, 12, 2, 9, 0));
            lt.iniciarSiguiente("F03", LocalDateTime.of(2026, 12, 2, 10, 0));
            lt.iniciarSiguiente("R01", LocalDateTime.of(2026, 12, 2, 9, 0));
            lt.iniciarSiguiente("L02", LocalDateTime.of(2026, 12, 2, 12, 0));

            // Trabajos que se inician y se acaban (quedan como acabados; máquina libre)
            lt.iniciarSiguiente("F02", LocalDateTime.of(2026, 12, 2, 8, 0));
            lt.finalizarEnCurso("F02", LocalDateTime.of(2026, 12, 2, 12, 0));
            lt.iniciarSiguiente("L01", LocalDateTime.of(2026, 12, 1, 10, 0));
            lt.finalizarEnCurso("L01", LocalDateTime.of(2026, 12, 1, 11, 30));

            lt.guardar(FITXER_TREBALLS);
            System.out.println("Fichero " + FITXER_TREBALLS + " generado con " + lt.getNumTrabajos() + " trabajos.");
        }
        catch (ListaTrabajosLlenaException e) {
            System.out.println("La lista de trabajos está llena: " + e.getMessage());
        } 
        catch (EstadoTrabajoIncorrectoException e) {
            System.out.println("Estado de trabajo incorrecto: " + e.getMessage());
        }
        catch (MaquinaSaturadaException e) {
            System.out.println("La máquina ya tiene un trabajo en curso: " + e.getMessage());
        }
        catch (MaquinaVaciaException e) {
            System.out.println("La máquina no tiene trabajos: " + e.getMessage());
        }
        catch (IOException e) {
            System.out.println("Error al guardar el fichero: " + e.getMessage());
        }
    }
}