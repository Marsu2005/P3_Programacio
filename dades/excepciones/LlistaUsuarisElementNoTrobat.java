package excepciones;

public class LlistaUsuarisElementNoTrobat extends Exception
{
    /**
     * Crea l'excepció amb un missatge descriptiu.
     * @param missatge  descripció de l'error
     */
    public LlistaUsuarisElementNoTrobat(String missatge)
    {
        super(missatge);
    }
}
