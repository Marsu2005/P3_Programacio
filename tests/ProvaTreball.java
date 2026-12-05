package tests;

import java.time.LocalDateTime;

import excepciones.EstadoTrabajoIncorrectoException;
import maquinas.ImpressoraFilament;
import maquinas.Maquina;
import trabajos.Treball;
import usuarios.Estudiant;
import usuarios.Usuari;

public class ProvaTreball {

    public static void main(String[] args) throws Exception {
        
        probarIniciar();
        probarFinalizar();
        probarEstados();
        probarEsDeMaquina();
        probarEsDeUsuario();
        probarAcabadoEntre();
        probarAcabadoAlMes();
        probarGetDiasEspera();
        probarCalcularImporte();
    }



    private static void probarIniciar() throws Exception {
        System.out.println("==========PROBANDO INICIAR==========");
        Treball trabajo = new Treball(1, "A01", "Martin", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 10, 0), 5, 100);

        trabajo.iniciar(LocalDateTime.of(2026, 12, 2, 9, 0));
        System.out.println("Esperado: EN_CURSO; Obtenido: " + trabajo.getEstado());

        // ya esta en curso, deberia saltar
        try {
            trabajo.iniciar(LocalDateTime.of(2026, 12, 3, 9, 0));
            System.out.println("MAL: sin excepcion");
        } catch (EstadoTrabajoIncorrectoException e) {
            System.out.println("BIEN: excepcion");
        }
    }

    private static void probarFinalizar() throws Exception {
        System.out.println("==========PROBANDO FINALIZAR==========");
        Treball t = new Treball(1, "A01", "Martin", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 10, 0), 5, 100);

        try {
            t.finalizar(LocalDateTime.of(2026, 12, 2, 14, 0));
            System.out.println("MAL: sin excepcion");
        } catch (EstadoTrabajoIncorrectoException e) {
            System.out.println("BIEN: excepcion");
        }

        t.iniciar(LocalDateTime.of(2026, 12, 2, 9, 0));
        t.finalizar(LocalDateTime.of(2026, 12, 2, 14, 30));
        System.out.println("Esperado: ACABADO; Obtenido: " + t.getEstado());
    }

    private static void probarEstados() throws Exception {
        System.out.println("==========PROBANDO ESTAPENDIENTE, ESTAENESPERA, ESTAENCURSO Y ESTAACABADO==========");
        Treball t = new Treball(1, "A01", "Laikita", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 10, 0), 5, 100);
        System.out.println("Esperado: true; Obtenido: " + t.estaEnEspera());

        t.iniciar(LocalDateTime.of(2026, 12, 2, 9, 0));
        System.out.println("Esperado: true; Obtenido: " + t.estaPendiente());
        System.out.println("Esperado: true; Obtenido: " + t.estaEnCurso());

        t.finalizar(LocalDateTime.of(2026, 12, 2, 14, 0));
        System.out.println("Esperado: true; Obtenido: " + t.estaAcabado());
    }

    private static void probarEsDeMaquina() {
        System.out.println("==========PROBANDO ESDEMAQUINA==========");
        Treball t = new Treball(1, "A01", "santi R.", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 10, 0), 5, 100);

        System.out.println("Esperado: true; Obtenido: " + t.esDeMaquina("A01"));
        System.out.println("Esperado: false; Obtenido: " + t.esDeMaquina("B03"));
    }

    private static void probarEsDeUsuario() {
        System.out.println("=========PROBANDO ESDEUSUARIO==========");
        Treball t = new Treball(1, "A01", "Martin", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 10, 0), 5, 100);

        System.out.println("Esperado: true; Obtenido: " + t.esDeUsuario("Martin"));

        System.out.println("Epserado: false; Obtenido: " + t.esDeUsuario("Lucia"));
    }

    private static void probarAcabadoEntre() throws Exception {
        System.out.println("==========PROBANDO ACABADOENTRE==========");
        Treball t = new Treball(1, "A01", "Martin", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 10, 0), 5, 100);
        LocalDateTime inicio = LocalDateTime.of(2026, 12, 1, 0, 0);
        LocalDateTime fin = LocalDateTime.of(2026, 12, 31, 23, 59);

        // todavia no ha acabado
        System.out.println("Esperado: false; Obtenido: " + t.acabadoEntre(inicio, fin));

        t.iniciar(LocalDateTime.of(2026, 12, 2, 9, 0));
        t.finalizar(LocalDateTime.of(2026, 12, 2, 14, 0));
        System.out.println("Esperado: true; Obtenido: " + t.acabadoEntre(inicio, fin));
        System.out.println("Esperado: false; Obtenido: " + t.acabadoEntre(LocalDateTime.of(2027, 1, 1, 0, 0), LocalDateTime.of(2027, 1, 31, 23, 59)));
    }

    private static void probarAcabadoAlMes() throws Exception {
        System.out.println("==========PROBANDO ACABADOALMES==========");
        Treball t = new Treball(1, "A01", "Martin", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 10, 0), 5, 100);
        t.iniciar(LocalDateTime.of(2026, 12, 2, 9, 0));
        t.finalizar(LocalDateTime.of(2026, 12, 2, 14, 0));

        System.out.println("Esperado: true; Obtenido: " +t.acabadoAlMes(12, 2026));
        System.out.println("Esperado: false; Obtenido: " +t.acabadoAlMes(11, 2026));
    }

    private static void probarGetDiasEspera() {
        System.out.println("==========PROBANDO GETDÍASESPERA==========");
        Treball t = new Treball(1, "A01", "auronplay", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 10, 0), 5, 100);

        System.out.println("Esperado: 5; Obtenido: " +t.getDiasEspera(LocalDateTime.of(2026, 12, 6, 10, 0)));

        // fecha anterior a la solicitud
        try {
            t.getDiasEspera(LocalDateTime.of(2026, 11, 30, 9, 0));
            System.out.println("MAL: sin excepcion");
        } catch (IllegalArgumentException e) {
            System.out.println("BIEN: excepcion");
        }
    }

    private static void probarCalcularImporte() {
        System.out.println("==========PROBANDO CALCULARCOSTE Y CALCULARIMPORTE==========");
        Maquina impresora = new ImpressoraFilament("A01", "Prusa MK4", "Lab 1", 250, 210, 220, 1.75);
        Maquina impresora2 = new ImpressoraFilament("A02", "Prusa MK4", "Lab 1", 250, 210, 220, 1.75);
        Usuari estudiante = new Estudiant("Martin", "Martin Garcia", "martin@urv.cat", "GEI", 2024);
        Treball t = new Treball(1, "A01", "Martin", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 10, 0), 5, 100);

        System.out.println("Esperado: 12.5; Obtenido: " + t.calcularCoste(impresora));
        System.out.println("Esperado: 6.25; Obtenido: " + t.calcularImporte(impresora, estudiante));

        // la impresora no es la del trabajo
        try {
            t.calcularCoste(impresora2);
            System.out.println("MAL: sin excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("BIEN: excepcion");
        }
    }
}