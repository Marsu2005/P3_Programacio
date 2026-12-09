package usuarios;

/**
 * Estudiant: 50% de descompte i màxim 2 treballs pendents.
 */
public class Estudiant extends Usuari
{
    public static final String TIPUS = "Estudiant";
    private static final int MAX_PENDENTS = 2;
    private static final double DESCOMPTE = 0.5;

    private String ensenyament;
    private int anyInici;
    
    /**
     * Crea un estudiant amb les dades bàsiques.
     * @param alies         àlies de l'usuari (identificador únic)
     * @param nom           nom de l'usuari
     * @param correu        correu electrònic de l'usuari
     * @param ensenyament   tipus d'ensenyament al que està matriculat
     * @param anyInici      any d'inici del curs
     */
    public Estudiant(String alies, String nom, String correu, String ensenyament, int anyInici)
    {
        super(alies, nom, correu);
        this.ensenyament = ensenyament;
        this.anyInici = anyInici;
    }

    public String getEnsenyament()
    {
        return ensenyament;
    }

    public int getAnyInici()
    {
        return anyInici;
    }

    @Override
    public String getTipus()
    {
        return "Estudiant";
    }

    @Override
    public int getMaxPendents()
    {
        return MAX_PENDENTS;
    }

    @Override
    public double calcularImportFinal(double costBase)
    {
        return costBase * (1 - DESCOMPTE);
    }

    @Override 
    protected String atributsPropis()
    {
        return ensenyament + SEPARADOR + anyInici;
    }

    public Usuari copia() {
        return new Estudiant(super.getAlies(), super.getNom(), super.getCorreu(), ensenyament, anyInici);
    }
}