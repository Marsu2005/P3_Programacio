package jocproves;

import java.time.LocalDateTime;

import excepciones.*;
import maquinas.ImpressoraFilament;
import maquinas.LlistaMaquines;
import maquinas.Maquina;
import trabajos.LlistaTreballs;
import trabajos.Treball;
import usuarios.*;

public class ProvaProgramaGeneral {

    static LlistaMaquines lm = new LlistaMaquines(100);
    static LlistaUsuaris lu = new LlistaUsuaris();
    static LlistaTreballs lt = new LlistaTreballs(1000);
    static LocalDateTime hoy = LocalDateTime.of(2026, 12, 5, 10, 0);   // data fixa

    public static void main(String[] args) throws Exception {
        pruebaCargar();
        pruebaFechas();
        pruebaListas();
        pruebaNuevaMaquina();
        pruebaInfoMaquina();
        pruebaInfoUsuario();
        pruebaPendientes();
        pruebaFacturas();
        pruebaRecaudacion();
        pruebaHorasMaquinas();
        pruebaMasHoras();

        // estas al final que cambian las listas
        pruebaEnviar();
        pruebaCancelar();
        pruebaIniciarFinalizar();
    }

    static double dosDec(double num) {
        return Math.round(num * 100) / 100.0;
    }


    static void pruebaCargar() throws Exception {
        System.out.println("---- Carga de ficheros ----");
        lm.carregarFitxer("maquinas.txt");
        lu.carregarFitxer("usuarios.txt");
        lt.cargar("trabajos.dat");

        System.out.println("maquinas: " + lm.getNumMaquines() + " (tienen que ser 12)");
        System.out.println("usuarios: " + lu.getNumUsuaris() + " (tienen que ser 6)");
        System.out.println("trabajos: " + lt.getNumTrabajos() + "  (tienen que ser 31)");

        // comprovar que tots els treballs tenen maquina i usuari
        int errores = 0;
        for (int i = 0; i < lt.getNumTrabajos(); i++) {
            Treball t = lt.getTrabajo(i);
            boolean maqOk = lm.cercarMaquina(t.getIdMaquina()) != null;
            boolean userOk = lu.existeix(t.getIdUsuario());
            if (!maqOk || !userOk)
                errores++;
        }
        System.out.println("trabajos con datos incorrectos: " + errores + " (deberia ser 0)");
    }

    static void pruebaFechas() {
        System.out.println("\n---- Opcion 1 - fecha ----");
        LocalDateTime fecha = LocalDateTime.parse("05/12/2026 10:00", Treball.FORMATO);
        System.out.println(fecha.format(Treball.FORMATO) + "  <- deberia ser 05/12/2026 10:00");
        try {
            LocalDateTime.parse("32/13/2026 10:00", Treball.FORMATO);
            System.out.println("ERROR: ha aceptado una fecha incorrecta");
        } catch (Exception e) {
            System.out.println("ok, fecha incorrecta rechazada");
        }
    }

    static void pruebaListas() {
        System.out.println("\n---- Opcion 2 - listas ----");
        System.out.println("filamento: " + lm.filtrarFilament().getNumMaquines() + " / 4");
        System.out.println("resina: " + lm.filtrarResina().getNumMaquines() + " / 4");
        System.out.println("laser: " + lm.filtrarLaser().getNumMaquines() + "/ 4");

        System.out.println("estudiantes: " + lu.getUsuarisPerTipus(Estudiant.TIPUS).length + " / 2");
        System.out.println("investigadores:" + lu.getUsuarisPerTipus(Investigador.TIPUS).length + " / 2");
        System.out.println("empresas: " + lu.getUsuarisPerTipus(Empresa.TIPUS).length + " / 2");
    }

    static void pruebaNuevaMaquina() throws Exception {
        System.out.println("\n---- Opciones 3-5 - anadir maquina ----");
        ImpressoraFilament prusa = new ImpressoraFilament("F05", "Prusa XL", "Lab3", 360.0, 360.0, 360.0, 1.75);
        lm.afegirMaquina(prusa);
        System.out.println("ahora hay " + lm.getNumMaquines() + " maqinas (13)");

        // F01 ja existeix
        try {
            lm.afegirMaquina(new ImpressoraFilament("F01", "Repetida", "Lab1", 200.0, 200.0, 200.0, 1.75));
            System.out.println("ERROR: deja meter un codigo repetido");
        } catch (CodigoRepetidoException e) {
            System.out.println("ok, codigo repetido");
        }
    }

    static void pruebaInfoMaquina() throws Exception {
        System.out.println("\n---- Opcion 6 - detalle maquina ----");
        System.out.println("en curso F01: " + lt.getEnCurso("F01").getCodigo() + " (1)");
        System.out.println("pendientes F01: " + lt.getNumPendientesMaquina("F01") + " (3)");


        // horas que faltan
        System.out.println("horas trabajo 2: " + lt.getHorasRestantes(2) + " (2.0)");
        System.out.println("horas trabajo 3: " + lt.getHorasRestantes(3) + " (5.0)");
        System.out.println("horas trabajo 4: " + lt.getHorasRestantes(4) + " (6.0)");
        System.out.println("horas trabajo 15: " + lt.getHorasRestantes(15) + " (3.0)");
        System.out.println("horas trabajo 10: " +lt.getHorasRestantes(10) + " (1.0)");
        System.out.println("en curso R02: " + lt.getEnCurso("R02") + " (null)");
        System.out.println("pendientes F04: " + lt.getNumPendientesMaquina("F04") + " (0)");
        System.out.println("buscar X99: " + lm.cercarMaquina("X99") + "  (null)");
    }

    static void pruebaInfoUsuario() throws Exception {
        System.out.println("\n---- Opcion 7 - detalle usuario ----");
        System.out.println("laura: " + lt.getPendientesDeUsuario("laura").getNumTrabajos() + " pendientes (2)");
        System.out.println("protomarta: " + lt.getPendientesDeUsuario("protomarta").getNumTrabajos() + " pendietes (3)");
        System.out.println("makerco: " + lt.getPendientesDeUsuario("makerco").getNumTrabajos() + " pendientes (2)");

        // xavi encara no esta
        try {
            lu.cercar("xavi");
            System.out.println("ERROR: encuentra un usuario que no existe");
        } catch (LlistaUsuarisElementNoTrobat e) {
            System.out.println("ok, usuario no encontrado");
        }
    }
    static void pruebaPendientes() throws Exception {
        System.out.println("\n---- Opcion 12 - pendientes del taller ----");
        LlistaTreballs p = lt.getPendientes();
        System.out.println("total pendientes: " + p.getNumTrabajos() + " (15)");
        System.out.println("dias espera 1: " + lt.buscarTrabajo(1).getDiasEspera(hoy) + " (4)");
        System.out.println("dias espera 3: " + lt.buscarTrabajo(3).getDiasEspera(hoy) + " (3)");
        System.out.println("dias espera 11: " + lt.buscarTrabajo(11).getDiasEspera(hoy) + " (8)");
    }

    // total de la facutra de un usuario
    static double factura(String alias, int mes, int anyo) throws Exception {
        LlistaTreballs lista = lt.getAcabadosUsuarioMes(alias, mes, anyo);
        Usuari usu = lu.cercar(alias);
        double suma = 0;
        for (int i = 0; i < lista.getNumTrabajos(); i++) {
            Treball t = lista.getTrabajo(i);
            Maquina m = lm.cercarMaquina(t.getIdMaquina());
            suma = suma + t.calcularImporte(m, usu);
        }
        return dosDec(suma);
    }

    static void pruebaFacturas() throws Exception {
        System.out.println("\n---- Opcion 13 - factura mensual ----");
        System.out.println("trabajos anna nov: " + lt.getAcabadosUsuarioMes("anna", 11, 2026).getNumTrabajos() + " (3)");
        System.out.println("anna 11/2026: " + factura("anna", 11, 2026) + " (48.5)");
        System.out.println("laura 11/2026: " + factura("laura", 11, 2026) + " (18.75)");
        System.out.println("protomarta 11/2026: " + factura("protomarta", 11, 2026) + " (64.35)");
        System.out.println("pere 12/2026: " + factura("pere", 12, 2026) + " (11.25)");
        System.out.println("makerco 11/2026: " + factura("makerco", 11, 2026) + " (0.0)");
    }

    static void pruebaRecaudacion() throws Exception {
        System.out.println("\n---- Opcion 14 - recaudacion noviembre ----");
        LocalDateTime desde = LocalDateTime.of(2026, 11, 1, 0, 0);
        LocalDateTime hasta = LocalDateTime.of(2026, 11, 30, 23, 59);
        LlistaTreballs acabados = lt.getAcabadosEntre(desde, hasta);

        double fil = 0, res = 0, las = 0;
        double est = 0, inv = 0, emp = 0;
        for (int i = 0; i < acabados.getNumTrabajos(); i++) {
            Treball t = acabados.getTrabajo(i);
            Usuari u = lu.cercar(t.getIdUsuario());
            double imprt = t.calcularImporte(lm.cercarMaquina(t.getIdMaquina()), u);

            if (t.getMaterial() == Treball.Material.FILAMENTO) {
                fil += imprt;
            } else if (t.getMaterial() == Treball.Material.RESINA) {
                res += imprt;
            } else {
                las += imprt;
              }
            // per tipus d'usuari
            String tipo = u.getTipus();
            if (tipo.equals(Estudiant.TIPUS)) est += imprt;
            else if (tipo.equals(Investigador.TIPUS)) inv += imprt;
            else emp += imprt;

        }

        System.out.println("acabados: " + acabados.getNumTrabajos() + " (13)");
        System.out.println("filamento " + dosDec(fil) + " | resina " + dosDec(res) + " | laser " + dosDec(las));
        System.out.println("  esperado: 45.75 | 76.35 | 69.75");
        System.out.println("estudiantes " + dosDec(est) + " | investigadores " + dosDec(inv) + " | empresas " + dosDec(emp));
        System.out.println("  esperado: 32.5 | 95.0 | 64.35");
        System.out.println("TOTAL: " + dosDec(fil + res + las) + " (191.85)");
    }

    static void pruebaHorasMaquinas() {
        System.out.println("\n---- Opcion 15 - horas de uso ----");
        LocalDateTime a = LocalDateTime.of(2026, 11, 1, 0, 0);
        LocalDateTime b = LocalDateTime.of(2026, 11, 30, 23, 59);
        System.out.println("noviembre:");
        System.out.println("  F01 " + lt.getHorasUsoMaquina("F01", a, b) + " (6.0)");
        System.out.println("  F02 " + lt.getHorasUsoMaquina("F02", a, b) + " (8.0)");
        System.out.println("  R01 " + lt.getHorasUsoMaquina("R01", a, b) + " (7.0)");
        System.out.println(" L02 " + lt.getHorasUsoMaquina("L02", a, b) + " (2.5)");
        System.out.println("  F04 " + lt.getHorasUsoMaquina("F04", a, b) + " (0.0)");

        a = LocalDateTime.of(2026, 12, 1, 0, 0);
        b = LocalDateTime.of(2026, 12, 31, 23, 59);
        System.out.println("diciembre:");
        System.out.println("  F02 " + lt.getHorasUsoMaquina("F02", a, b) + " (8.0)");
        System.out.println("  L01 " + lt.getHorasUsoMaquina("L01", a, b) + " (1.5)");
    }

    static String elQueMas(String tipo) {
        Usuari[] lista = lu.getUsuarisPerTipus(tipo);
        String alias = null;
        double max = -1;
        for (int k = 0; k < lista.length; k++) {
            double h = lt.getHorasUsoUsuario(lista[k].getAlies());
            if (h > max) {
                max = h;
                alias = lista[k].getAlies();
            }
        }
        return alias + " (" + max + " h)";
    }

    static void pruebaMasHoras() {
        System.out.println("\n---- Opcion 16 - usuario con mas horas ----");
        System.out.println("estudiante: " + elQueMas(Estudiant.TIPUS) + "  -> laura (8.0 h)");
        System.out.println("investigador: " + elQueMas(Investigador.TIPUS) + " -> joan (12.0 h)");
        System.out.println("empresa: " + elQueMas(Empresa.TIPUS) + "  -> protomarta (6.5 h)");
    }


    static void pruebaEnviar() throws Exception {
        System.out.println("\n---- Opcion 8 - enviar trabajo ----");

        Usuari laura = lu.cercar("laura");
        Usuari Protomarta = lu.cercar("protomarta");
        System.out.println("laura llena? " + (lt.getNumPendientesUsuario("laura") >= laura.getMaxPendents()) + " (true)");
        System.out.println("protomarta llena? " + (lt.getNumPendientesUsuario("protomarta") >= Protomarta.getMaxPendents()) + " (true)");

        try {
            lm.cercarMaquina("R03").validarTreball(2, 400, Treball.Material.RESINA);
            System.out.println("ERROR: R03 acepta 400");
        } catch (TrabajoNoValidoException e) {
            System.out.println("ok R03 rechaza el trabjo");
        }
        // material incorrecte
        try {
            lm.cercarMaquina("F02").validarTreball(2, 50, Treball.Material.RESINA);
            System.out.println("F02 acepta resina??");
        } catch (TrabajoNoValidoException e) {
            System.out.println("ok F02 no acepta resina");
        }
        try {
            lm.cercarMaquina("L03").validarTreball(3, 0, Treball.Material.NINGUNO);
            System.out.println("ERROR: L03 acepta 3h");
        } catch (TrabajoNoValidoException e) {
            System.out.println("bien, L03 da excepcion");
        }

        // este si q tiene que entrar
        Maquina r01 = lm.cercarMaquina("R01");
        r01.validarTreball(2, 100, Treball.Material.RESINA);
        Treball t1 = new Treball(lt.siguienteCodigo(), "R01", "joan", Treball.Material.RESINA, hoy, 2, 100);
        lt.afegir(t1);
        System.out.println("num trabajos: " + lt.getNumTrabajos() + " (32)");
        System.out.println("horas hasta empezar: " + lt.getHorasRestantes(t1.getCodigo()) + " (7.0)");
        System.out.println("importe: " + dosDec(t1.calcularImporte(r01, lu.cercar("joan"))) + " (20.0)");

        // usuari nou
        lu.afegir(new Estudiant("xavi", "Xavi Ferre", "xavi.ferre@estudiants.urv.cat", "Grau en Enginyeria Informatica", 2024));
        Treball tt = new Treball(lt.siguienteCodigo(), "L01", "xavi", Treball.Material.NINGUNO, hoy, 1, 0);
        lt.afegir(tt);
        System.out.println("num usuarios: " + lu.getNumUsuaris() + " (7)");
        System.out.println("horas hasta empezar: " + lt.getHorasRestantes(tt.getCodigo()) + "  (0.0)");
        System.out.println("importe: " + dosDec(tt.calcularImporte(lm.cercarMaquina("L01"), lu.cercar("xavi"))) + " (7.5)");
    }

    static void pruebaCancelar() throws Exception {
        System.out.println("\n---- Opcion 9 - cancelar ----");
        lt.cancelar(14);
        System.out.println("buscar 14 despues de cancelar: " + lt.buscarTrabajo(14) + " (null)");
        System.out.println("el 15 sube en la cola: " + lt.getHorasRestantes(15) + "h (1.0)");

        // 13 y 16 no se pueden cancelar
        try {
            lt.cancelar(13);
            System.out.println("ERROR: ha cancelado el 13");
        } catch (EstadoTrabajoIncorrectoException e) {
            System.out.println("ok, el 13 no se puede cancelar");
        }
        try {
            lt.cancelar(16);
            System.out.println("ERROR: ha cancelado el 16");
        } catch (EstadoTrabajoIncorrectoException e) {
            System.out.println("el 16 tampoco, bien");
        }

        try {
            lt.cancelar(99);
            System.out.println("ERROR: ha cancelado uno que no existe");
        } catch (TrabajoInexistenteException e) {
            System.out.println("ok, el 99 no exsite");
        }
    }

    static void pruebaIniciarFinalizar() throws Exception {
        System.out.println("\n---- Opciones 10 y 11 - iniciar / finalizar ----");
        Treball iniciado = lt.iniciarSiguiente("R02", hoy);
        System.out.println("iniciado en R02: " + iniciado.getCodigo() + " (29)");

        try {
            lt.iniciarSiguiente("F01", hoy);   // ja en te un
            System.out.println("ERROR: F01 inicia dos a la vez");
        } catch (MaquinaSaturadaException e) {
            System.out.println("ok, F01 ocupada");
        }
        try {
            lt.iniciarSiguiente("F04", hoy);
            System.out.println("ERROR: F04 inicia algo sin cola");
        } catch (MaquinaVaciaException e) {
            System.out.println("ok, F04 sin trabajos");
        }
        System.out.println("finalizado en F01: " + lt.finalizarEnCurso("F01", hoy).getCodigo() + " (1)");
        System.out.println("siguiente en F01: " + lt.iniciarSiguiente("F01", hoy).getCodigo() + "  (2)");

        try {
            lt.finalizarEnCurso("F02", hoy);
            System.out.println("ERROR: finaliza en F02 sin nada en curso");
        } catch (MaquinaVaciaException e) {
            System.out.println("F02 vacia ok");
        }
    }
}