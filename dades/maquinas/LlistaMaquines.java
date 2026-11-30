package maquinas;

import java.io.*;
import excepciones.CodigoRepetidoException;
import excepciones.ListaLlenaException;
import excepciones.MaquinaNoEncontradaException;


public class LlistaMaquines {
    private Maquina[] llista;
    private int numMaquines;

    /**
     * Constructor de la classe LlistaMaquines
     * @param capacitat capacitat de la llista
     */
    public LlistaMaquines(int capacitat) {
        if(capacitat <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor a 0");
        }
        llista = new Maquina[capacitat];
        numMaquines = 0;
    }

    /**
     * Getters de la classe LlistaMaquines
     * @return nombre de màquines, màquina en l'índex especificat i la llista de màquines
     */
    public int getNumMaquines() { return numMaquines; }
    public Maquina getMaquina(int index) {
        if (index < 0 || index >= numMaquines) {
            throw new IndexOutOfBoundsException("Índice fuera de rango");
        }
        return llista[index];
    }
    public Maquina[] getLlista() { 
        Maquina[] novaLlista = new Maquina[numMaquines];
        for (int i = 0; i < numMaquines; i++) {
            novaLlista[i] = llista[i];
        } 
        return novaLlista;
    }

    /**
     * Cerca la posició d'una màquina a la llista pel seu id
     * @param id codi únic de la màquina
     * @return posició de la màquina a la llista o -1 si no es troba
     */
    public int cercarPosicio(String id) {
        for (int i = 0; i < numMaquines; i++) {
            if (llista[i].getId().equals(id)) {
                return i;
            }
        }
        return -1; // Retorna -1 si no es troba la màquina
    }

    /**
     * Cerca una màquina a la llista pel seu codi
     * @param codi codi únic de la màquina
     * @return màquina trobada o null si no es troba
     */
    public Maquina cercarMaquina(String codi) {
        int pos = cercarPosicio(codi);
        return (pos >= 0) ? llista[pos] : null;
    }

    /**
     * Afegeix una màquina mantenint la llista ordenada per codi
     * @param maquina màquina a afegir
     * @throws ListaLlenaException si no hi ha espai
     * @throws CodigoRepetidoException si ja existeix una màquina amb aquest codi
     */
    public void afegirMaquina(Maquina maquina)
            throws ListaLlenaException, CodigoRepetidoException {
        if (numMaquines == llista.length) {
            throw new ListaLlenaException("La llista de màquines està plena");
        }
        int pos = cercarPosicio(maquina.getId());
        if (pos >= 0) {
            throw new CodigoRepetidoException("Ja existeix la màquina " + maquina.getId());
        }
        int posInsercio = -pos - 1;
        for (int i = numMaquines; i > posInsercio; i--) {
            llista[i] = llista[i - 1];
        }
        llista[posInsercio] = maquina;
        numMaquines++;
    }

    /**
     * Elimina una màquina de la llista
     * @param codi codi de la màquina a eliminar
     * @throws MaquinaNoEncontradaException si no existeix cap màquina amb aquest codi
     */
    public void eliminarMaquina(String codi) throws MaquinaNoEncontradaException {
        int pos = cercarPosicio(codi);
        if (pos < 0) {
            throw new MaquinaNoEncontradaException("No existeix la màquina " + codi);
        }
        for (int i = pos; i < numMaquines - 1; i++) {
            llista[i] = llista[i + 1];
        }
        llista[numMaquines - 1] = null;
        numMaquines--;
    }

    /**
     * Filtra les màquines per laboratori
     * @param laboratori laboratori pel qual filtrar
     * @return llista de màquines del laboratori especificat
     */
    public LlistaMaquines filtrarPerLaboratori(String laboratori) {
        LlistaMaquines resultat = new LlistaMaquines(numMaquines);
        for (int i = 0; i < numMaquines; i++) {
            if (llista[i].getLaboratori().equals(laboratori)) {
                resultat.llista[resultat.numMaquines++] = llista[i];
            }
        }
        return resultat;
    }

    /**
     * Filtra les màquines per tipus
     * @return llista de màquines del tipus especificat (ImpressoraFilament)
     */
    public LlistaMaquines filtrarFilament() {
        LlistaMaquines resultat = new LlistaMaquines(numMaquines);
        for (int i = 0; i < numMaquines; i++) {
            if (llista[i] instanceof ImpressoraFilament) {
                resultat.llista[resultat.numMaquines++] = llista[i];
            }
        }
        return resultat;
    }

    /**
     * Filtra les màquines per tipus
     * @return llista de màquines del tipus especificat (ImpressoraResina)
     */
    public LlistaMaquines filtrarResina() {
        LlistaMaquines resultat = new LlistaMaquines(numMaquines);
        for (int i = 0; i < numMaquines; i++) {
            if (llista[i] instanceof ImpressoraResina) {
                resultat.llista[resultat.numMaquines++] = llista[i];
            }
        }
        return resultat;
    }

    /**
     * Filtra les màquines per tipus
     * @return llista de màquines del tipus especificat (ImpressoraLaser)
     */
    public LlistaMaquines filtrarLaser() {
        LlistaMaquines resultat = new LlistaMaquines(numMaquines);
        for (int i = 0; i < numMaquines; i++) {
            if (llista[i] instanceof ImpressoraLaser) {
                resultat.llista[resultat.numMaquines++] = llista[i];
            }
        }
        return resultat;
    }













}