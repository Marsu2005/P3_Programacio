package maquinas;

import excepciones.TrabajoNoValidoException;
import trabajos.Treball;

/**
 * Clase que representa una impresora de filamento.
 * Hereda de la clase Maquina y añade atributos específicos de la impresora.
 */
public class ImpressoraFilament extends Maquina {
    private static final int DURADA_MAXIMA = 24; // hores
    private static final double PREU_HORA = 1.5; // €/hora
    private static final double PREU_MATERIAL = 0.05; // €/gram   
    
    private final double amplada;             // mm
    private final double profunditat;         // mm
    private final double altura;              // mm
    private final double diametreFilament;    // mm

    /**
     * Constructor de la classe ImpressoraFilament
     * @param id codi únic de la impressora
     * @param model model de la impressora
     * @param lab laboratori on es troba la impressora
     * @param amplada amplada de la impressora en mm
     * @param profunditat profunditat de la impressora en mm
     * @param altura altura de la impressora en mm
     * @param diametreFilament diàmetre del filament en mm
     */
    public ImpressoraFilament(String id, String model, String lab, double amplada, double profunditat, double altura, double diametreFilament) {
        super(id, model, lab, "ImpressoraFilament");
        // Comprobamos que los datos son correctos
        if (amplada <= 0 || profunditat <= 0 || altura <= 0 || diametreFilament <= 0) {
            throw new IllegalArgumentException("L'amplada, profunditat, altura i el diametre del filament han de ser superiors a 0");
        }
        this.amplada = amplada;
        this.profunditat = profunditat;
        this.altura = altura;
        this.diametreFilament = diametreFilament;
    }

    /**
     * Getters de la classe ImpressoraFilament
     * @return amplada, profunditat, altura i diàmetre del filament de la impressora
     */
    public double getAmplada() { return amplada; }
    public double getProfunditat() { return profunditat; }
    public double getAltura() { return altura; }
    public double getDiametreFilament() { return diametreFilament; }

    /**
     * Mètode per obtenir el volum de la impressora en mm³
     * @return volum de la impressora en mm³
     */
    public double getVolum() {
        return amplada * profunditat * altura;
    }

    /**
     * Mètode per calcular el cost de la impressora
     * @param hores nombre d'hores d'ús
     * @param quantitatMaterial quantitat de material utilitzat
     * @return cost de la impressora
     */
    @Override 
    public double calcularCost(double hores, double quantitatMaterial) {
        return (hores * PREU_HORA) + (quantitatMaterial * PREU_MATERIAL);
    }

    /**
     * Mètode per obtenir la durada màxima de la impressora
     * @return durada màxima de la impressora
     */
    @Override
    public double getDuradaMaxima() {
        return DURADA_MAXIMA;
    }

    /**
     * Línia per al fitxer de text, atributs separats per ';'
     * @return informació de la impressora en format String
     */
    @Override
    public String toFitxer() {
        return "ImpressoraFilament;" + getId() + ";" + getModel() + ";" + getLaboratori() + ";"
                + amplada + ";" + profunditat + ";" + altura + ";" + diametreFilament;
    }

    /**
     * Mètode per validar si un treball és vàlid per a la impressora
     * @param hores hores d'ús de la impressora
     * @param quantitatMaterial quantitat de material utilitzat
     * @param material material utilitzat
     * @throws TrabajoNoValidoException si el treball no és vàlid
     */
    @Override 
    public void validarTreball(double hores, double quantitatMaterial, Treball.Material material) throws TrabajoNoValidoException {
        if (hores <= 0 || hores > DURADA_MAXIMA) {
            throw new TrabajoNoValidoException("El nombre d'hores ha d'estar entre 0 i " + DURADA_MAXIMA + " hores.");
        }
        if (quantitatMaterial <= 0) {
            throw new TrabajoNoValidoException("La quantitat de material ha de ser positiva.");
        }
        if (material != Treball.Material.FILAMENTO) {
            throw new TrabajoNoValidoException("El material ha de ser FILAMENT per a una impressora de filament.");
        }
    } 

    /**
     * Mètode toString per mostrar la informació de la impressora
     * @return informació de la impressora en format String
     */
    @Override 
    public String toString() {
        return "ImpressoraFilament{" +
                "id='" + getId() + '\'' +
                ", model='" + getModel() + '\'' +
                ", lab='" + getLaboratori() + '\'' +
                ", amplada=" + amplada +
                ", profunditat=" + profunditat +
                ", altura=" + altura +
                ", diametreFilament=" + diametreFilament +
                '}';
    }
}