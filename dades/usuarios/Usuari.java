package usuarios;
/**
 * Classe base dels usuaris del sistema.
 * Subclasses: Estudiant, Investigador, Empresa.
 */
public abstract class Usuari
{
    public static final String SEPARADOR = ";";

    private final String alies;
    private String nom;
    private String correu;

    /**
     * Crea un usuari amb les dades bàsiques.
     * @param alies     àlies de l'usuari (identificador únic)
     * @param nom       nom de l'usuari
     * @param correu    correu electrònic de l'usuari
     */
    public Usuari(String alies, String nom, String correu)
    {
        this.alies = validarText(alies, "àlies");
        this.nom = validarText(nom, "nom");
        this.correu = validarText(correu, "correu");
    }

    /**
     * Valida que un text no sigui buit ni null, i que no contingui el caràcter SEPARADOR.
     * @param text      text a validar
     * @param nomCamp   nom del camp (per a missatges d'error)
     * @return          el text validat
     * @throws IllegalArgumentException si el text és null, buit o conté SEPARADOR
     */
    protected static String validarText(String text, String nomCamp)
    {
        if (text == null || text.equals(""))
        {
            throw new IllegalArgumentException("El camp " + nomCamp + " no pot ser null ni buit.");
        }

        if (text.split(SEPARADOR, -1).length > 1)
        {
            throw new IllegalArgumentException("El camp " + nomCamp + " no pot contenir el caràcter '" + SEPARADOR + "'.");
        }
        return text;
    }

    /**
     * @return retorna l'àlies de l'usuari.
     */
    public String getAlies()
    {
        return alies;
    }

    /**
     * @return retorna el nom de l'usuari.
     */
    public String getNom()
    {
        return nom;
    }

    /**
     * @return retorna el correu electrònic de l'usuari.
     */
    public String getCorreu()
    {
        return correu;
    }

    /**
     * Estableix el nom de l'usuari.
     * @param nom nom de l'usuari
     */
    public void setNom(String nom)
    {
        this.nom = validarText(nom, "nom");
    }

    /**
     * Estableix el correu electrònic de l'usuari.
     * @param correu correu electrònic de l'usuari
     */
    public void setCorreu(String correu)
    {
        this.correu = validarText(correu, "correu");
    }

    /**
     * @return retorna el tipus d'usuari (Estudiant, Investigador, Empresa).
     */
    public abstract String getTipus();

    /**
     * @return retorna el màxim de treballs pendents permès per aquest tipus d'usuari.
     */
    public abstract int getMaxPendents();

    /**
     * Calcula l'import final d'un treball segons el tipus d'usuari.
     * @param costBase  cost base del treball
     * @return          import final del treball segons el tipus d'usuari
     */
    public abstract double calcularImportFinal(double costBase);

    /**
     * @return retorna els atributs propis del subtipus d'usuari, separats per SEPARADOR.
     */
    protected abstract String atributsPropis();

    /**
     * Retorna una línia de fitxer amb les dades de l'usuari.
     * @return  línia de fitxer amb les dades de l'usuari (tipus;alies;nom;correu;atributsPropis)
     */
    public String aLiniaFitxer()
    {
        return  getTipus() + SEPARADOR + alies + SEPARADOR 
                + nom + SEPARADOR + correu + SEPARADOR + atributsPropis();
    }

    /**
     * Crea un usuari a partir d'una línia de fitxer.
     * @param linia     línia de fitxer amb les dades de l'usuari
     * @return          usuari creat a partir de la línia de fitxer
     */
    public static Usuari deLiniaFitxer(String linia)
    {
        if(linia == null || linia.equals(""))
        {
            throw new IllegalArgumentException("Línia d'usuari buida.");
        }
        String[] c = linia.split(SEPARADOR, -1);    // -1 per no descartar camps buits
        if (c.length != 6)
        {
            throw new IllegalArgumentException("Línia d'usuari no vàlida: " + linia + " (s'esperen 6 camps, n'hi ha " + c.length + ")");
        }
        switch (c[0])   // tipus d'usuari
        {
            case Estudiant.TIPUS:
                try
                {
                    return new Estudiant(c[1], c[2], c[3], c[4], Integer.parseInt(c[5]));
                }
                catch(NumberFormatException e)
                {
                    throw new IllegalArgumentException("L'any d'inici no és un nombre vàlid: " + linia);
                }
            case Investigador.TIPUS:
                return new Investigador(c[1], c[2], c[3], c[4], (c[5]));
            case Empresa.TIPUS:
                return new Empresa(c[1], c[2], c[3], c[4], (c[5]));
            default:
                throw new IllegalArgumentException("Tipus d'usuari desconegut: " + c[0]);
        }
    }

    @Override
    public boolean equals(Object o)
    {
        boolean igual = false;

        if (this == o)
        {
            igual = true;
        }
        else if (o instanceof Usuari)
        {
            if (alies.equals(((Usuari) o).alies))
            {
                igual = true;
            }
        }

        return igual;
    }

    @Override
    public String toString()
    {
        return getTipus() + " " + alies + " (" + nom + ")";
    }

    public abstract Usuari copia();
}