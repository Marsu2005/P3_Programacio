package usuarios;

/**
 * Estudiant: 50% de descompte i màxim 2 treballs pendents.
 */
public class Estudiant extends Usuari
{
    public static final String TIPUS = "Estudiant";
    private static final int MAX_PENDENTS = 2;
    private static final int ANY_MINIM = 1920;
    private static final int ANY_MAXIM = 2026;  // any actual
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
        this.ensenyament = validarText(ensenyament, "ensenyament");
        if (anyInici < ANY_MINIM || anyInici > ANY_MAXIM)
        {
            throw new IllegalArgumentException("L'any d'inici no pot ser inferior a " + ANY_MINIM + " o superior a " + ANY_MAXIM + ".");
        }
        this.anyInici = anyInici;
    }

    /**
     * Retorna el tipus d'ensenyament de l'estudiant.
     * @return  tipus d'ensenyament de l'estudiant
     */
    public String getEnsenyament()
    {
        return ensenyament;
    }

    /**
     * Retorna l'any d'inici del curs de l'estudiant.
     * @return  any d'inici del curs de l'estudiant
     */
    public int getAnyInici()
    {
        return anyInici;
    }

    @Override
    public String getTipus()
    {
        return TIPUS;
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