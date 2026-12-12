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
        if(capacitat < 0) {
            throw new IllegalArgumentException("La capacidad debe ser positiva");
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
     * Mètodes per comprovar si la llista està buida o plena
     * @return true si està buida, false si no; true si està plena, false si no
     */
    public boolean esBuida() { return numMaquines == 0; }
    public boolean esPlena() { return numMaquines == llista.length; }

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
     * Cerca la posició on s'hauria d'inserir una màquina a la llista mantenint l'ordre per codi
     * @param id codi únic de la màquina
     * @return posició on s'hauria d'inserir la màquina
     */
    public int posicioInsercio(String id) {
        int i = 0;
        while (i < numMaquines && llista[i].getId().compareToIgnoreCase(id) < 0) {
            i++;
        }
        return i;
    }

    /**
     * Cerca una màquina a la llista pel seu codi
     * @param codi codi únic de la màquina
     * @return màquina trobada o null si no es troba
     */
    public Maquina cercarMaquina(String codi) {
        int pos = posicioInsercio(codi);
        if (pos < numMaquines && llista[pos].getId().equalsIgnoreCase(codi)) {
            return llista[pos];
        }
        return null; // Retorna null si no es troba la màquina
    }

    /**
     * Afegeix una màquina mantenint la llista ordenada per codi
     * @param maquina màquina a afegir
     * @throws ListaLlenaException si no hi ha espai
     * @throws CodigoRepetidoException si ja existeix una màquina amb aquest codi
     */
    public void afegirMaquina(Maquina maquina)
            throws ListaLlenaException, CodigoRepetidoException {
        if (esPlena()) {
            throw new ListaLlenaException("La llista de màquines està plena");
        }
        int pos = posicioInsercio(maquina.getId());
        if (pos < numMaquines && llista[pos].getId().equalsIgnoreCase(maquina.getId())) {
            throw new CodigoRepetidoException("Ja existeix la màquina " + maquina.getId());
        }
        for (int i = numMaquines; i > pos; i--) {
                llista[i] = llista[i - 1];
            }
            llista[pos] = maquina;
            numMaquines++;
    }

    /**
     * Elimina una màquina de la llista
     * @param codi codi de la màquina a eliminar
     * @throws MaquinaNoEncontradaException si no existeix cap màquina amb aquest codi
     */
    public void eliminarMaquina(String codi) throws MaquinaNoEncontradaException {
        int pos = posicioInsercio(codi);
        if (pos >= numMaquines || !llista[pos].getId().equalsIgnoreCase(codi)) {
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
            if (llista[i].getLaboratori().equalsIgnoreCase(laboratori)) {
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
            if (llista[i] instanceof TalladoraLaser) {
                resultat.llista[resultat.numMaquines++] = llista[i];
            }
        }
        return resultat;
    }

    /**
     * Carrega la llista de màquines des d'un fitxer de text
     * @param nomFitxer nom del fitxer a carregar
     * @throws IOException si hi ha un error d'entrada/sortida
     */
    public void carregarFitxer(String nomFitxer) throws IOException {
        if (nomFitxer == null) throw new IllegalArgumentException("Nom del fitxer null");
        try (BufferedReader br = new BufferedReader(new FileReader(nomFitxer))) {
            String linea;
            int numLinia = 0;
            while ((linea = br.readLine()) != null) {
                if (linea.isBlank()) continue; // evitamos que se lanze una excepción (IOException) cuando hay una línea en blanco
                numLinia++;
                String[] parts = linea.split(";");
                if (parts.length < 3) {
                    throw new IOException("Línia invàlida: " + linea);
                }
                try {
                    Maquina maquina;
                    switch (parts[0]) {
                        case "ImpressoraFilament":
                            maquina = new ImpressoraFilament(parts[1], parts[2], parts[3],
                                Double.parseDouble(parts[4]), Double.parseDouble(parts[5]),
                                Double.parseDouble(parts[6]), Double.parseDouble(parts[7]));
                            break;
                        case "ImpressoraResina":
                            maquina = new ImpressoraResina(parts[1], parts[2], parts[3],
                                Double.parseDouble(parts[4]), Double.parseDouble(parts[5]));
                            break;
                        case "TalladoraLaser":
                            maquina = new TalladoraLaser(parts[1], parts[2], parts[3],
                                Double.parseDouble(parts[4]), Double.parseDouble(parts[5]),
                                Double.parseDouble(parts[6]));
                            break;
                        default:
                            throw new IllegalArgumentException("Tipus de màquina desconegut: " + parts[0]);
                    }
                    afegirMaquina(maquina);
                } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException
                        | ListaLlenaException | CodigoRepetidoException e) {
                    System.err.println("Línia " + numLinia + " ignorada: " + e.getMessage());
                }
            }
        }
        catch (FileNotFoundException e) {
            throw new IOException("Fitxer no trobat: " + nomFitxer, e);
        }
    }

    /**
     * Guarda la llista de màquines en un fitxer de text
     * @param nomFitxer nom del fitxer on guardar la llista
     * @throws IOException si hi ha un error d'entrada/sortida
     */
    public void guardarFitxer(String nomFitxer) throws IOException {
        if (nomFitxer == null) throw new IllegalArgumentException("Nom del fitxer null");
        BufferedWriter bw = new BufferedWriter(new FileWriter(nomFitxer));
        for (int i = 0; i < numMaquines; i++) {
            bw.write(llista[i].toFitxer());
            bw.newLine();
        }
        bw.close();
    }
}