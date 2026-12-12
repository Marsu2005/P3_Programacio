package tests;

import excepciones.TrabajoNoValidoException;

import maquinas.Maquina;
import maquinas.ImpressoraFilament;
import maquinas.ImpressoraResina;
import maquinas.TalladoraLaser;
import trabajos.Treball;

public class ProvaMaquina {

    public static void main(String[] args) throws Exception {
        probarFilament();
        probarResina();
        probarLaser();
        probarHerencia();
    }

    /** Comprueba que validarTreball lanza TrabajoNoValidoException */
    /**
     * Método auxiliar para probar la validación de trabajos en una máquina. Se espera que se lance la exepción TrabajoNoValidoException.
     * @param m la máquina a probar
     * @param horas las horas del trabajo
     * @param cantidad la cantidad del trabajo
     * @param mat el material del trabajo
     * @param caso el caso de prueba
     */
    private static void esperaExcepcion(Maquina m, double horas, double cantidad, Treball.Material mat, String caso) {
        try {
            m.validarTreball(horas, cantidad, mat);
            System.out.println("MAL: sin excepcion (" + caso + ")");
        } catch (TrabajoNoValidoException e) {
            System.out.println("BIEN: excepcion (" + caso + ")");
        }
    }

    /** Comprueba que validarTreball NO lanza excepcion */
    /**
     * Método auxiliar para probar la validación de trabajos en una máquina. Se espera que no se lance ninguna excepción.
     * @param m la máquina a probar
     * @param horas las horas del trabajo
     * @param cantidad la cantidad del trabajo
     * @param mat el material del trabajo
     * @param caso el caso de prueba
     */
    private static void esperaValido(Maquina m, double horas, double cantidad, Treball.Material mat, String caso) {
        try {
            m.validarTreball(horas, cantidad, mat);
            System.out.println("BIEN: trabajo valido (" + caso + ")");
        } catch (TrabajoNoValidoException e) {
            System.out.println("MAL: excepcion inesperada (" + caso + "): " + e.getMessage());
        }
    }

    /**
     * Prueba de la clase ImpressoraFilament
     * Se comprueba que los métodos funcionan correctamente y que se lanzan las excepciones esperadas al validar trabajos no válidos.
     * Además, se prueba que el constructor lanza IllegalArgumentException al recibir valores no válidos.
     * Finalmente, se comprueba que el método toFitxer devuelve la cadena esperada.
     */
    private static void probarFilament() {
        System.out.println("==========Probando ImpressoraFilament==========");
        ImpressoraFilament f = new ImpressoraFilament("A01", "Prusa MK4", "Lab 1", 250, 210, 220, 1.75);

        // getters (heredados de Maquina y propios)
        System.out.println("Esperado: A01; Obtenido: " + f.getId());
        System.out.println("Esperado: Prusa MK4; Obtenido: " + f.getModel());
        System.out.println("Esperado: Lab 1; Obtenido: " + f.getLaboratori());
        System.out.println("Esperado: 1.75; Obtenido: " + f.getDiametreFilament());
        System.out.println("Esperado: 1.1550000E7; Obtenido: " + f.getVolum());

        // coste: 5h * 1.5 + 100g * 0.05 = 12.5
        System.out.println("Esperado: 12.5; Obtenido: " + f.calcularCost(5, 100));
        System.out.println("Esperado: 0.0; Obtenido: " + f.calcularCost(0, 0));
        System.out.println("Esperado: 24.0; Obtenido: " + f.getDuradaMaxima());

        // validarTreball
        esperaValido(f, 5, 100, Treball.Material.FILAMENTO, "caso normal");
        esperaValido(f, 24, 100, Treball.Material.FILAMENTO, "limite: 24h");
        esperaExcepcion(f, 25, 100, Treball.Material.FILAMENTO, "mas de 24h");
        esperaExcepcion(f, 0, 100, Treball.Material.FILAMENTO, "0 horas");
        esperaExcepcion(f, 5, 0, Treball.Material.FILAMENTO, "cantidad 0");
        esperaExcepcion(f, 5, 100, Treball.Material.RESINA, "material incorrecto");

        // Constructor con valores incorrectos
        try {
            new ImpressoraFilament("F01", "Prusa MK4", "Lab1", 0, 220.0, 210.0, 1.75);
            System.out.println("MAL: sin excepcion (amplada 0)");
        } catch (IllegalArgumentException e) {
            System.out.println("BIEN: excepcion (amplada 0)");
        }
        try {
            new ImpressoraFilament("F01", "Prusa MK4", "Lab1", 210.0, -1, 220.0, 1.75);
            System.out.println("MAL: sin excepcion (profunditat negativa)");
        } catch (IllegalArgumentException e) {
            System.out.println("BIEN: excepcion (profunditat negativa)");
        }
        try {
            new ImpressoraFilament("F01", "Prusa MK4", "Lab1", 220.0, 220.0, 0, 1.75);
            System.out.println("MAL: sin excepción (altura 0)");
        } catch (IllegalArgumentException e) {
            System.out.println("BIEN: excepcion (altura 0)");
        }
        try {
            new ImpressoraFilament("F01", "Prusa MK4", "Lab1", 260.0, 250.0, 220.0, -2);
            System.out.println("MAL: sin excepción (diametreFilament negatiu)");
        } catch (IllegalArgumentException e) {
            System.out.println("BIEN: excepción (diametreFilament negatiu)");
        }

        System.out.println("Esperado: ImpressoraFilament;A01;Prusa MK4;Lab 1;250.0;210.0;220.0;1.75");
        System.out.println("Obtenido: " + f.toFitxer());
        System.out.println(f);
    }

    /**
     * Prueba de la clase ImpressoraResina
     * Se comprueba que los métodos funcionan correctamente y que se lanzan las excepciones esperadas al validar trabajos no válidos.
     * Además, se prueba que el constructor lanza IllegalArgumentException al recibir valores no válidos.
     * Finalmente, se comprueba que el método toFitxer devuelve la cadena esperada.
     */
    private static void probarResina() {
        System.out.println("==========Probando ImpressoraResina==========");
        ImpressoraResina r = new ImpressoraResina("R01", "Form 3", "Lab 2", 1000, 50);

        System.out.println("Esperado: R01; Obtenido: " + r.getId());
        System.out.println("Esperado: 1000.0; Obtenido: " + r.getCapacidadTanque());
        System.out.println("Esperado: 50.0; Obtenido: " + r.getResolucion());

        // coste: 2h * 2.5 + 30ml * 0.15 = 9.5
        System.out.println("Esperado: 9.5; Obtenido: " + r.calcularCost(2, 30));
        System.out.println("Esperado: 12.0; Obtenido: " + r.getDuradaMaxima());

        esperaValido(r, 2, 30, Treball.Material.RESINA, "caso normal");
        esperaValido(r, 12, 1000, Treball.Material.RESINA, "limites: 12h y tanque lleno");
        esperaExcepcion(r, 13, 30, Treball.Material.RESINA, "mas de 12h");
        esperaExcepcion(r, 0, 30, Treball.Material.RESINA, "0 horas");
        esperaExcepcion(r, 2, 0, Treball.Material.RESINA, "cantidad 0");
        esperaExcepcion(r, 2, 1500, Treball.Material.RESINA, "supera capacidad del tanque");
        esperaExcepcion(r, 2, 30, Treball.Material.FILAMENTO, "material incorrecto");

        // Constructor con valores no validos
        try {
            new ImpressoraResina("R02", "Form 3", "Lab 2", 0, 50);
            System.out.println("MAL: sin excepcion (capacidad 0)");
        } catch (IllegalArgumentException e) {
            System.out.println("BIEN: excepcion (capacidad 0)");
        }
        try {
            new ImpressoraResina("R02", "Form 3", "Lab 2", 1000, -5);
            System.out.println("MAL: sin excepcion (resolucion negativa)");
        } catch (IllegalArgumentException e) {
            System.out.println("BIEN: excepcion (resolucion negativa)");
        }

        // el nombre del tipo debe coincidir con el que lee LlistaMaquines.carregarFitxer
        System.out.println("Esperado: ImpressoraResina;R01;Form 3;Lab 2;1000.0;50.0");
        System.out.println("Obtenido: " + r.toFitxer());
        System.out.println(r);
    }

    /**
     * Prueba de la clase TalladoraLaser
     * Se comprueba que los métodos funcionan correctamente y que se lanzan las excepciones esperadas al validar trabajos no válidos.
     * Además, se prueba que el constructor lanza IllegalArgumentException al recibir valores no válidos.
     * Finalmente, se comprueba que el método toFitxer devuelve la cadena esperada.
     */
    private static void probarLaser() {
        System.out.println("==========Probando TalladoraLaser==========");
        TalladoraLaser l = new TalladoraLaser("L01", "Trotec", "Lab 3", 60, 600, 400);

        System.out.println("Esperado: L01; Obtenido: " + l.getId());
        System.out.println("Esperado: 60.0; Obtenido: " + l.getPotencia());
        System.out.println("Esperado: 600.0; Obtenido: " + l.getAnchura());
        System.out.println("Esperado: 400.0; Obtenido: " + l.getProfundidad());
        System.out.println("Esperado: 240000.0; Obtenido: " + l.getArea());

        // el material no se cobra: 2h * 15 = 30, da igual la cantidad
        System.out.println("Esperado: 30.0; Obtenido: " + l.calcularCost(2, 0));
        System.out.println("Esperado: 30.0; Obtenido: " + l.calcularCost(2, 999));
        System.out.println("Esperado: 2.0; Obtenido: " + l.getDuradaMaxima());

        esperaValido(l, 1, 0, Treball.Material.NINGUNO, "caso normal");
        esperaValido(l, 2, 0, Treball.Material.NINGUNO, "limite: 2h");
        esperaExcepcion(l, 3, 0, Treball.Material.NINGUNO, "mas de 2h");
        esperaExcepcion(l, 0, 0, Treball.Material.NINGUNO, "0 horas");
        esperaExcepcion(l, 1, 0, Treball.Material.FILAMENTO, "material incorrecto");

        try {
            new TalladoraLaser("L02", "Trotec", "Lab 3", 0, 600, 400);
            System.out.println("MAL: sin excepcion (potencia 0)");
        } catch (IllegalArgumentException e) {
            System.out.println("BIEN: excepcion (potencia 0)");
        }
        try {
            new TalladoraLaser("L02", "Trotec", "Lab 3", 60, 600, 0);
            System.out.println("MAL: sin excepcion (profundidad 0)");
        } catch (IllegalArgumentException e) {
            System.out.println("BIEN: excepcion (profundidad 0)");
        }

        System.out.println("Esperado: TalladoraLaser;L01;Trotec;Lab 3;60.0;600.0;400.0");
        System.out.println("Obtenido: " + l.toFitxer());
        System.out.println(l);
    }

    /**
     * Maquina es abstracta: se prueba que cada subclase responde con su propio comportamiento.
     * Método para probar la herencia y el comportamiento polimórfico de las subclases de Maquina.
     * Se crean instancias de cada subclase y se comprueba que el método calcularCost devuelve los valores esperados.
     */
    private static void probarHerencia() {
        System.out.println("==========Pobando Herencia (Maquina)==========");
        Maquina[] maquinas = {
            new ImpressoraFilament("A01", "Prusa MK4", "Lab 1", 250, 210, 220, 1.75),
            new ImpressoraResina("R01", "Form 3", "Lab 2", 1000, 50),
            new TalladoraLaser("L01", "Trotec", "Lab 3", 60, 600, 400)
        };
        // mismas horas (2) y misma cantidad (30) para las tres
        // filamento: 2*1.5 + 30*0.05 = 4.5 ; resina: 2*2.5 + 30*0.15 = 9.5 ; laser: 2*15 = 30
        double[] esperados = {4.5, 9.5, 30.0};
        for (int i = 0; i < maquinas.length; i++) {
            System.out.println(maquinas[i].getId() + " Esperado: " + esperados[i]
                    + "; Obtenido: " + maquinas[i].calcularCost(2, 30));
        }
    }
}