package usuarios;

/**
 * Investigador: no té recarrec i màxim 5 treballs pendents.
 */
public class Investigador extends Usuari
{
    public static final String TIPUS = "Investigador";
    private static final int MAX_PENDENTS = 5;

    private String departament;
    private String codiProjecte;

    /**
     * Crea un investigador amb les dades bàsiques.
     * @param alies         àlies de l'usuari (identificador únic)
     * @param nom           nom de l'usuari
     * @param correu        correu electrònic de l'usuari
     * @param departament   departament al que pertany
     * @param codiProjecte  codi del projecte al que està assignat
     */
    public Investigador(String alies, String nom, String correu, String departament, String codiProjecte)
    {
        super(alies, nom, correu);
        this.departament = validarText(departament, "departament");
        this.codiProjecte = validarText(codiProjecte, "codi de projecte");
    }

    /**
     * Retorna el departament de l'investigador.
     * @return  departament de l'investigador
     */
    public String getDepartament()
    {
        return departament;
    }

    /**
     * Retorna el codi del projecte de l'investigador.
     * @return  codi del projecte de l'investigador
     */
    public String getCodiProjecte()
    {
        return codiProjecte;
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
        return costBase; // No té descompte
    }

    @Override
    protected String atributsPropis()
    {
        return departament + SEPARADOR + codiProjecte;
    }

    public Usuari copia() {
        return new Investigador(super.getAlies(), super.getNom(), super.getCorreu(), departament, codiProjecte);
    }
}