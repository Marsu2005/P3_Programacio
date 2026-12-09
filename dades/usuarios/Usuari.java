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
        this.alies = alies;
        this.nom = nom;
        this.correu = correu;
    }

    // Getters / Setters
    public String getAlies()
    {
        return alies;
    }

    public String getNom()
    {
        return nom;
    }

    public String getCorreu()
    {
        return correu;
    }

    public void setNom(String nom)
    {
        this.nom = nom;
    }

    public void setCorreu(String correu)
    {
        this.correu = correu;
    }

    // Nom del tipus d'usuari (Estudiant, Investigador, Empresa).
    public abstract String getTipus();

    // Màxim de treballs pendents permès per aquest tipus d'usuari.
    public abstract int getMaxPendents();

    // Descompte aplicable a l'import, entre 0 i 1 (0 = cap descompte).
    public abstract double calcularImportFinal(double costBase);

    // Atributs propis del subtipus d'usuari, separats per SEPARADOR.
    protected abstract String atributsPropis();

    // CarregarFitxer i GuardarFitxer de LlistaUsuaris
    // Línia de fitxer: tipus;alies;nom;correu;atributsPropis
    public String aLiniaFitxer()
    {
        return getTipus() + ";" + alies + ";" + nom + ";" + correu + ";" + atributsPropis();
    }

    // Crea l'usuari del subtipus correcte a partir d'una línia de fitxer.
    public static Usuari deLiniaFitxer(String linia)
    {
        String[] c = linia.split(SEPARADOR);
        if (c.length != 6)
        {
            throw new IllegalArgumentException("Línia d'usuari no vàlida: " + linia);
        }
        switch (c[0])   // tipus d'usuari
        {
            case Estudiant.TIPUS:
                return new Estudiant(c[1], c[2], c[3], c[4], Integer.parseInt(c[5]));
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
        if (this == o) return true;
        if (!(o instanceof Usuari)) return false;
        return alies.equals(((Usuari) o).alies);
    }

    @Override
    public int hashCode()
    {
        return alies.hashCode();
    }

    @Override
    public String toString()
    {
        return getTipus() + " " + alies + " (" + nom + ")";
    }

    public abstract Usuari copia();
}