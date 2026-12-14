package tests;

import usuarios.Empresa;
import usuarios.Estudiant;
import usuarios.Investigador;
import usuarios.Usuari;

/**
 * Proves de les classes d'usuari: imports, màxims, validacions i format de fitxer.
 */
public class ProvesUsuari
{
    public static void main(String[] args)
    {
        probarEstudiant();
        probarInvestigador();
        probarEmpresa();
        probarValidacion();
        probarFitxer();
        probarEquals();
    }

    /**
     * Comprova que crear un Estudiant amb aquest any dóna (o no) excepció.
     * @param any  any d'inici a provar
     * @param valid  true si s'espera que es pugui crear
     */
    private static void esperaAny(int any, boolean valid)
    {
        try
        {
            new Estudiant("prova", "Prova", "prova@estudiants.urv.cat", "GEI", any);
            if (valid)
            {
                System.out.println("CORRECTE: (any " + any + ")");
            }
            else
            {
                System.out.println("INCORRECTE: sense excepcio (any " + any + ")");
            }
        }
        catch(IllegalArgumentException e)
        {
            if (valid)
            {
                System.out.println("INCORRECTE: excepcio inesperada (any " + any + ")");
            }
            else
            {
                System.out.println("CORRECTE: excepcio (any " + any + ")");
            }
        }
    }

    /**
     * Comprova que crear un Investigador amb aquests camps dóna excepció.
     * @param alies     àlies
     * @param nom       nom
     * @param correu    correu
     * @param caso      descripció del cas
     */
    private static void esperaExcepcion(String alies, String nom, String correu, String caso)
    {
        try
        {
            new Investigador(alies, nom, correu, "DEIM", "P1");
            System.out.println("INCORRECTE: sense excepcio (" + caso + ")");
        }
        catch(IllegalArgumentException e)
        {
            System.out.println("CORRECTE: excepcio (" + caso + ")");
        }
    }

    /**
     * Comprova que deLiniaFitxer rebutja una línia.
     * @param linia     línia a provar
     * @param caso      descripció del cas
     */
    private static void esperaLineaInvalida(String linia, String caso)
    {
        try
        {
            Usuari.deLiniaFitxer(linia);
            System.out.println("INCORRECTE: sense excepcio (" + caso + ")");
        }
        catch(IllegalArgumentException e)
        {
            System.out.println("CORRECTE: excepcio (" + caso + ")");
        }
    }

    private static void probarEstudiant()
    {
        System.out.println("==========Comprovacio de Estudiant==========");
        Estudiant e = new Estudiant("jperez", "Joan Perez", "jperez@urv.cat", "Grau Informatica", 2024);
        System.out.println("ESPERAT: jperez; OBTINGUT: " + e.getAlies());
        System.out.println("ESPERAT: Estudiant; OBTINGUT: " + e.getTipus());
        System.out.println("ESPERAT: Grau Informatica; OBTINGUT: " + e.getEnsenyament());
        System.out.println("ESPERAT: 2024; OBTINGUT: " + e.getAnyInici());
        System.out.println("ESPERAT: 2; OBTINGUT: " + e.getMaxPendents());
        System.out.println("ESPERAT: 50.0; OBTINGUT: " + e.calcularImportFinal(100));
        System.out.println("ESPERAT: 0.0; OBTINGUT: " + e.calcularImportFinal(0));

        esperaAny(1920, true);
        esperaAny(1919, false);
        esperaAny(2026, true);
        esperaAny(2027, false);
        esperaAny(-5, false);
    }

    private static void probarInvestigador()
    {
        System.out.println("==========Comprovacio de Investigador==========");
        Investigador i = new Investigador("mgarcia", "Marta Garcia", "mgarcia@urv.cat", "DEIM", "PRJ-01");
        System.out.println("ESPERAT: Investigador; OBTINGUT: " + i.getTipus());
        System.out.println("ESPERAT: DEIM; OBTINGUT: " + i.getDepartament());
        System.out.println("ESPERAT: PRJ-01; OBTINGUT: " + i.getCodiProjecte());
        System.out.println("ESPERAT: 5; OBTINGUT: " + i.getMaxPendents());
        System.out.println("ESPERAT: 100.0; OBTINGUT: " + i.calcularImportFinal(100));
    }

    private static void probarEmpresa()
    {
        System.out.println("==========Comprovacio de Empresa==========");
        Empresa e = new Empresa("tecnosa", "Tecnosa SL", "info@tecnosa.com", "B12345678", "Laura Martínez");
        System.out.println("ESPERAT: Empresa; OBTINGUT: " + e.getTipus());
        System.out.println("ESPERAT: B12345678; OBTINGUT: " + e.getCif());
        System.out.println("ESPERAT: Laura Martínez; OBTINGUT: " + e.getContactePersonal());
        System.out.println("ESPERAT: 3; OBTINGUT: " + e.getMaxPendents());
        // recargo del 30%: nunca puede salir un importe negativo
        System.out.println("ESPERAT: 130.0; OBTINGUT: " + e.calcularImportFinal(100));
    }

    private static void probarValidacion()
    {
        System.out.println("==========Comprovacio de validacio de camps==========");
        esperaExcepcion(null, "n", "c", "alies null");
        esperaExcepcion("", "n", "c", "alies buit");
        esperaExcepcion("a;b", "n", "c", "alies amb ';' al mig");
        esperaExcepcion("ana;", "n", "c", "alies amb ';' al final");
        esperaExcepcion(";", "n", "c", "alies nomes ';'");
        esperaExcepcion("a", null, "c", "nom null");
        esperaExcepcion("a", "Joan;Pere", "c", "nom amb ';'");
        esperaExcepcion("a", "n", "", "correu buit");

        // un setter que falla no ha de canviar el valor
        Investigador i = new Investigador("a", "Marta", "m@urv.cat", "DEIM", "P1");
        try
        {
            i.setNom("");
            System.out.println("INCORRECTE: sense excepcio (setNom buit)");
        }
        catch(IllegalArgumentException e)
        {
            System.out.println("CORRECTE: excepcio (setNom buit)");
        }
        System.out.println("ESPERAT: Marta; OBTINGUT: " + i.getNom());
    }

    private static void probarFitxer()
    {
        System.out.println("==========Comprovacio de format de fitxer==========");
        String lineaE = "Estudiant;jperez;Joan Perez;jperez@urv.cat;Grau Informatica;2024";
        String lineaI = "Investigador;mgarcia;Marta Garcia;mgarcia@urv.cat;DEIM;PRJ-01";
        String lineaEm = "Empresa;tecnosa;Tecnosa SL;info@tecnosa.com;B12345678;Laura Martínez";

        // ida y vuelta: leer la linea y volver a escribirla da la misma linea
        System.out.println("ESPERAT: " + lineaE + "; OBTINGUT: " + Usuari.deLiniaFitxer(lineaE).aLiniaFitxer());
        System.out.println("ESPERAT: " + lineaI + "; OBTINGUT: " + Usuari.deLiniaFitxer(lineaI).aLiniaFitxer());
        System.out.println("ESPERAT: " + lineaEm + "; OBTINGUT: " + Usuari.deLiniaFitxer(lineaEm).aLiniaFitxer());

        // el subtipus que se crea es el correcto
        System.out.println("ESPERAT: true; OBTINGUT: " + (Usuari.deLiniaFitxer(lineaE) instanceof Estudiant));
        System.out.println("ESPERAT: true; OBTINGUT: " + (Usuari.deLiniaFitxer(lineaI) instanceof Investigador));
        System.out.println("ESPERAT: true; OBTINGUT: " + (Usuari.deLiniaFitxer(lineaEm) instanceof Empresa));

        esperaLineaInvalida(null, "null");
        esperaLineaInvalida("", "buida");
        esperaLineaInvalida("Estudiant;jperez;Joan;j@urv.cat;Grau", "5 camps");
        esperaLineaInvalida(lineaE + ";extra", "7 camps");
        esperaLineaInvalida("Jinete;johnny;Johnny;johnny@sbr.com;X;Y", "tipus desconegut");
        esperaLineaInvalida("Estudiant;jperez;Joan;j@urv.cat;Grau;dosmil", "any no numeric");
        esperaLineaInvalida("Estudiant;jperez;Joan;j@urv.cat;Grau;", "any buit");
        esperaLineaInvalida("Estudiant;jperez;Joan;j@urv.cat;Grau;1800", "any fora de rang");
        esperaLineaInvalida("Investigador;mgarcia;Marta;m@urv.cat;;P1", "camp propi buit");
    }

    private static void probarEquals()
    {
        System.out.println("==========Comprovacio de equals, hashCode i toString==========");
        Estudiant e = new Estudiant("jperez", "Joan Perez", "j@urv.cat", "Grau", 2024);
        Empresa mateixAlies = new Empresa("jperez", "Altre", "a@a.com", "B1", "X");
        Estudiant altre = new Estudiant("pere", "Pere", "p@urv.cat", "Grau", 2024);
        System.out.println("ESPERAT: true; OBTINGUT: " + e.equals(mateixAlies));
        System.out.println("ESPERAT: false; OBTINGUT: " + e.equals(altre));
        System.out.println("ESPERAT: false; OBTINGUT: " + e.equals(null));
        System.out.println("ESPERAT: Estudiant jperez (Joan Perez); OBTINGUT: " + e);
    }
}