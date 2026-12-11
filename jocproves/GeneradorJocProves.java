package jocproves;

import java.io.IOException;
import java.time.LocalDateTime;

import excepciones.*;
import maquinas.*;
import trabajos.LlistaTreballs;
import trabajos.Treball;
import usuarios.*;

/**
 * Genera los tres ficheros del juego de pruebas (máquinas, usuarios y trabajos)
 * usando las propias clases del proyecto, para que los datos sean coherentes:
 * cada trabajo es de una máquina y un usuario que existen, usa el material de su
 * máquina, respeta sus límites y ningún usuario supera su máximo de pendientes.
 *
 * Estado del taller que se genera (fecha de referencia: 11/12/2026):
 *  - Trabajos acabados en noviembre y diciembre (facturas, recaudación, horas de uso).
 *  - Máquinas trabajando: F01, F03, R01, L01 y L02.
 *  - Máquinas libres con trabajos esperando: R03.
 *  - Máquinas que no se han usado nunca: F04 y R04.
 *  - Usuarios en su máximo de pendientes: anna, laura (estudiantes) y protolab (empresa).
 */
public class GeneradorJocProves {

    private static final String FITXER_MAQUINES = "maquinas.txt";
    private static final String FITXER_USUARIS = "usuarios.txt";
    private static final String FITXER_TREBALLS = "trabajos.dat";

    public static void main(String[] args) {
        try {
            LlistaMaquines lm = crearMaquines();
            LlistaUsuaris lu = crearUsuaris();
            LlistaTreballs lt = crearTreballs(lm);
            comprovarPendents(lu, lt);

            lm.guardarFitxer(FITXER_MAQUINES);
            lu.guardarFitxer(FITXER_USUARIS);
            lt.guardar(FITXER_TREBALLS);

            System.out.println("Fitxers generats: " + lm.getNumMaquines() + " maquines, "
                    + lu.getNumUsuaris() + " usuaris i " + lt.getNumTrabajos() + " treballs.");
        } catch (Exception e) {
            System.out.println("ERROR generant el joc de proves: " + e.getMessage());
        }
    }

    private static LlistaMaquines crearMaquines() throws ListaLlenaException, CodigoRepetidoException {
        LlistaMaquines lm = new LlistaMaquines(100);

        lm.afegirMaquina(new ImpressoraFilament("F01", "Prusa MK4", "Lab1", 250, 210, 220, 1.75));
        lm.afegirMaquina(new ImpressoraFilament("F02", "Ender 3 V3", "Lab1", 220, 220, 250, 1.75));
        lm.afegirMaquina(new ImpressoraFilament("F03", "Bambu Lab X1", "Lab2", 256, 256, 256, 1.75));
        lm.afegirMaquina(new ImpressoraFilament("F04", "Prusa Mini", "Lab3", 180, 180, 180, 1.75));

        lm.afegirMaquina(new ImpressoraResina("R01", "Formlabs Form 3", "Lab1", 1000, 25));
        lm.afegirMaquina(new ImpressoraResina("R02", "Elegoo Saturn 3", "Lab2", 500, 28));
        lm.afegirMaquina(new ImpressoraResina("R03", "Anycubic Photon Mono", "Lab3", 300, 35));
        lm.afegirMaquina(new ImpressoraResina("R04", "Formlabs Form 4", "Lab2", 800, 25));

        lm.afegirMaquina(new TalladoraLaser("L01", "Epilog Fusion Pro", "Lab2", 60, 600, 400));
        lm.afegirMaquina(new TalladoraLaser("L02", "Trotec Speedy 300", "Lab2", 80, 726, 432));
        lm.afegirMaquina(new TalladoraLaser("L03", "Glowforge Pro", "Lab3", 45, 495, 279));
        lm.afegirMaquina(new TalladoraLaser("L04", "xTool P2", "Lab1", 55, 600, 308));

        return lm;
    }

    private static LlistaUsuaris crearUsuaris() throws LlistaUsuarisElementDuplicat {
        LlistaUsuaris lu = new LlistaUsuaris();

        lu.afegir(new Estudiant("anna", "Anna Puig", "anna.puig@estudiants.urv.cat", "Grau en Enginyeria Informatica", 2024));
        lu.afegir(new Estudiant("marc", "Marc Roig", "marc.roig@estudiants.urv.cat", "Grau en Enginyeria Mecanica", 2023));
        lu.afegir(new Estudiant("laura", "Laura Vidal", "laura.vidal@estudiants.urv.cat", "Grau en Arquitectura", 2025));

        lu.afegir(new Investigador("pere", "Pere Soler", "pere.soler@urv.cat", "DEIM", "PRJ-2026-014"));
        lu.afegir(new Investigador("nuria", "Nuria Ferrer", "nuria.ferrer@urv.cat", "DEQ", "PRJ-2025-031"));
        lu.afegir(new Investigador("joan", "Joan Mas", "joan.mas@urv.cat", "DEEEA", "PRJ-2026-002"));

        lu.afegir(new Empresa("protolab", "Protolab SL", "info@protolab.cat", "B43567890", "Jordi Vila"));
        lu.afegir(new Empresa("makerco", "MakerCo Tarragona SL", "hola@makerco.cat", "B43987654", "Elena Serra"));

        return lu;
    }

    private static LlistaTreballs crearTreballs(LlistaMaquines lm) throws Exception {
        LlistaTreballs lt = new LlistaTreballs(100);
        Treball.Material fil = Treball.Material.FILAMENTO;
        Treball.Material res = Treball.Material.RESINA;
        Treball.Material cap = Treball.Material.NINGUNO;

        // F01 - Prusa MK4 (Lab1): 3 acabados, 1 en curso, 2 pendientes
        afegir(lt, lm, 1, "F01", "anna", fil, data(3, 11, 10, 0), 3, 60);
        afegir(lt, lm, 2, "F01", "pere", fil, data(10, 11, 9, 0), 8, 200);
        afegir(lt, lm, 3, "F01", "protolab", fil, data(2, 12, 8, 0), 12, 350);
        afegir(lt, lm, 4, "F01", "marc", fil, data(9, 12, 10, 0), 5, 120);
        afegir(lt, lm, 5, "F01", "nuria", fil, data(10, 12, 12, 0), 6, 150);
        afegir(lt, lm, 6, "F01", "laura", fil, data(10, 12, 16, 0), 2, 40);

        // F02 - Ender 3 V3 (Lab1): 3 acabados, libre
        afegir(lt, lm, 7, "F02", "marc", fil, data(5, 11, 12, 0), 4, 90);
        afegir(lt, lm, 8, "F02", "makerco", fil, data(20, 11, 8, 0), 10, 300);
        afegir(lt, lm, 9, "F02", "joan", fil, data(4, 12, 11, 0), 2.5, 45);

        // F03 - Bambu Lab X1 (Lab2): 1 acabado, 1 en curso, 1 pendiente
        afegir(lt, lm, 10, "F03", "pere", fil, data(12, 11, 9, 0), 16, 400);
        afegir(lt, lm, 11, "F03", "protolab", fil, data(9, 12, 15, 0), 20, 520);
        afegir(lt, lm, 12, "F03", "anna", fil, data(10, 12, 10, 0), 3, 70);

        // R01 - Formlabs Form 3 (Lab1): 2 acabados, 1 en curso, 1 pendiente
        afegir(lt, lm, 13, "R01", "nuria", res, data(6, 11, 10, 0), 6, 300);
        afegir(lt, lm, 14, "R01", "makerco", res, data(25, 11, 9, 0), 10, 700);
        afegir(lt, lm, 15, "R01", "pere", res, data(10, 12, 9, 0), 4, 150);
        afegir(lt, lm, 16, "R01", "laura", res, data(10, 12, 17, 0), 3, 120);

        // R02 - Elegoo Saturn 3 (Lab2): 2 acabados, libre
        afegir(lt, lm, 17, "R02", "joan", res, data(18, 11, 10, 0), 5, 250);
        afegir(lt, lm, 18, "R02", "anna", res, data(7, 12, 12, 0), 2, 80);

        // R03 - Anycubic Photon Mono (Lab3): libre pero con 1 trabajo esperando
        afegir(lt, lm, 19, "R03", "protolab", res, data(9, 12, 9, 0), 8, 280);

        // L01 - Epilog Fusion Pro (Lab2): 2 acabados, 1 en curso
        afegir(lt, lm, 20, "L01", "marc", cap, data(4, 11, 16, 0), 1.5, 0);
        afegir(lt, lm, 21, "L01", "makerco", cap, data(27, 11, 10, 0), 2, 0);
        afegir(lt, lm, 22, "L01", "joan", cap, data(10, 12, 11, 0), 1, 0);

        // L02 - Trotec Speedy 300 (Lab2): 2 acabados, 1 en curso, 2 pendientes
        afegir(lt, lm, 23, "L02", "laura", cap, data(13, 11, 10, 0), 0.5, 0);
        afegir(lt, lm, 24, "L02", "nuria", cap, data(1, 12, 9, 0), 2, 0);
        afegir(lt, lm, 25, "L02", "protolab", cap, data(9, 12, 12, 0), 1.5, 0);
        afegir(lt, lm, 26, "L02", "pere", cap, data(10, 12, 13, 0), 1, 0);
        afegir(lt, lm, 27, "L02", "anna", cap, data(10, 12, 18, 0), 0.75, 0);

        // L03 - Glowforge Pro (Lab3): 1 acabado, libre
        afegir(lt, lm, 28, "L03", "joan", cap, data(23, 11, 15, 0), 2, 0);

        // L04 - xTool P2 (Lab1): 1 acabado, libre
        afegir(lt, lm, 29, "L04", "makerco", cap, data(8, 12, 10, 0), 1, 0);

        // Historia de cada máquina, en orden: se inicia el pendiente más antiguo y se finaliza
        lt.iniciarSiguiente("F01", data(3, 11, 11, 0));
        lt.finalizarEnCurso("F01", data(3, 11, 14, 0));
        lt.iniciarSiguiente("F01", data(10, 11, 9, 30));
        lt.finalizarEnCurso("F01", data(10, 11, 17, 30));
        lt.iniciarSiguiente("F01", data(2, 12, 9, 0));
        lt.finalizarEnCurso("F01", data(2, 12, 21, 0));
        lt.iniciarSiguiente("F01", data(11, 12, 8, 0));

        lt.iniciarSiguiente("F02", data(5, 11, 12, 30));
        lt.finalizarEnCurso("F02", data(5, 11, 16, 30));
        lt.iniciarSiguiente("F02", data(20, 11, 8, 30));
        lt.finalizarEnCurso("F02", data(20, 11, 18, 30));
        lt.iniciarSiguiente("F02", data(4, 12, 11, 30));
        lt.finalizarEnCurso("F02", data(4, 12, 14, 0));

        lt.iniciarSiguiente("F03", data(12, 11, 10, 0));
        lt.finalizarEnCurso("F03", data(13, 11, 2, 0));
        lt.iniciarSiguiente("F03", data(10, 12, 18, 0));

        lt.iniciarSiguiente("R01", data(6, 11, 11, 0));
        lt.finalizarEnCurso("R01", data(6, 11, 17, 0));
        lt.iniciarSiguiente("R01", data(25, 11, 9, 30));
        lt.finalizarEnCurso("R01", data(25, 11, 19, 30));
        lt.iniciarSiguiente("R01", data(11, 12, 8, 0));

        lt.iniciarSiguiente("R02", data(18, 11, 10, 30));
        lt.finalizarEnCurso("R02", data(18, 11, 15, 30));
        lt.iniciarSiguiente("R02", data(7, 12, 12, 30));
        lt.finalizarEnCurso("R02", data(7, 12, 14, 30));

        lt.iniciarSiguiente("L01", data(4, 11, 16, 30));
        lt.finalizarEnCurso("L01", data(4, 11, 18, 0));
        lt.iniciarSiguiente("L01", data(27, 11, 10, 0));
        lt.finalizarEnCurso("L01", data(27, 11, 12, 0));
        lt.iniciarSiguiente("L01", data(11, 12, 8, 30));

        lt.iniciarSiguiente("L02", data(13, 11, 10, 15));
        lt.finalizarEnCurso("L02", data(13, 11, 10, 45));
        lt.iniciarSiguiente("L02", data(1, 12, 9, 30));
        lt.finalizarEnCurso("L02", data(1, 12, 11, 30));
        lt.iniciarSiguiente("L02", data(11, 12, 9, 0));

        lt.iniciarSiguiente("L03", data(23, 11, 15, 30));
        lt.finalizarEnCurso("L03", data(23, 11, 17, 30));

        lt.iniciarSiguiente("L04", data(8, 12, 10, 30));
        lt.finalizarEnCurso("L04", data(8, 12, 11, 30));

        return lt;
    }

    private static void afegir(LlistaTreballs lt, LlistaMaquines lm, int codi, String idMaquina, String alies,
            Treball.Material material, LocalDateTime solicitud, double hores, double quantitat) throws Exception {
        Maquina m = lm.cercarMaquina(idMaquina);
        if (m == null) throw new IllegalArgumentException("No existeix la maquina " + idMaquina);
        m.validarTreball(hores, quantitat, material);
        lt.afegir(new Treball(codi, idMaquina, alies, material, solicitud, hores, quantitat));
    }

    private static void comprovarPendents(LlistaUsuaris lu, LlistaTreballs lt) throws Exception {
        for (int i = 0; i < lu.getNumUsuaris(); i++) {
            Usuari u = lu.getUsuari(i);
            int pendents = lt.getNumPendientesUsuario(u.getAlies());
            if (pendents > u.getMaxPendents())
                throw new IllegalStateException(u.getAlies() + " te " + pendents + " pendents i el maxim es " + u.getMaxPendents());
        }
        for (int i = 0; i < lt.getNumTrabajos(); i++) {
            String alies = lt.getTrabajo(i).getIdUsuario();
            if (!lu.existeix(alies))
                throw new IllegalStateException("El treball " + lt.getTrabajo(i).getCodigo() + " es d'un usuari que no existeix: " + alies);
        }
    }

    private static LocalDateTime data(int dia, int mes, int hora, int minut) {
        return LocalDateTime.of(2026, mes, dia, hora, minut);
    }
}