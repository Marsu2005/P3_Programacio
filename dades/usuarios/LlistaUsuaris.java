package usuarios;

import java.io.*;

import excepciones.CodigoRepetidoException;
import excepciones.ListaLlenaException;

public class LlistaUsuaris {
    
    private Usuari[] llista;
    private int numElem;

    /**
     * Constructor que crea una nova instància de la classe LlistaUsuaris.
     * @param mida és la mida de la llista
     * @throws IllegalArgumentException si la mida no és major a 0
     */
    public LlistaUsuaris(int mida) throws IllegalArgumentException{
        if(mida <= 0) throw new IllegalArgumentException("la mida ha de ser major a 0");
        llista = new Usuari[mida];
        numElem = 0;
    }

    /**
     * Inserta un nou usuari en la llista d'usuaris en la posició indicada
     * @param u instància d'usuari que es vol afegir
     * @param pos posició on es vol insertar l'usuari
     * @throws ListaLlenaException si la llista ja està plena i no caben nous usuaris
     */
    private void insertar(Usuari u, int pos) throws ListaLlenaException{
        if(numElem == llista.length) throw new ListaLlenaException("la llista esta plena");
        for(int i = numElem - 1; i >= pos; i--) {
            llista[i+1] = llista[i];
        }
        llista[pos] = u.copia();
        numElem++;
    }

    /**
     * Afegeix un nou usuari a la llista en ordre alfabètic
     * @param u usuari que es vol afegir
     * @throws IllegalArgumentException si l'instància de Usuari es null
     * @throws ListaLlenaException si la llista ja és plena
     * @throws CodigoRepetidoException si l'usuari ja està a la llista
     */
    public void afegir(Usuari u) throws IllegalArgumentException, ListaLlenaException, CodigoRepetidoException {
        if(u == null) throw new IllegalArgumentException("Usuari null");
        int i = 0;
        while(i < numElem && u.getAlies().compareTo(llista[i].getAlies()) > 0) {
            i++;
        }
        if(i < numElem && llista[i].getAlies().equals(u.getAlies())) throw new CodigoRepetidoException("l'usuari ja esta a la llista");
        insertar(u, i);
    }

    /**
     * Getter
     * @return quantitat d'usuaris guardats a la llista
     */
    public int getNumUsuaris() {
        return numElem;
    }

    /**
     * Retorna una còpia de la instància de l'usuari guardat a la posició indicada
     * @param pos posició de l'usuari que es vol
     * @return copia de la instància de l'usuari que es vol
     */
    public Usuari getUsuari(int pos) {
        if(pos < 0 || pos >= numElem) throw new IllegalArgumentException("la posició no existeix a la llsita");
        return llista[pos].copia();
    }

    /**
     * Comprova si la llista està plena
     * @return true si està plena, false si no
     */
    public boolean esPlena() {
        return numElem == llista.length;
    }

    /**
     * Busca l'usuari amb l'àlies indicat per paràmetre
     * @param alias àlies de l'usuari que es vol cercar
     * @return copia de la instància de l'usuari, o null si no existeix
     */
    public Usuari cercarUsuari(String alias) {
        if(alias == null) throw new IllegalArgumentException("Alies null");
        int i = 0;
        Usuari u = null;
        while(i < numElem && u == null) {
            if(llista[i].getAlies().equals(alias)) {
                u = llista[i].copia();
            } else {
                i++;
            }
        }
        return u;
    }

    /**
     * Retorna una subllista amb tots els usuaris d'un determinat tipus especificat per paràmetre
     * @param tipus tipus d'usuari del que es vol la subllista
     * @return instància de la classe LlistaUsuaris amb tots els usuaris del tipus especificat
     * @throws IllegalArgumentException si el tipus és null
     * @throws ListaLlenaException si la subllista es plena
     * @throws CodigoRepetidoException si s'intenta afegir un usuari repetit a la subllista
     */
    public LlistaUsuaris getUsuarisTipus(String tipus) throws IllegalArgumentException, ListaLlenaException, CodigoRepetidoException{
        if(tipus == null) throw new IllegalArgumentException("tipus null");
        LlistaUsuaris subllista = new LlistaUsuaris(llista.length);
        for(int i = 0; i < numElem; i++) {
            if(llista[i].getTipus().equalsIgnoreCase(tipus)) {
                subllista.afegir(llista[i]);
            }
        }
        return subllista;
    }

    /**
     * ToString
     * @return instància de la classe String amb tota la informació de la llista
     */
    public String toString() {
        String txt = "Llista d'usuaris:\n";
        for(int i = 0; i < numElem; i++) {
            txt += llista[i] + "\n";
        }
        return txt;
    }

    /**
     * Guarda tota la llista d'usuaris en un fitxer de text
     * @param nomFitxer nom del fitxer de text
     * @throws IOException si hi ha algun problema amb el fitxer
     */
    public void guardarFitxer(String nomFitxer) throws IOException {
        if (nomFitxer == null) throw new IllegalArgumentException("Nom del fitxer null");
        BufferedWriter bw = new BufferedWriter(new FileWriter(nomFitxer));
        for (int i = 0; i < numElem; i++) {
            bw.write(llista[i].aLiniaFitxer());
            bw.newLine();
        }
        bw.close();
    }

    /**
     * Carrega tota la informació des d'un fitxer fins a la llista d'usuaris
     * @param nomFitxer nom del fitxer
     * @throws CodigoRepetidoException si hi ha dos usuaris amb el mateix àlies
     * @throws ListaLlenaException si la llista es massa petita
     * @throws IllegalArgumentException si el nom del fitxer es null
     * @throws IOException si hi ha algun problema amb el manegament del fitxer
     */
    public void carregarFitxer(String nomFitxer) throws CodigoRepetidoException, ListaLlenaException, IllegalArgumentException, IOException {
        if(nomFitxer == null) throw new IllegalArgumentException("nom fitxer null");
        BufferedReader br = new BufferedReader(new FileReader(nomFitxer));
        String linia = br.readLine();
        while(linia != null) {
            afegir(Usuari.deLiniaFitxer(linia));
            linia = br.readLine();
        }
        br.close();
    }


}
