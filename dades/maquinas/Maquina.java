package maquinas;

import excepciones.TrabajoNoValidoException;
import trabajos.Treball;

/**
 * Clase abstracta Maquina que representa una máquina genérica.
 * Contiene atributos comunes a todas las máquinas y métodos abstractos
 * que deben ser implementados por las subclases.
 */
public abstract class Maquina {
    private final String id;
    private final String model;
    private final String lab;
    private final String tipo;

    /**
     * Constructor de la classe Maquina
     * @param id codi únic de la màquina
     * @param model model de la màquina
     * @param lab laboratir on es troba la màquina
     * @param tipo tipo de la maquina
     */
    public Maquina(String id, String model, String lab, String tipo) {
        this.id = id;
        this.model = model;
        this.lab = lab;
        this.tipo = tipo;
    }

    /**
     * Getters de la classe Maquina
     * @return id, model, lab y tipo de la màquina
     */
    public String getId() { return id; }
    public String getModel() { return model; }
    public String getLaboratori() { return lab; }
    public String getTipo() { return tipo; }


    /**
     * Mètode abstracte per calcular el cost de la màquina
     * @param hores hores d'ús de la màquina
     * @param quantitatMaterial quantitat de material utilitzat
     * @return cost total de la màquina
     */
    public abstract double calcularCost(double hores, double quantitatMaterial);


    /**
     * Mètode abstracte per obtenir la durada màxima de la màquina
     * @return durada màxima de la màquina
     */
    public abstract double getDuradaMaxima();

    @Override
    /**
     * Mètode toString per mostrar la informació de la màquina
     * @return informació de la màquina en format String
     */
    public abstract String toString();

    /**
     * Retorna la línia que representa la màquina al fitxer de text,
     * amb els atributs separats per ';'.
     * @return línia per guardar al fitxer
     */
    public abstract String toFitxer();

    /**
     * Mètode abstracte per validar si un treball és vàlid per a la màquina
     * @param hores hores d'ús de la màquina
     * @param quantitatMaterial quantitat de material utilitzat
     * @param material material utilitzat en el treball
     * @throws TrabajoNoValidoException si el treball no és vàlid
     */
    public abstract void validarTreball(double hores, double quantitatMaterial, Treball.Material material) throws TrabajoNoValidoException;
}
