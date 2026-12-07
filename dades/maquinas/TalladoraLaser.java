package maquinas;

import excepciones.TrabajoNoValidoException;
import trabajos.Treball;    

/**
 * Clase TalladoraLaser que representa una máquina de corte por láser.
 * Hereda de la clase Maquina y añade atributos específicos para este tipo de máquina.
 */
public class TalladoraLaser extends Maquina {
    private static final int DURADA_MAXIMA = 2;        // horas
    private static final double PREU_HORA = 15;        // €/hora

    private double potencia;    // W
    private double anchura;     // mm
    private double profundidad;  // mm

    /**
     * Constructor de la clase TalladoraLaser
     * @param id código único de la talladora
     * @param model modelo de la talladora
     * @param lab laboratorio donde se encuentra la talladora
     * @param potencia potencia del láser en W
     * @param anchura anchura del área de trabajo en mm
     * @param profundidad profundiadad del área de trabajo en mm
     * @throws IllegalArgumentException si la potencia o las medidas no son mayores a 0
     */

    public TalladoraLaser(String id, String model, String lab, double potencia, double anchura, double profundiadad) {
        super(id, model, lab);
        // Se comprueba que los valores de la potencia, anchura y la profundidad sean válidos
        if (potencia <= 0 || anchura <= 0 || profundiadad <= 0) throw new IllegalArgumentException("La capacidad del tanque y la resolución deben ser mayores a 0.");
        this.potencia = potencia;
        this.anchura = anchura;
        this.profundidad = profundiadad;
    }
    
    /**
     * Getters de la clase TalladoraLaser
     * @return potencia, anchura y profundidad del área de trabajo de la talladora
     */
    public double getPotencia() { return potencia; }
    public double getAnchura() { return anchura; }
    public double getProfundidad() { return profundidad; }
 
    /**
     * Método para calcular el área de trabajo de la talladora en mm cuadrados
     * @return
     */
    public double getArea() {
        return (anchura * profundidad);
    }

    /**
     * Método para calcular el costo de uso de una talladora (sin descuentos ni recargos del usuario)
     * @param horas número de horas de uso
     * @param canidadDeMaterial no se usa para el cálculo
     * @return coste de la talladora: horas * precio por hora
     */
    @Override 
    public double calcularCost(double horas, double cantidadDeMaterial) {
        return (horas * PREU_HORA);
    }

    /**
     * Método para obtener la duración máxima de un tabajao en la talladora
     * @return duración máxima en horas
     */
    @Override
    public double getDuradaMaxima() {
        return DURADA_MAXIMA;
    }

    /** 
     * Línea para el fichero de texto, atributos separados por ';'
     * @return información de la talladora en formato String
     */
    @Override
    public String toFitxer() {
        return ("TalladoraLaser;" + getId() + ";" + getModel() + ";" + getLaboratori() + ";" + potencia + ";" + anchura + ";" + profundidad);
    }

    /**
     * Método para validar si un trabajo es válido para la talladora.
     * @param horas uso de la talladora en horas
     * @param cantidadDeMaterial no se usa
     * @param material material utilizado en el trabajo
     * @throws  TrabajoNoValidoException si el trabajo no es válido
     */
    @Override 
    public void validarTreball(double horas, double canidadDeMaterial, Treball.Material material) throws TrabajoNoValidoException {
        if (horas <= 0 || horas > DURADA_MAXIMA) {
            throw new TrabajoNoValidoException("Él número de horas debe estar entre 0  " + DURADA_MAXIMA + " horas.");
        }
        if (material != Treball.Material.NINGUNO) {
            throw new TrabajoNoValidoException("El material debe ser MADERA o METAL para una talladora de láser.");
        }
    }

    /**
     * Método toString para mostrar la información de la talladora
     * @return información de la talladora en formato String
     */
    @Override 
    public String toString() {
        return "TalladoraLaser{" +
                "id='" + getId() + '\'' +
                ", model='" + getModel() + '\'' +
                ", lab='" + getLaboratori() + '\'' +
                ", potencia=" + potencia +
                ", amplada=" + anchura +
                ", profundidad=" + profundidad +
                '}';
    }
}