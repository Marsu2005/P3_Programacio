package tests;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import excepciones.LlistaUsuarisElementDuplicat;
import excepciones.LlistaUsuarisElementNoTrobat;
import usuarios.Empresa;
import usuarios.Estudiant;
import usuarios.Investigador;
import usuarios.LlistaUsuaris;
import usuarios.Usuari;

/**
 * Proves de la llista d'usuaris: inserció ordenada, cerques, ampliació
 * de l'array i persistència en fitxer.
 */
public class ProvesLlistaUsuaris
{
    public static void main(String[] args) throws Exception
    {
        probarAfegir();
        probarCercar();
        probarPerTipus();
        probarAmpliacio();
        probarFitxers();
        probarFitxerAmbErrors();
        probarFitxerInexistent();
    }

    /**
     * Crea una llista d'usuaris d'exemple (afegits desordenats).
     * @return llista amb 4 usuaris: anna, jperez, mgarcia i tecnosa
     * @throws Exception si hi ha un error en afegir els usuaris
     */
    private static LlistaUsuaris listaEjemplo() throws Exception
    {
        LlistaUsuaris l = new LlistaUsuaris();
        l.afegir(new Empresa("tecnosa", "Tecnosa SL", "info@tecnosa.com", "B12345678", "Laura Soler"));
        l.afegir(new Estudiant("jperez", "Joan Perez", "jperez@urv.cat", "Grau Informatica", 2024));
        l.afegir(new Investigador("mgarcia", "Marta Garcia", "mgarcia@urv.cat", "DEIM", "PRJ-01"));
        l.afegir(new Estudiant("anna", "Anna Lopez", "anna@urv.cat", "Grau Informatica", 2025));
        return l;
    }

    /**
     * Escriu un fitxer de text amb les línies indicades.
     * @param nom  nom del fitxer
     * @param linies  contingut, una línia per element
     * @throws IOException si no es pot escriure el fitxer
     */
    private static void escriureFitxer(String nom, String[] linies) throws IOException
    {
        BufferedWriter bw = new BufferedWriter(new FileWriter(nom));
        for (int i = 0; i < linies.length; i++) {
            bw.write(linies[i]);
            bw.newLine();
        }
        bw.close();
    }

    private static void probarAfegir() throws Exception
    {
        System.out.println("==========Comprovacio de afegir==========");
        LlistaUsuaris buida = new LlistaUsuaris();
        System.out.println("ESPERAT: 0; OBTINGUT: " + buida.getNumUsuaris());

        // debe quedar ordenada por alies
        LlistaUsuaris l = listaEjemplo();
        System.out.println("ESPERAT: 4; OBTINGUT: " + l.getNumUsuaris());
        System.out.println("ESPERAT: anna; OBTINGUT: " + l.getUsuari(0).getAlies());
        System.out.println("ESPERAT: jperez; OBTINGUT: " + l.getUsuari(1).getAlies());
        System.out.println("ESPERAT: mgarcia; OBTINGUT: " + l.getUsuari(2).getAlies());
        System.out.println("ESPERAT: tecnosa; OBTINGUT: " + l.getUsuari(3).getAlies());

        // alies repetido (aunque sea de otro tipo)
        try
        {
            l.afegir(new Empresa("anna", "Anna SL", "a@a.com", "B1", "X"));
            System.out.println("INCORRECTE: sense excepcio");
        }
        catch(LlistaUsuarisElementDuplicat e)
        {
            System.out.println("CORRECTE: excepcio (alies repetit)");
        }
        System.out.println("ESPERAT: 4; OBTINGUT: " + l.getNumUsuaris());
        System.out.println("ESPERAT: Estudiant; OBTINGUT: " + l.getUsuari(0).getTipus());

        try
        {
            l.afegir(null);
            System.out.println("INCORRECTE: sense excepcio");
        }
        catch(IllegalArgumentException e)
        {
            System.out.println("CORRECTE: excepcio (usuari null)");
        }

        // getUsuari fuera de rango
        try
        {
            l.getUsuari(4);
            System.out.println("INCORRECTE: sense excepcio");
        }
        catch(IndexOutOfBoundsException e)
        {
            System.out.println("CORRECTE: excepcio (index 4)");
        }
        try
        {
            l.getUsuari(-1);
            System.out.println("INCORRECTE: sense excepcio");
        }
        catch(IndexOutOfBoundsException e)
        {
            System.out.println("CORRECTE: excepcio (index -1)");
        }
    }

    private static void probarCercar() throws Exception
    {
        System.out.println("==========Comprovacio de existeix i cercar==========");
        LlistaUsuaris l = listaEjemplo();
        System.out.println("ESPERAT: true; OBTINGUT: " + l.existeix("mgarcia"));
        System.out.println("ESPERAT: false; OBTINGUT: " + l.existeix("carla"));
        System.out.println("ESPERAT: false; OBTINGUT: " + l.existeix(null));
        System.out.println("ESPERAT: false; OBTINGUT: " + l.existeix("MGARCIA"));
        System.out.println("ESPERAT: Investigador; OBTINGUT: " + l.cercar("mgarcia").getTipus());

        try
        {
            l.cercar("carla");
            System.out.println("INCORRECTE: sense excepcio");
        }
        catch(LlistaUsuarisElementNoTrobat e)
        {
            System.out.println("CORRECTE: excepcio (no existeix)");
        }
        try{
            l.cercar(null);
            System.out.println("INCORRECTE: sense excepcio");
        }
        catch(LlistaUsuarisElementNoTrobat e)
        {
            System.out.println("CORRECTE: excepcio (alies null)");
        }
    }

    private static void probarPerTipus() throws Exception
    {
        System.out.println("==========Comprovacio de getUsuarisPerTipus==========");
        LlistaUsuaris l = listaEjemplo();
        Usuari[] estudiants = l.getUsuarisPerTipus(Estudiant.TIPUS);
        System.out.println("ESPERAT: 2; OBTINGUT: " + estudiants.length);
        System.out.println("ESPERAT: anna; OBTINGUT: " + estudiants[0].getAlies());
        System.out.println("ESPERAT: jperez; OBTINGUT: " + estudiants[1].getAlies());
        System.out.println("ESPERAT: 1; OBTINGUT: " + l.getUsuarisPerTipus(Investigador.TIPUS).length);
        System.out.println("ESPERAT: 1; OBTINGUT: " + l.getUsuarisPerTipus(Empresa.TIPUS).length);
        System.out.println("ESPERAT: 0; OBTINGUT: " + l.getUsuarisPerTipus("Altre").length);
        // la lista original no cambia
        System.out.println("ESPERAT: 4; OBTINGUT: " + l.getNumUsuaris());
    }

    private static void probarAmpliacio() throws Exception
    {
        System.out.println("==========Comprovacio de ampliacio del array==========");
        LlistaUsuaris l = new LlistaUsuaris();
        // mas de CAPACITAT_INICIAL (10) usuarios, anadidos en orden inverso
        for(int i = 24; i >= 0; i--)
        {
            String alies = "u" + (i < 10 ? "0" + i : "" + i);
            l.afegir(new Estudiant(alies, "Nom", "c@urv.cat", "Grau", 2024));
        }
        System.out.println("ESPERAT: 25; OBTINGUT: " + l.getNumUsuaris());
        System.out.println("ESPERAT: u00; OBTINGUT: " + l.getUsuari(0).getAlies());
        System.out.println("ESPERAT: u12; OBTINGUT: " + l.getUsuari(12).getAlies());
        System.out.println("ESPERAT: u24; OBTINGUT: " + l.getUsuari(24).getAlies());
    }

    private static void probarFitxers() throws Exception
    {
        System.out.println("==========Comprovacio de desar i carregar==========");
        LlistaUsuaris l = listaEjemplo();
        l.guardarFitxer("prova_usuaris.txt");

        LlistaUsuaris carregada = new LlistaUsuaris();
        System.out.println("ESPERAT: 0; OBTINGUT (ignorades): " + carregada.carregarFitxer("prova_usuaris.txt"));
        System.out.println("ESPERAT: 4; OBTINGUT: " + carregada.getNumUsuaris());
        System.out.println("ESPERAT: anna; OBTINGUT: " + carregada.getUsuari(0).getAlies());
        System.out.println("ESPERAT: 2025; OBTINGUT: " + ((Estudiant) carregada.cercar("anna")).getAnyInici());
        System.out.println("ESPERAT: PRJ-01; OBTINGUT: " + ((Investigador) carregada.cercar("mgarcia")).getCodiProjecte());
        System.out.println("ESPERAT: B12345678; OBTINGUT: " + ((Empresa) carregada.cercar("tecnosa")).getCif());

        // cargar otra vez sobre la misma lista: todos son duplicados
        System.out.println("ESPERAT: 4; OBTINGUT (ignorades): " + carregada.carregarFitxer("prova_usuaris.txt"));
        System.out.println("ESPERAT: 4; OBTINGUT: " + carregada.getNumUsuaris());

        new File("prova_usuaris.txt").delete();
    }

    private static void probarFitxerAmbErrors() throws Exception
    {
        System.out.println("==========Comprovacio de fitxer amb linies incorrectes==========");
        String[] linies =
        {
            "Estudiant;ana;Ana Lopez;ana@urv.cat;Grau Informatica;2025",
            "",                                                    // buida: no es compta
            "Pirata;jack;Jack;jack@mar.com;X;Y",                   // tipus desconegut
            "Estudiant;ana;Ana Dup;ana2@urv.cat;Grau;2024",        // alies repetit
            "Estudiant;pep;Pep;pep@urv.cat;Grau;dosmil",           // any no numeric
            "Estudiant;lia;Lia;lia@urv.cat;Grau",                  // 5 camps
            "Estudiant;noa;Noa;noa@urv.cat;Grau;1800",             // any fora de rang
            "Empresa;acme;Acme;info@acme.com;A1;Joan"
        };
        escriureFitxer("prova_errors.txt", linies);

        LlistaUsuaris l = new LlistaUsuaris();
        System.out.println("ESPERAT: 5; OBTINGUT (ignorades): " + l.carregarFitxer("prova_errors.txt"));
        System.out.println("ESPERAT: 2; OBTINGUT: " + l.getNumUsuaris());
        // el duplicado no debe pisar al original
        System.out.println("ESPERAT: 2025; OBTINGUT: " + ((Estudiant) l.cercar("ana")).getAnyInici());
        System.out.println("ESPERAT: true; OBTINGUT: " + l.existeix("acme"));
        System.out.println("ESPERAT: false; OBTINGUT: " + l.existeix("pep"));

        new File("prova_errors.txt").delete();
    }

    private static void probarFitxerInexistent() throws Exception
    {
        System.out.println("==========Comprovacio de fitxer inexistent i null==========");
        LlistaUsuaris l = new LlistaUsuaris();
        try
        {
            l.carregarFitxer("no_existeix_123.txt");
            System.out.println("INCORRECTE: sense excepcio");
        }
        catch(IOException e)
        {
            System.out.println("CORRECTE: excepcio (fitxer inexistent)");
        }
        try
        {
            l.carregarFitxer(null);
            System.out.println("INCORRECTE: sense excepcio");
        }
        catch(IllegalArgumentException e)
        {
            System.out.println("CORRECTE: excepcio (carregar null)");
        }
        try
        {
            l.guardarFitxer(null);
            System.out.println("INCORRECTE: sense excepcio");
        }
        catch(IllegalArgumentException e)
        {
            System.out.println("CORRECTE: excepcio (guardar null)");
        }
    }
}