package tests;

import excepciones.CodigoRepetidoException;
import excepciones.ListaLlenaException;
import excepciones.MaquinaNoEncontradaException;

import maquinas.Maquina;
import maquinas.LlistaMaquines;
import maquinas.ImpressoraFilament;
import maquinas.ImpressoraResina;
import maquinas.TalladoraLaser;

public class ProvaLlistaMaquines {
    public static void main(String[] args) throws Exception {
        probarConstructor();
        probarAfegir();
        probarCercarPosicio();
        probarCercarMaquina();
        probarEliminar();
        probarGetters();
        probarFiltros();
        probarFiltroListaVacia();
    }

    /**
     * Crea una llista de màquines d'exemple
     * @return llista de màquines d'exemple
     * @throws Exception si hi ha un error al crear les màquines
     */
    private static LlistaMaquines listaEjemplo() throws Exception {
        LlistaMaquines l = new LlistaMaquines(10);
        l.afegirMaquina(new ImpressoraResina("R01", "Form 3", "Lab 2", 1000, 50));
        l.afegirMaquina(new ImpressoraFilament("A02", "Ender 3", "Lab 2", 220, 220, 250, 1.75));
        l.afegirMaquina(new TalladoraLaser("L01", "Trotec", "Lab 3", 60, 600, 400));
        l.afegirMaquina(new ImpressoraFilament("A01", "Prusa MK4", "Lab 1", 250, 210, 220, 1.75));
        return l;
    }

    private static void probarConstructor() {
        System.out.println("==========Probando constructor==========");
        LlistaMaquines l = new LlistaMaquines(3);
        System.out.println("Esperado: 0; Obtenido: " + l.getNumMaquines());
        try {
            new LlistaMaquines(0);
            System.out.println("MAL: sin excepcion");
        } 
        catch (IllegalArgumentException e) {
            System.out.println("BIEN: excepcion (capacidad 0)");
        }
    }

    private static void probarAfegir() throws Exception {
        System.out.println("==========Probando afegirMaquina==========");
        LlistaMaquines l = listaEjemplo();

        // debe quedar ordenada por codigo
        System.out.println("Esperado: 4; Obtenido: " + l.getNumMaquines());
        System.out.println("Esperado: A01; Obtenido: " + l.getMaquina(0).getId());
        System.out.println("Esperado: A02; Obtenido: " + l.getMaquina(1).getId());
        System.out.println("Esperado: L01; Obtenido: " + l.getMaquina(2).getId());
        System.out.println("Esperado: R01; Obtenido: " + l.getMaquina(3).getId());

        // codigo repetido
        try {
            l.afegirMaquina(new TalladoraLaser("A01", "Trotec", "Lab 3", 60, 600, 400));
            System.out.println("MAL: sin excepcion");
        } catch (CodigoRepetidoException e) {
            System.out.println("BIEN: excepcion (codigo repetido)");
        }
        System.out.println("Esperado: 4; Obtenido: " + l.getNumMaquines());

        // lista llena
        LlistaMaquines pequeña = new LlistaMaquines(1);
        pequeña.afegirMaquina(new TalladoraLaser("L01", "Trotec", "Lab 3", 60, 600, 400));
        System.out.println("Esperado: true; Obtenido: " + pequeña.esPlena());
        try {
            pequeña.afegirMaquina(new TalladoraLaser("L02", "Trotec", "Lab 3", 60, 600, 400));
            System.out.println("MAL: sin excepcion");
        } catch (ListaLlenaException e) {
            System.out.println("BIEN: excepcion (lista llena)");
        }
    }

    private static void probarCercarPosicio() throws Exception {
        System.out.println("==========Probando cercarPosicio y posicioInsercio==========");
        LlistaMaquines l = listaEjemplo();
        System.out.println("Esperado: 0; Obtenido: " + l.cercarPosicio("A01"));
        System.out.println("Esperado: 3; Obtenido: " + l.cercarPosicio("R01"));
        System.out.println("Esperado: -1; Obtenido: " + l.cercarPosicio("Z99"));
        System.out.println("Esperado: 0; Obtenido: " + l.posicioInsercio("A00"));
        System.out.println("Esperado: 4; Obtenido: " + l.posicioInsercio("Z99"));
    }

     private static void probarCercarMaquina() throws Exception {
        System.out.println("==========Probando cercarMaquina==========");
        LlistaMaquines l = listaEjemplo();
        System.out.println("Esperado: L01; Obtenido: " + l.cercarMaquina("L01").getId());
        // codigos que no existen: deberia devolver null en todos los casos
        System.out.println("Esperado: null; Obtenido: " + l.cercarMaquina("A00"));  // antes del primero
        System.out.println("Esperado: null; Obtenido: " + l.cercarMaquina("A015")); // entre dos
        System.out.println("Esperado: null; Obtenido: " + l.cercarMaquina("Z99"));  // despues del ultimo

        // con la lista llena, buscar un codigo que no esté en la lista no debe dar ArrayIndexOutOfBoundsException
        LlistaMaquines llena = new LlistaMaquines(1);
        llena.afegirMaquina(new TalladoraLaser("L01", "Trotec", "Lab 3", 60, 600, 400));
        try {
            System.out.println("Esperado: null; Obtenido: " + llena.cercarMaquina("Z99"));
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("MAL: ArrayIndexOutOfBoundsException en lista llena");
        }
    }

    private static void probarEliminar() throws Exception {
        System.out.println("==========Probando eliminarMaquina==========");
        LlistaMaquines l = listaEjemplo();

        l.eliminarMaquina("A02"); // en medio
        System.out.println("Esperado: 3; Obtenido: " + l.getNumMaquines());
        System.out.println("Esperado: L01; Obtenido: " + l.getMaquina(1).getId());

        l.eliminarMaquina("R01"); // el ultimo
        System.out.println("Esperado: 2; Obtenido: " + l.getNumMaquines());

        l.eliminarMaquina("A01"); // el primero
        System.out.println("Esperado: L01; Obtenido: " + l.getMaquina(0).getId());

        try {
            l.eliminarMaquina("A02"); // ya no existe
            System.out.println("MAL: sin excepcion");
        } catch (MaquinaNoEncontradaException e) {
            System.out.println("BIEN: excepcion (no existe)");
        }
        try {
            l.eliminarMaquina("Z99"); // no se encuentra en la lista
            System.out.println("MAL: sin excepcion");
        } catch (MaquinaNoEncontradaException e) {
            System.out.println("BIEN: excepcion (no se encuentra en la lista)");
        }
    }

    private static void probarGetters() throws Exception {
        System.out.println("==========Probando getters==========");
        LlistaMaquines l = new LlistaMaquines(2);
        System.out.println("Esperado: true; Obtenido: " + l.esBuida());
        System.out.println("Esperado: false; Obtenido: " + l.esPlena());

        l.afegirMaquina(new TalladoraLaser("L01", "Trotec", "Lab 3", 60, 600, 400));
        l.afegirMaquina(new TalladoraLaser("L02", "Trotec", "Lab 3", 60, 600, 400));
        System.out.println("Esperado: false; Obtenido: " + l.esBuida());
        System.out.println("Esperado: true; Obtenido: " + l.esPlena());

        try {
            l.getMaquina(2);
            System.out.println("MAL: sin excepcion");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("BIEN: excepcion (indice 2)");
        }
        try {
            l.getMaquina(-1);
            System.out.println("MAL: sin excepcion");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("BIEN: excepcion (indice -1)");
        }

        // getLlista devuelve una copia del tamano justo
        System.out.println("Esperado: 2; Obtenido: " + l.getLlista().length);
        Maquina[] llistaCopia = l.getLlista();
        llistaCopia[0] = null;
        System.out.println("Esperado: L01; Obtenido: " + l.getMaquina(0).getId());
    }

    private static void probarFiltros() throws Exception {
        System.out.println("==========Probando filtros==========");
        LlistaMaquines l = listaEjemplo();

        System.out.println("Esperado: 2; Obtenido: " + l.filtrarFilament().getNumMaquines());
        System.out.println("Esperado: 1; Obtenido: " + l.filtrarResina().getNumMaquines());
        System.out.println("Esperado: 1; Obtenido: " + l.filtrarLaser().getNumMaquines());
        System.out.println("Esperado: 2; Obtenido: " + l.filtrarPerLaboratori("Lab 2").getNumMaquines());
        System.out.println("Esperado: 0; Obtenido: " + l.filtrarPerLaboratori("Lab 9").getNumMaquines());
        // el filtrado conserva el orden
        System.out.println("Esperado: A01; Obtenido: " + l.filtrarFilament().getMaquina(0).getId());
        // la lista original no cambia
        System.out.println("Esperado: 4; Obtenido: " + l.getNumMaquines());
    }

    private static void probarFiltroListaVacia() {
        System.out.println("==========Probando filtro con lista vacia==========");
        LlistaMaquines vacia = new LlistaMaquines(5);
        try {
            System.out.println("Esperado: 0; Obtenido: " + vacia.filtrarFilament().getNumMaquines());
        } catch (IllegalArgumentException e) {
            System.out.println("MAL: excepcion al filtrar una lista vacia: " + e.getMessage());
        }
    }
}
