package jocproves;

import java.io.IOException;
import java.time.LocalDateTime;

import excepciones.EstadoTrabajoIncorrectoException;
import excepciones.ListaLlenaException;
import excepciones.ListaTrabajosLlenaException;
import excepciones.LlistaUsuarisElementDuplicat;
import excepciones.MaquinaSaturadaException;
import excepciones.MaquinaVaciaException;
import excepciones.CodigoRepetidoException;

import trabajos.LlistaTreballs;
import trabajos.Treball;

import maquinas.ImpressoraFilament;
import maquinas.ImpressoraResina;
import maquinas.LlistaMaquines;
import maquinas.TalladoraLaser;

import usuarios.Empresa;
import usuarios.Estudiant;
import usuarios.Investigador;
import usuarios.LlistaUsuaris;

/**
 * Programa que genera el fichero serializado de trabajos y los ficheros de texto de maquinas y usuarios para el juego de pruebas.
 * Se ejecuta una vez (o cada vez que se quiera generar el fichero).
 * Crea los trabajos, inicia y finaliza algunos para tener máquinas ocupadas y libres,
 * y guarda la lista en el fichero. También crea las máquinas y usuarios y guarda la lista en el fichero.
 */
public class GeneradorFitxers {
    private static final String FITXER_TREBALLS = "trabajos.dat";
    private static final String FITXER_MAQUINES = "maquinas.txt";
    private static final String FITXER_USUARIS = "usuarios.txt";
    public static void main(String[] args) {
        LlistaTreballs lt = new LlistaTreballs(1000);
        LlistaMaquines lm = new LlistaMaquines(100);
        LlistaUsuaris lu = new LlistaUsuaris();

        try {
            // ============ TRABAJOS ============
            // Trabajos de diciembre
            // Filamento
            lt.afegir(new Treball(1, "F01", "anna", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 9, 0), 2, 50));
            lt.afegir(new Treball(2, "F01", "pere", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 10, 0), 3, 80));
            lt.afegir(new Treball(3, "F01", "joan", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 11, 0), 1, 10));
            lt.afegir(new Treball(4, "F01", "protomarta", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 12, 0), 5, 120));
            lt.afegir(new Treball(5, "F02", "anna", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 9, 30), 4, 90));
            lt.afegir(new Treball(6, "F03", "laura", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 2, 8, 0), 6, 150));
            lt.afegir(new Treball(7, "F03", "pere", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 2, 9, 0), 2, 40));

            // Resina
            lt.afegir(new Treball(8, "R01", "protomarta", Treball.Material.RESINA, LocalDateTime.of(2026, 12, 1, 10, 0), 4, 200));
            lt.afegir(new Treball(9, "R01", "joan", Treball.Material.RESINA, LocalDateTime.of(2026, 12, 1, 13, 0), 3, 150));
            // Trabajo con código 29, pero solicitado antes que el 10 (debe salir antes en R02)
            lt.afegir(new Treball(29, "R02", "anna", Treball.Material.RESINA, LocalDateTime.of(2026, 12, 1, 8, 0), 1, 40));
            lt.afegir(new Treball(10, "R02", "laura", Treball.Material.RESINA, LocalDateTime.of(2026, 12, 2, 10, 0), 2, 80));

            // Láser
            lt.afegir(new Treball(12, "L01", "pere", Treball.Material.NINGUNO, LocalDateTime.of(2026, 12, 1, 9, 0), 1.5, 0));
            lt.afegir(new Treball(13, "L02", "anna", Treball.Material.NINGUNO, LocalDateTime.of(2026, 12, 2, 9, 0), 1, 0));
            lt.afegir(new Treball(14, "L02", "joan", Treball.Material.NINGUNO, LocalDateTime.of(2026, 12, 2, 10, 0), 2, 0));
            lt.afegir(new Treball(15, "L02", "protomarta", Treball.Material.NINGUNO, LocalDateTime.of(2026, 12, 2, 11, 0), 0.5, 0));
            // Máquina en curso sin pendientes
            lt.afegir(new Treball(31, "L04", "makerco", Treball.Material.NINGUNO, LocalDateTime.of(2026, 12, 2, 13, 0), 1, 0));

            // Trabajos de noviembre
            // Filamento
            lt.afegir(new Treball(16, "F02", "laura", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 11, 3, 9, 0), 3, 60));
            lt.afegir(new Treball(17, "F02", "pere", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 11, 5, 10, 0), 5, 100));
            lt.afegir(new Treball(18, "F01", "anna", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 11, 10, 9, 0), 4, 90));
            lt.afegir(new Treball(19, "F03", "joan", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 11, 12, 11, 0), 6, 150));
            lt.afegir(new Treball(20, "F01", "protomarta", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 11, 17, 8, 0), 2, 40));
            lt.afegir(new Treball(28, "F03", "laura", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 11, 20, 9, 0), 2, 30));
            // Caso en el que se cruza de mes (empieza 30/11, acaba 01/12)
            lt.afegir(new Treball(30, "F02", "joan", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 11, 30, 20, 0), 4, 70));

            // Resina
            lt.afegir(new Treball(21, "R01", "laura", Treball.Material.RESINA, LocalDateTime.of(2026, 11, 6, 10, 0), 3, 120));
            lt.afegir(new Treball(22, "R02", "anna", Treball.Material.RESINA, LocalDateTime.of(2026, 11, 13, 9, 0), 2, 70));
            lt.afegir(new Treball(23, "R01", "protomarta", Treball.Material.RESINA, LocalDateTime.of(2026, 11, 19, 14, 0), 4, 180));
            // Pendiente antiguo
            lt.afegir(new Treball(11, "R04", "makerco", Treball.Material.RESINA, LocalDateTime.of(2026, 11, 27, 10, 0), 3, 100));
            
            // Láser
            lt.afegir(new Treball(24, "L01", "pere", Treball.Material.NINGUNO, LocalDateTime.of(2026, 11, 4, 10, 0), 1, 0));
            lt.afegir(new Treball(25, "L02", "joan", Treball.Material.NINGUNO, LocalDateTime.of(2026, 11, 18, 9, 0), 2, 0));
            lt.afegir(new Treball(26, "L01", "anna", Treball.Material.NINGUNO, LocalDateTime.of(2026, 11, 24, 12, 0), 1.5, 0));
            lt.afegir(new Treball(27, "L02", "protomarta", Treball.Material.NINGUNO, LocalDateTime.of(2026, 11, 26, 10, 0), 0.5, 0));

            // Se inician y se acaban los de noviembre, por orden de solicitud.
            // Esto lo hacemos antes de iniciar los de diciembre, porque iniciarSiguiente
            // coge siempre el primer trbajo pendiente de la máquina según la fecha de solicitud.
            // Máquina "F01"
            lt.iniciarSiguiente("F01", LocalDateTime.of(2026, 11, 10, 9, 30));      // trabajo 18
            lt.finalizarEnCurso("F01", LocalDateTime.of(2026, 11, 10, 13, 30));
            lt.iniciarSiguiente("F01", LocalDateTime.of(2026, 11, 17, 9, 0));       // trabajo 20
            lt.finalizarEnCurso("F01", LocalDateTime.of(2026, 11, 17, 11, 0));

            // Máquina "F02"
            lt.iniciarSiguiente("F02", LocalDateTime.of(2026, 11, 3, 10, 0));       // trabajo 16
            lt.finalizarEnCurso("F02", LocalDateTime.of(2026, 11, 3, 13, 0));
            lt.iniciarSiguiente("F02", LocalDateTime.of(2026, 11, 5, 11, 0));       // trabajo 17
            lt.finalizarEnCurso("F02", LocalDateTime.of(2026, 11, 5, 16, 0));
            lt.iniciarSiguiente("F02", LocalDateTime.of(2026, 11, 30, 22, 0));      // trabajo 30
            lt.finalizarEnCurso("F02", LocalDateTime.of(2026, 12, 1, 2, 0));

            // Máquina "F03"
            lt.iniciarSiguiente("F03", LocalDateTime.of(2026, 11, 12, 12, 0));      // trabajo 19
            lt.finalizarEnCurso("F03", LocalDateTime.of(2026, 11, 12, 18, 0));
            lt.iniciarSiguiente("F03", LocalDateTime.of(2026, 11, 20, 10, 0));      // trabajo 28
            lt.finalizarEnCurso("F03", LocalDateTime.of(2026, 11, 20, 12, 0));

            // Máquina "R01"
            lt.iniciarSiguiente("R01", LocalDateTime.of(2026, 11, 6, 11, 0));       // trabajo 21
            lt.finalizarEnCurso("R01", LocalDateTime.of(2026, 11, 6, 14, 0));
            lt.iniciarSiguiente("R01", LocalDateTime.of(2026, 11, 19, 15, 0));      // trabajo 23
            lt.finalizarEnCurso("R01", LocalDateTime.of(2026, 11, 19, 19, 0));

            // Máquina "R02"
            lt.iniciarSiguiente("R02", LocalDateTime.of(2026, 11, 13, 10, 0));      // trabajo 22
            lt.finalizarEnCurso("R02", LocalDateTime.of(2026, 11, 13, 12, 0));

            // Máquina "L01"
            lt.iniciarSiguiente("L01", LocalDateTime.of(2026, 11, 4, 10, 30));      // trabajo 24
            lt.finalizarEnCurso("L01", LocalDateTime.of(2026, 11, 4, 11, 30));
            lt.iniciarSiguiente("L01", LocalDateTime.of(2026, 11, 24, 12, 30));     // trabajo 26
            lt.finalizarEnCurso("L01", LocalDateTime.of(2026, 11, 24, 14, 0));

            // Máquina "L02"
            lt.iniciarSiguiente("L02", LocalDateTime.of(2026, 11, 18, 9, 30));      // trabajo 25
            lt.finalizarEnCurso("L02", LocalDateTime.of(2026, 11, 18, 11, 30));
            lt.iniciarSiguiente("L02", LocalDateTime.of(2026, 11, 26, 10, 15));     // trabajo 27
            lt.finalizarEnCurso("L02", LocalDateTime.of(2026, 11, 26, 10, 45));

            // Diciembre
            // Trabajos que dejamos en curso (máquina ocupada)
            lt.iniciarSiguiente("F01", LocalDateTime.of(2026, 12, 2, 9, 0));
            lt.iniciarSiguiente("F03", LocalDateTime.of(2026, 12, 2, 10, 0));
            lt.iniciarSiguiente("R01", LocalDateTime.of(2026, 12, 2, 9, 0));
            lt.iniciarSiguiente("L02", LocalDateTime.of(2026, 12, 2, 12, 0));
            lt.iniciarSiguiente("L04", LocalDateTime.of(2026, 12, 2, 14, 0));       // en curso, sin pendientes

            // Trabajos que se inician y se acaban (quedan como acabados)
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
        catch (IllegalArgumentException e) { 
            System.out.println("Datos incorrectos: " + e.getMessage()); 
        }
        catch (CodigoRepetidoException e) {
            System.out.println(e.getMessage());
        }

        try {
            // ============ USUARIOS ============
            // Investigador
            lu.afegir(new Investigador("anna", "Anna Puig", "anna.puig@urv.cat", "DEIM", "PRJ-2026-014"));
            lu.afegir(new Investigador("joan", "Joan Mas", "joan.mas@gmail.com", "DEQ", "PRJ-2025-031"));

            // Estudiante
            lu.afegir(new Estudiant("laura", "Laura Vidal", "laura.vidal@estudiants.urv.cat", "Grau en Arquitectura", 2025));
            lu.afegir(new Estudiant("pere", "Pere Soler", "pere.soler@estudiants.urv.cat", "Grau en Enginyeria Mecanica", 2023));

            // Empresa
            lu.afegir(new Empresa("protomarta", "Prototips Marta SL", "info@prototipsmarta.cat", "B43567890", "Marta Roca"));
            lu.afegir(new Empresa("makerco", "MakerCo Tarragona Company", "hola@makerco.cat", "B43987654", "Alba Serra"));

            lu.guardarFitxer(FITXER_USUARIS);
            System.out.println("Fichero " + FITXER_USUARIS + " generado con " + lu.getNumUsuaris() + " usuarios.");
        }
        catch (LlistaUsuarisElementDuplicat e) {
            System.out.println("Elemento de usuario duplicado: " + e.getMessage());
        }
        catch (IOException e) {
            System.out.println("Error al guardar el fichero: " + e.getMessage());
        }
        catch (IllegalArgumentException e) { 
            System.out.println("Datos incorrectos: " + e.getMessage()); 
        }

        try {
            // ============ MÁQUINAS ============
            // Filamento
            lm.afegirMaquina(new ImpressoraFilament("F01", "Prusa MK4", "Lab1", 250.0, 210.0, 220.0, 1.75));
            lm.afegirMaquina(new ImpressoraFilament("F02", "Ender 3 V3", "Lab1", 220.0, 220.0, 250.0, 1.75));
            lm.afegirMaquina(new ImpressoraFilament("F03", "Bambu Lab X1", "Lab2", 256.0, 256.0, 256.0, 1.75));
            lm.afegirMaquina(new ImpressoraFilament("F04", "Prusa Mini", "Lab3", 180.0, 180.0, 180.0, 1.75));

            // Resina
            lm.afegirMaquina(new ImpressoraResina("R01", "Formlabs Form 3", "Lab1", 1000.0, 25.0));
            lm.afegirMaquina(new ImpressoraResina("R02", "Elegoo Saturn 3", "Lab2", 500.0, 28.0));
            lm.afegirMaquina(new ImpressoraResina("R03", "Anycubic Photon Mono", "Lab3", 300.0, 35.0));
            lm.afegirMaquina(new ImpressoraResina("R04", "Formlabs Form 4", "Lab2", 800.0, 25.0));

            // Láser
            lm.afegirMaquina(new TalladoraLaser("L01", "Epilog Fusion Pro", "Lab2", 60.0, 600.0, 400.0));
            lm.afegirMaquina(new TalladoraLaser("L02", "Trotec Speedy 300", "Lab2", 80.0, 726.0, 432.0));
            lm.afegirMaquina(new TalladoraLaser("L03", "Glowforge Pro", "Lab3", 45.0, 495.0, 279.0));
            lm.afegirMaquina(new TalladoraLaser("L04", "xTool P2", "Lab1", 55.0, 600.0, 308.0));

            lm.guardarFitxer(FITXER_MAQUINES);
            System.out.println("Fichero " + FITXER_MAQUINES + " generado con " + lm.getNumMaquines() + " máquinas.");
        }
        catch (CodigoRepetidoException e) {
            System.out.println("Código repetido en máquinas: " + e.getMessage());
        }
        catch (ListaLlenaException e) {
            System.out.println("Lista de máquinas llena: " + e.getMessage());
        }
        catch (IOException e) {
            System.out.println("Error al guardar el fichero: " + e.getMessage());
        }
        catch (IllegalArgumentException e) { 
            System.out.println("Datos incorrectos: " + e.getMessage()); 
        }
    }
}