package maquinas;


import excepciones.TrabajoNoValidoException;
import trabajos.Treball;

/**
 * Clase que representa una impresora de resina.
 * Hereda de la clase abstracta Maquina.
 */
public class ImpressoraResina extends Maquina {
    private static final int DURADA_MAXIMA = 12;        // horas
    private static final double PREU_HORA = 2.5;        // €/hora
    private static final double PREU_MATERIAL = 0.15;    // €/ml

    private double capacidadTanque;  // ml
    private double resolucion;       // micras

    /**
     * Constructor de la clase ImpressoraResina
     * @param id código único de la impresora
     * @param model modelo de la impresora
     * @param lab laboratorio donde se encuentra la impresora
     * @param capacidadTanque capacidad del tanque de resina en ml
     * @param resolucion resolución de la impresora en micras
     * @throws IllegalArgumentException si la copacidad o la resolución no son mayores a 0
     */

    public ImpressoraResina(String id, String model, String lab, double capacidadTanque, double resolucion) {
        super(id, model, lab, "ImpressoraResina");
        // Se comprueba que los valores de la capacidad y la resolución sean válidos
        if (capacidadTanque <= 0 || resolucion <= 0) throw new IllegalArgumentException("La capacidad del tanque y la resolución deben ser mayores a 0.");
        this.capacidadTanque = capacidadTanque;
        this.resolucion = resolucion;
    }
    
    /**
     * Getters de la clase ImpresoraResina
     * @return capacidad del tanque y resolución de la impresora
     */
    public double getCapacidadTanque() { return capacidadTanque; }
    public double getResolucion() { return resolucion; }

    /**
     * Método para calcular el costo de uso de una impresora (sin descuentos ni recargos del usuario)
     * @param horas número de horas de uso
     * @param cantidadDeMaterial cantidad de resina utilizada en ml
     * @return coste de la impresora: horas * precio por hora + ml * precio por ml
     */
    @Override
    public double calcularCost(double horas, double cantidadDeMaterial) {
        return (horas * PREU_HORA) + (cantidadDeMaterial * PREU_MATERIAL);
    }

    /**
     * Método para obtener la duración máxima de un tabajao en la impresora
     * @return duración máxima en horas
     */
    @Override
    public double getDuradaMaxima() {
        return DURADA_MAXIMA;
    }

    /** 
     * Línea para el fichero de texto, atributos separados por ';'
     * @return información de la impresora en formato String
     */
    @Override
    public String toFitxer() {
        return ("ImpressoraResina;" + getId() + ";" + getModel() + ";" + getLaboratori() + ";" + capacidadTanque + ";" + resolucion);
    }

    /**
     * Método para validar si un trabajo es válido para la impresora.
     * @param horas uso de la impresora en horas
     * @param cantidadDeMaterial cantidad de resina en ml
     * @param material material utilizado en el trabajo
     * @throws TrabajoNoValidoException si el trabajo no es válido
     */
    @Override
    public void validarTreball(double horas, double cantidadDeMaterial, Treball.Material material) throws TrabajoNoValidoException {
        if (horas <= 0 || horas > DURADA_MAXIMA) {
            throw new TrabajoNoValidoException("Él número de horas debe estar entre 0  " + DURADA_MAXIMA + " horas.");
        }
        if (cantidadDeMaterial <= 0) {
            throw new TrabajoNoValidoException("La cantidad de material debe ser postiva.");
        }
        // Específico de la resina
        if (cantidadDeMaterial > capacidadTanque) {
            throw new TrabajoNoValidoException("La cantidad de resina (" + cantidadDeMaterial + " ml) supera la capacidad del tanque (" + capacidadTanque + "ml).");
        }
        if (material != Treball.Material.RESINA) {
            throw new TrabajoNoValidoException("El material debe ser RESINA para una impresora de resina.");
        }
    }

    /**
     * Méodo toString para mostrar la información de la impresora
     * @return información de la impresora en formato String
     */
    @Override 
    public String toString() {
        return "ImpressoraResina{" +
                "id='" + getId() + '\'' +
                ", model='" + getModel() + '\'' +
                ", lab='" + getLaboratori() + '\'' +
                ", capacitatTanc=" + capacidadTanque +
                ", resolucio=" + resolucion +
                '}';
    }
}