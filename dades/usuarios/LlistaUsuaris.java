package usuarios;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import excepciones.LlistaUsuarisElementDuplicat;
import excepciones.LlistaUsuarisElementNoTrobat;


/**
 * LlistaUsuaris: llista d'usuaris amb capacitat dinàmica.
 * Els usuaris es guarden ordenats per àlies.
 */
public class LlistaUsuaris
{
    private static final int CAPACITAT_INICIAL = 10;

    private Usuari[] usuaris;
    private int numUsuaris;

    /**
     * Crea una llista d'usuaris buida amb CAPACITAT_INICIAL.
     */
    public LlistaUsuaris()
    {
        usuaris = new Usuari[CAPACITAT_INICIAL];
        numUsuaris = 0;
    }

    /**
     * Retorna el nombre d'usuaris de la llista.
     * @return  nombre d'usuaris de la llista
     */
    public int getNumUsuaris()
    {
        return numUsuaris;
    }

    /**
     * Retorna l'usuari que ocupa una posició (ordenats per àlies).
     * @param i posició, entre 0 i getNumUsuaris() - 1
     * @return  l'usuari d'aquesta posició
     * @throws IndexOutOfBoundsException    si la posició no és vàlida
     */
    public Usuari getUsuari(int i)
    {
        if (i < 0 || i >= numUsuaris)
        {
            throw new IndexOutOfBoundsException("Posició fora de rang: " + i);
        }
        return usuaris[i];
    }

    /**
     * Retorna tots els usuaris del tipus indicat, en ordre alfabètic.
     * @param tipus Estudiant.TIPUS, Investigador.TIPUS o Empresa.TIPUS
     * @return array amb els usuaris d'aquest tipus (buit si no n'hi ha)
     */
    public Usuari[] getUsuarisPerTipus(String tipus)
    {
        int quants = 0;
        for (int i = 0; i < numUsuaris; i++)
        {
            if (usuaris[i].getTipus().equals(tipus))
            {
                quants++;
            }
        }
        Usuari[] resultat = new Usuari[quants];
        int j = 0;
        for (int i = 0; i < numUsuaris; i++)
        {
            if (usuaris[i].getTipus().equals(tipus))
            {
                resultat[j] = usuaris[i];
                j++;
            }
        }
        return resultat;
    }

    /**
     * Amplia la capacitat de la llista duplicant-la.
     */
    private void ampliar()
    {
        Usuari[] nou = new Usuari[usuaris.length * 2];
        for (int i = 0; i < numUsuaris; i++)
        {
            nou[i] = usuaris[i];
        }
        usuaris = nou;
    }

    /**
     * Indica si hi ha un usuari amb aquest àlies.
     * @param alies  àlies a cercar
     * @return true si existeix, false si no
     */
    public boolean existeix(String alies)
    {
        return alies != null && cercarPosicio(alies) >= 0;
    }

    /**
     * Cerca un usuari per àlies i el retorna.
     * @param alies     àlies a cercar
     * @return          l'usuari amb aquest àlies
     * @throws LlistaUsuarisElementNoTrobat si l'àlies és null o si no hi ha cap usuari amb aquest àlies
     */
    public Usuari cercar(String alies) throws LlistaUsuarisElementNoTrobat
    {
        int pos = -1;

        if (alies != null)
        {
            pos = cercarPosicio(alies);
        }

        if (pos < 0)
        {
            throw new LlistaUsuarisElementNoTrobat(
                "No existeix cap usuari amb àlies " + alies);
        }

        return usuaris[pos];
    }

    /**
     * Cerca un usuari per àlies recorrent la llista.
     * @param alies     àlies a cercar
     * @return  la posició de l'usuari, o -1 si no hi és
     */
    private int cercarPosicio(String alies)
    {
        for (int i = 0; i < numUsuaris; i++)
        {
            if (usuaris[i].getAlies().equals(alies))
            {
                return i;
            }
        }
        return -1;
    }

    /**
     * Afegeix un usuari a la llista, mantenint l'ordre per àlies.
     * @param u usuari a afegir
     * @throws LlistaUsuarisElementDuplicat si ja hi ha un usuari amb el mateix àlies
     * @throws IllegalArgumentException si l'usuari és null
     */
    public void afegir(Usuari u) throws LlistaUsuarisElementDuplicat
    {
        if (u == null)
        {
            throw new IllegalArgumentException("No es pot afegir un usuari null.");
        }
        if (cercarPosicio(u.getAlies()) >= 0)
        {
            throw new LlistaUsuarisElementDuplicat("Ja existeix un usuari amb àlies " + u.getAlies());
        }
        if (numUsuaris == usuaris.length)
        {
            ampliar();
        }
        int pos = 0;
        while (pos < numUsuaris && usuaris[pos].getAlies().compareTo(u.getAlies()) < 0)
        {
            pos++;
        }
        for (int i = numUsuaris - 1; i >= pos; i--)
        {
            usuaris[i + 1] = usuaris[i];
        }
        usuaris[pos] = u;
        numUsuaris++;
    }

    /**
     * Carrega usuaris d'un fitxer de text. Les línies buides s'ignoren;
     * les línies invàlides i els àlies duplicats es compten com a ignorats.
     * Els usuaris carregats s'insereixen mantenint l'ordre per àlies.
     * @param nomFitxer nom del fitxer a carregar
     * @return  nombre de línies ignorades per errors
     * @throws IOException  si el fitxer no existeix o hi ha un error d'entrada/sortida
     */
    public int carregarFitxer(String nomFitxer) throws IOException
    {
        if (nomFitxer == null)
        {
            throw new IllegalArgumentException("Nom del fitxer null");
        }
        int ignorades = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(nomFitxer)))
        {
            String linia;
            while ((linia = br.readLine()) != null)
            {
                if (!linia.equals(""))
                {
                    try
                    {
                        afegir(Usuari.deLiniaFitxer(linia));
                    }
                    catch (IllegalArgumentException | LlistaUsuarisElementDuplicat e)
                    {
                        ignorades++;
                    }
                }
            }
        }
        return ignorades;
    }

    /**
     * Guarda tots els usuaris en un fitxer de text, sobreescrivint-ne el contingut.
     * @param nomFitxer nom del fitxer on guardar la llista
     * @throws IOException  si hi ha un error d'entrada/sortida
     * @throws IllegalArgumentException si el nom del fitxer és null
     */
    public void guardarFitxer(String nomFitxer) throws IOException
    {
        if (nomFitxer == null)
        {
            throw new IllegalArgumentException("Nom del fitxer null");
        }
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nomFitxer)))
        {
            for (int i = 0; i < numUsuaris; i++)
            {
                bw.write(usuaris[i].aLiniaFitxer());
                bw.newLine();
            }
        }
    }
}