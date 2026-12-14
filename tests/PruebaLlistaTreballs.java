package tests;

import java.time.LocalDateTime;

import excepciones.CodigoRepetidoException;
import excepciones.EstadoTrabajoIncorrectoException;
import excepciones.ListaTrabajosLlenaException;
import excepciones.MaquinaSaturadaException;
import excepciones.MaquinaVaciaException;
import excepciones.TrabajoInexistenteException;
import trabajos.LlistaTreballs;
import trabajos.Treball;

public class PruebaLlistaTreballs {

    public static void main(String[] args) throws Exception {
        probarAfegir();
        probarBuscarTrabajo();
        probarSiguienteCodigo();
        probarCancelar();
        probarIniciarSiguiente();
        probarFinalizarEnCurso();
        probarPendientesMaquina();
        probarGetHorasRestantes();
        probarPendientesUsuario();
        probarAcabados();
    }



    private static void probarAfegir() throws Exception {
        System.out.println("==========PROBANDO AFEGIR Y GETTRABAJO=========");
        LlistaTreballs l = new LlistaTreballs(2);
        l.afegir(new Treball(1, "A01", "Martin", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 3, 10, 0), 5, 100));
        l.afegir(new Treball(2, "R01", "Laura", Treball.Material.RESINA, LocalDateTime.of(2026, 12, 1, 10, 0), 2, 30));

        // ordenados por fecha de solicitud
        System.out.println("Esperado: 2; Obtenido: " + l.getNumTrabajos());
        System.out.println("Esperado: 2; Obtenido: " + l.getTrabajo(0).getCodigo());

        // codigo repetido
        try {
            l.afegir(new Treball(1, "A01", "Lucia", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 4, 10, 0), 1, 10));
            System.out.println("MAL: sin exception");
        } catch (CodigoRepetidoException e) {
            System.out.println("BIEN: excepcion");
        }
        // lista llena
        try {
            l.afegir(new Treball(3, "A01", "Martin", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 4, 10, 0), 5, 100));
            System.out.println("MAL: sin excepcion");
        } catch (ListaTrabajosLlenaException e) {
            System.out.println("BIEN: excepcion");
        }
    }

    private static void probarBuscarTrabajo() throws Exception {
        System.out.println("==========PROBANDO BUSCARTRABAJO==========");
        LlistaTreballs l = new LlistaTreballs(5);
        l.afegir(new Treball(1, "A01", "Martin", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 10, 0), 5, 100));

        System.out.println("Esperado: Martín; Obtenido: " + l.buscarTrabajo(1).getIdUsuario());
        System.out.println("Esperado: null; Obtenido: " + l.buscarTrabajo(7));
    }

    private static void probarSiguienteCodigo() throws Exception {
        System.out.println("==========PROBANDO SIGUIENTECODIGO==========");
        LlistaTreballs l = new LlistaTreballs(5);
        System.out.println("Esperado: 1; Obtenido: " + l.siguienteCodigo());

        l.afegir(new Treball(5, "A01", "Martin", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 10, 0), 5, 100));
        System.out.println("Esperado: 6; Obtenido: " + l.siguienteCodigo());
    }

    private static void probarCancelar() throws Exception {
        System.out.println("==========PROBANDO CANCELAR==========");
        LlistaTreballs l = new LlistaTreballs(5);
        l.afegir(new Treball(1, "A01", "Martin", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 10, 0), 5, 100));
        l.afegir(new Treball(2, "A01", "Laura", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 12, 0), 2, 30));
        l.iniciarSiguiente("A01", LocalDateTime.of(2026, 12, 2, 9, 0));

        l.cancelar(2);
        System.out.println("Esperado: 1; Obtenido: " + l.getNumTrabajos());

        // ya esta en curso, deberia saltar
        try {
            l.cancelar(1);
            System.out.println("MAL: sin excepcion");
        } catch (EstadoTrabajoIncorrectoException e) {
            System.out.println("BIEN: excepcion");
        }
        // no existe
        try {
            l.cancelar(9);
            System.out.println("MAL: sin excepcion");
        } catch (TrabajoInexistenteException e) {
            System.out.println("BIEN: excepcion");
        }
    }

    private static void probarIniciarSiguiente() throws Exception {
        System.out.println("========== PROBANDO INICIARSIGUIENTE Y GETENCURSO==========");
        LlistaTreballs l = new LlistaTreballs(5);
        l.afegir(new Treball(1, "A01", "Martin", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 10, 0), 5, 100));
        l.afegir(new Treball(2, "A01", "Laura", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 12, 0), 2, 30));

        System.out.println("Esperado: null; Obtenido: " + l.getEnCurso("A01"));
        Treball t = l.iniciarSiguiente("A01", LocalDateTime.of(2026, 12, 2, 9, 0));
        System.out.println("Esperado: 1; Obtenido: " + t.getCodigo());
        System.out.println("Esperado: 1; Obtenido: " + l.getEnCurso("A01").getCodigo());

        // ya hay uno en curso
        try {
            l.iniciarSiguiente("A01", LocalDateTime.of(2026, 12, 2, 10, 0));
            System.out.println("MAL: sin excepcion");
        } catch (MaquinaSaturadaException e) {
            System.out.println("BIEN: excepcion");
        }
        // maquina sin trabajos
        try {
            l.iniciarSiguiente("B03", LocalDateTime.of(2026, 12, 2, 10, 0));
            System.out.println("MAL: sin excepcion");
        } catch (MaquinaVaciaException e) {
            System.out.println("BIEN: excepcion");
        }
    }

    private static void probarFinalizarEnCurso() throws Exception {
        System.out.println("=========PROBANDO FINALIZARENCURSO==========");
        LlistaTreballs l = new LlistaTreballs(5);
        l.afegir(new Treball(1, "A01", "Martin", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 10, 0), 5, 100));

        // no hay ninguno en curso
        try {
            l.finalizarEnCurso("A01", LocalDateTime.of(2026, 12, 2, 14, 0));
            System.out.println("MAL: sin excepcion");
        } catch (MaquinaVaciaException e) {
            System.out.println("BIEN: excepcion");
        }
        l.iniciarSiguiente("A01", LocalDateTime.of(2026, 12, 2, 9, 0));
        Treball t = l.finalizarEnCurso("A01", LocalDateTime.of(2026, 12, 2, 14, 0));
        System.out.println("Esperado: ACABADO; Obtenido: " + t.getEstado());
    }

    private static void probarPendientesMaquina() throws Exception {
        System.out.println("==========PROBANDO GETNUMPENDIENTESMAQUINA Y GETPENDIENTESDEMAQUINA==========");
        LlistaTreballs l = new LlistaTreballs(5);
        l.afegir(new Treball(1, "A01", "Martin", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 10, 0), 5, 100));
        l.afegir(new Treball(2, "A01", "Laura", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 12, 0), 2, 30));
        l.afegir(new Treball(3, "R01", "Laikita", Treball.Material.RESINA, LocalDateTime.of(2026, 12, 1, 11, 0), 3, 50));
        l.iniciarSiguiente("A01", LocalDateTime.of(2026, 12, 2, 9, 0));

        System.out.println("Esperado: 1; Obtenido: " + l.getNumPendientesMaquina("A01"));
        System.out.println("Esperado: 1; Obtenido: " + l.getPendientesDeMaquina("A01").getNumTrabajos());
        System.out.println("Esperado: 0; Obtenido: " + l.getNumPendientesMaquina("B03"));
    }

    private static void probarGetHorasRestantes() throws Exception {
        System.out.println("=========PROBANDO GETHORASRESTANTES==========");
        LlistaTreballs l = new LlistaTreballs(5);
        l.afegir(new Treball(1, "A01", "Martin", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 10, 0), 5, 100));
        l.afegir(new Treball(2, "A01", "Laura", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 12, 0), 3, 30));
        l.afegir(new Treball(3, "A01", "Laikita", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 14, 0), 2, 50));

        System.out.println("Esperado: 0.0; Obtenido: " + l.getHorasRestantes(1));
        System.out.println("Esperado: 8.0; Obtenido: " + l.getHorasRestantes(3));

        // no existe
        try {
            l.getHorasRestantes(9);
            System.out.println("MAL: sin excepcion");
        } catch (TrabajoInexistenteException e) {
            System.out.println("BIEN: excepcion");
        }
    }

    private static void probarPendientesUsuario() throws Exception {
        System.out.println("==========PROBANDO GETNUMPENDIENTESUSUARIO Y GETPENDIENTESDEUSUARIO==========");
        LlistaTreballs l = new LlistaTreballs(5);
        l.afegir(new Treball(1, "A01", "Martin", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 10, 0), 5, 100));
        l.afegir(new Treball(2, "R01", "Martin", Treball.Material.RESINA, LocalDateTime.of(2026, 12, 1, 11, 0), 2, 30));
        l.iniciarSiguiente("A01", LocalDateTime.of(2026, 12, 2, 9, 0));

        // el que esta en curso tambien cuenta
        System.out.println("Esperado: 2; Obtenido: " +l.getNumPendientesUsuario("Martin"));
        System.out.println("Esperado: 2; Obtenido: " +l.getPendientesDeUsuario("Martin").getNumTrabajos());
        System.out.println("Esperado: 0; Obtenido: " +l.getNumPendientesUsuario("Lucia"));
    }

    private static void probarAcabados() throws Exception {
        System.out.println("=========PROBANDO GETACABADOSENTRE, GETACABADOSUSUARIOMES, GETHORASUSOMAQUINA Y GETHORASUSOUSUARIO==========");
        LlistaTreballs l = new LlistaTreballs(5);
        l.afegir(new Treball(1, "A01", "Martin", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 10, 0), 5, 100));
        l.afegir(new Treball(2, "R01", "Laura", Treball.Material.RESINA, LocalDateTime.of(2026, 12, 1, 11, 0), 2, 30));
        l.iniciarSiguiente("A01", LocalDateTime.of(2026, 12, 2, 9, 0));
        l.finalizarEnCurso("A01", LocalDateTime.of(2026, 12, 2, 14, 0));
        LocalDateTime inicio = LocalDateTime.of(2026, 12, 1, 0, 0);
        LocalDateTime fin = LocalDateTime.of(2026, 12, 31, 23, 59);

        System.out.println("Esperado: 1; Obtenido: " + l.getAcabadosEntre(inicio, fin).getNumTrabajos());
        System.out.println("Esperado: 1; Obtenido: " + l.getAcabadosUsuarioMes("Martin", 12, 2026).getNumTrabajos());
        System.out.println("Esperado: 0; Obtenido: " + l.getAcabadosUsuarioMes("Martin", 11, 2026).getNumTrabajos());
        System.out.println("Esperado: 5.0; Obtenido: " + l.getHorasUsoMaquina("A01", inicio, fin));
        System.out.println("Esperado: 5.0; Obtenido: " + l.getHorasUsoUsuario("Martin"));
        System.out.println("Esperado: 0.0; Obtenido: " + l.getHorasUsoUsuario("Laura"));
    }
}