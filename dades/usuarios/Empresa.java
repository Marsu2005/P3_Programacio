package usuarios;

/**
 * Empresa: 30% de recarrec i màxim 3 treballs pendents.
 */
public class Empresa extends Usuari
{
    public static final String TIPUS = "Empresa";
    private static final int MAX_PENDENTS = 3;
    private static final double RECARREC = 0.3;

    private String cif;
    private String contactePersonal;

    /**
     * Crea una empresa amb les dades bàsiques.
     * @param alies     àlies de l'usuari (identificador únic)
     * @param nom       nom de l'usuari
     * @param correu    correu electrònic de l'usuari
     * @param cif       CIF de l'empresa
     * @param contacte  contacte personal de l'empresa
     */
    public Empresa(String alies, String nom, String correu, String cif, String contacte)
    {
        super(alies, nom, correu);
        this.cif = validarText(cif, "CIF");
        this.contactePersonal = validarText(contacte, "contacte personal");
    }

    /**
     * Retorna el CIF de l'empresa.
     * @return  CIF de l'empresa
     */
    public String getCif()
    {
        return cif;
    }

    /**
     * Retorna el contacte personal de l'empresa.
     * @return  contacte personal de l'empresa
     */
    public String getContactePersonal()
    {
        return contactePersonal;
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
        return costBase * (1 + RECARREC);
    }

    @Override 
    protected String atributsPropis()
    {
        return cif + SEPARADOR + contactePersonal;
    }

    public Usuari copia() {
        return new Empresa(super.getAlies(), super.getNom(), super.getCorreu(), cif, contactePersonal);
    }
}