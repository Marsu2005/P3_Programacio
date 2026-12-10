package excepciones;

public class LlistaUsuarisElementDuplicat extends Exception
{
    /**
     * Crea l'excepció amb un missatge descriptiu.
     * @param missatge  descripció de l'error
     */
    public LlistaUsuarisElementDuplicat(String missatge)
    {
        super(missatge);
    }
}
