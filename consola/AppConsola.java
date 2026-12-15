package consola;

import excepciones.*;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Scanner;
import maquinas.*;
import trabajos.*;
import usuarios.*;

public class AppConsola {
    private final static Scanner teclado = new Scanner(System.in);

    private static final String FITXER_TREBALLS = "trabajos.dat";
    private static final String FITXER_MAQUINES = "maquinas.txt";
    private static final String FITXER_USUARIS = "usuarios.txt";
    public static void main(String[] args) {
        int opcion = 0;
        LlistaMaquines llistaMaquines = new LlistaMaquines(100);
        LlistaUsuaris llistaUsuaris = new LlistaUsuaris();
        LlistaTreballs llistaTreballs = new LlistaTreballs(100);
        LocalDateTime ara = LocalDateTime.now(); // para la opción 1, 8, 10, 11 y 12

        abrirFicheros(llistaMaquines, llistaUsuaris, llistaTreballs);

        do {

            mostraMenu();
            opcion = escogerOpcion();
            
            switch(opcion) {

            case 1: // cambiar fecha y hora
                ara = opcion1(ara);
                break;
            case 2: // mostrar lista
                opcion2(llistaTreballs, llistaMaquines, llistaUsuaris);
                break;
            case 3: // añade una impresora de filamento
                opcion3(llistaMaquines);
                break;
            case 4: // añade una impresora de resina
                opcion4(llistaMaquines);
                break;
            case 5: // añade una cortadora láser
                opcion5(llistaMaquines);
                break;
            case 6: // muestra la info de una máquina
                opcion6(llistaTreballs, llistaMaquines);
                break;
            case 7: // muestra la info de un usuario
                opcion7(llistaUsuaris, llistaTreballs);
                break;
            case 8: // añadir un trabajo a la lista
                opcion8(llistaTreballs, llistaMaquines, llistaUsuaris, ara);
                break;
            case 9: // cancelar trabajo
                opcion9(llistaTreballs);
                break;
            case 10:    // inciar trabajo
                opcion10(llistaMaquines, llistaTreballs, ara);
                break;
            case 11:    // finalizar trabajo
                opcion11(llistaMaquines, llistaTreballs, ara);
                break;
            case 12:    // trabajos pendientes por tipo de máquina
                opcion12(llistaTreballs, llistaMaquines, ara);
                break;
            case 13:    // calcular la factura mensual de un usuario
                opcion13(llistaTreballs, llistaMaquines, llistaUsuaris);
                break;
            case 14:    // mostrar la recaptación del taller entre dos fechas
                opcion14(llistaTreballs, llistaMaquines, llistaUsuaris);
                break;
            case 15:    // mostrar las horas de uso entre dos fechas
                opcion15(llistaTreballs, llistaMaquines);
                break;
            case 16:    // calcular el usuario de un tipo que ha usado más horas
                opcion16(llistaUsuaris, llistaTreballs);
                break;
            case 17:    // salir, guardando o no
                opcion17(llistaMaquines, llistaUsuaris, llistaTreballs);
                break;
            default:
                System.out.println("Opcio inexistent");
            }

        } while (opcion != 17);
    }

    private static void abrirFicheros(LlistaMaquines lm, LlistaUsuaris lu, LlistaTreballs lt) {

        try {
            lm.carregarFitxer(FITXER_MAQUINES);
        } catch(FileNotFoundException e) {
            System.out.println("Fitxer no trobar");
        } catch(IOException e) {
            System.out.println("Error obrint el fitxer");
        }
        try {
            lu.carregarFitxer(FITXER_USUARIS);
        } catch(FileNotFoundException e) {
            System.out.println("Fitxer no trobat");
        } catch(IOException e) {
            System.out.println("Error obrint el fitxer");
        }
        try {
            lt.cargar(FITXER_TREBALLS);
        } catch(FileNotFoundException e) {
            System.out.println("Fitxer no trobat");
        } catch(IOException e) {
            System.out.println("Error obrint el fitxer");
        } catch(ListaTrabajosLlenaException e) {
            System.out.println(e.getMessage());
        } catch(IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch(ClassNotFoundException e) {
            System.out.println(e.getMessage());
        } catch(CodigoRepetidoException e) {
            System.out.println(e.getMessage());
        }
    }

    private static int escogerOpcion() {

        boolean correcte = false;
        int opcion = 0;
        while(!correcte) {
            try {
                opcion = Integer.parseInt(teclado.nextLine());
                if(opcion < 1 || opcion > 17) throw new IllegalArgumentException();
                correcte = true;
            } catch (IllegalArgumentException e) {
                System.out.println("Indica una opcio valida");
            }
        }
        return opcion;

    }

    /**
     * Mostra el menú principal de l'aplicació.
     */
    private static void mostraMenu() {
        System.out.println("\n\nOpcions del menu:");
        System.out.println("\t1. Establir una nova data i hora actual de l'aplicació");
        System.out.println("\t2. Mostrar dades de les llistes");
        System.out.println("\t3. Afegir una nova impressora 3D de filament");
        System.out.println("\t4. Afegir una nova impressora 3D de resina");
        System.out.println("\t5. Afegir una nova talladora làser");
        System.out.println("\t6. Mostrar dades d'una màquina pel seu codi");
        System.out.println("\t7. Mostrar dades d'un usuari pel seu àlies");
        System.out.println("\t8. Enviar treball a una maquina");
        System.out.println("\t9. Cancel·lar un treball que esta pendent.");
        System.out.println("\t10. Iniciar el seguent treball pendent d'una maquina");
        System.out.println("\t11. Finalitzar el treball en curs d'una maquina");
        System.out.println("\t12. Mostrar els treballs pendents de tot el taller");
        System.out.println("\t13. Calcular la factura mensual d'un usuari");
        System.out.println("\t14. Mostrar la recaptacio del taller entre dues dates");
        System.out.println("\t15. Mostrar, per a cada maquina, les hores d'us entre dues dates");
        System.out.println("\t16. Calcular l'usuari amb més hores de treball d'un tipus concret");
        System.out.println("\t17. Sortir.");
        System.out.print("\n\t\t\tIndica una opcio vàlida:\n");
    }

    /**
     * Mètode que permet a l'usuari canviar la data i hora actual de l'aplicació.
     * es demana a l'usuari que introdueixi la nova data i hora en el format especificat,
     * i es comprova que la data i hora introduïdes són vàlides.
     * Si són vàlides, s'actualitza la data i hora actual de l'aplicació. Si no, es mostra un missatge d'error.
     */
    private static LocalDateTime opcion1(LocalDateTime ara)
    {
        System.out.println("Data i hora actuals: " + ara.format(Treball.FORMATO));
        LocalDateTime novaDataHora = ara;
        novaDataHora = leerFecha("Indica la nova data i hora");
        System.out.println("Data i hora actualitzades correctament a: " + novaDataHora.format(Treball.FORMATO));

        return novaDataHora;
    }

    /**
     * Mètode que permet a l'usuari mostrar les dades de les llistes de treballs, màquines i usuaris.
     * @param llistaTreballs    llista de treballs on es mostrarà la informació
     * @param llistaMaquines    llista de màquines on es mostrarà la informació
     * @param llistaUsuaris     llista d'usuaris on es mostrarà la informació
     */
    private static void opcion2(LlistaTreballs llistaTreballs, LlistaMaquines llistaMaquines, LlistaUsuaris llistaUsuaris)
    {
        System.out.println("De quina llista vols mostrar les dades?");
        System.out.println("1. Treballs");
        System.out.println("2. Màquines");
        System.out.println("3. Usuaris");

        int llista = 0;
        boolean correcte = false;
        while(!correcte)
        {
            try
            {
                llista = Integer.parseInt(teclado.nextLine());
                if(llista < 1 || llista > 3) throw new IllegalArgumentException();
                correcte = true;
            }
            catch (IllegalArgumentException e)
            {
                System.out.println("Has indicat una opció .");
            }
        }

        if(llista == 1)
        {
            if(llistaTreballs.getNumTrabajos() == 0)
            {
                System.out.println("No hi ha cap treball registrat");
            }
            else
            {
                int total = 0;
                for(int i = 0; i < llistaTreballs.getNumTrabajos(); i++)
                {
                    Treball t = llistaTreballs.getTrabajo(i);
                    total++;
                    System.out.println("Treball " + total + ": ");
                    System.out.println(t.toString());
                }
            }
            
        }
        else if(llista == 2)
        {
            System.out.println("0. Totes les màquines");
            System.out.println("1. Impressores de filament");
            System.out.println("2. Impressores de resina");
            System.out.println("3. Talladores làser");

            int tipus = 0;
            correcte = false;
            while(!correcte)
            {
                try
                {
                    tipus = Integer.parseInt(teclado.nextLine());
                    if(tipus < 0 || tipus > 3) throw new IllegalArgumentException();
                    correcte = true;
                }
                catch (IllegalArgumentException e)
                {
                    System.out.println("Has indicat una opció invàlida.");
                }
            }
            
            int mostrades = 0;
            for(int i = 0; i < llistaMaquines.getNumMaquines(); i++)
            {
                Maquina m = llistaMaquines.getMaquina(i);
                if(tipus == 0
                    || (tipus == 1 && m instanceof ImpressoraFilament)
                    || (tipus == 2 && m instanceof ImpressoraResina)
                    || (tipus == 3 && m instanceof TalladoraLaser))
                {
                    mostrades++;
                    System.out.println("Màquina " + mostrades + ": ");
                    System.out.println(m.toString());
                }
            }
            if(mostrades == 0)
            {
                System.out.println("No hi ha cap màquina en aquesta llista.");
            }
        }
        else
        {
            System.out.println("0. Totes els usuaris");
            System.out.println("1. Estudiants");
            System.out.println("2. Investigadors");
            System.out.println("3. Empreses");

            int tipus = 0;
            correcte = false;
            while(!correcte)
            {
                try
                {
                    tipus = Integer.parseInt(teclado.nextLine());
                    if(tipus < 0 || tipus > 3) throw new IllegalArgumentException();
                    correcte = true;
                }
                catch (IllegalArgumentException e)
                {
                    System.out.println("Has indicat una opció invàlida.");
                }
            }

            int mostrats = 0;
            for(int i = 0; i < llistaUsuaris.getNumUsuaris(); i++)
            {
                Usuari u = llistaUsuaris.getUsuari(i);
                if(tipus == 0
                    || (tipus == 1 && u instanceof Estudiant)
                    || (tipus == 2 && u instanceof Investigador)
                    || (tipus == 3 && u instanceof Empresa))
                {
                    mostrats++;
                    System.out.println("Usuari " + mostrats + ": ");
                    System.out.println(u.toString());
                }
            }
            if(mostrats == 0)
            {
                System.out.println("No hi ha cap usuari en aquesta llista.");
            }
        }
    }

    /**
     * Mètode per afegir una nova impressora 3D de resina a la llista de màquines.
     * Es pregunta per les dades de la màquina i es comprova que són vàlides abans d'afegir-la a la llista.
     * @param llistaMaquines llista de màquines on s'afegirà la nova impressora
     */
    private static void opcion3(LlistaMaquines llistaMaquines) {
        if (llistaMaquines == null) {
            throw new IllegalArgumentException("Llista de màquines null");
        }
        else if (llistaMaquines.esPlena()) {
            System.out.println("La llista de màquines està plena. No es pot afegir una nova màquina.");
        } else {
            System.out.println("Afegint un nova màquina...");
            try {
                System.out.print("\nCodi: ");
                String codi = teclado.nextLine();
                System.out.print("\nModel: ");
                String model = teclado.nextLine();
                System.out.print("\nLaboratori: ");
                String lab = teclado.nextLine();
                System.out.print("\nAmplada (mm): ");
                double amplada = Double.parseDouble(teclado.nextLine());
                System.out.print("\nProfunditat (mm): ");
                double profunditat = Double.parseDouble(teclado.nextLine());
                System.out.print("\nAlçada (mm): ");
                double alcada = Double.parseDouble(teclado.nextLine());
                System.out.print("\nDiàmetre del filament (mm): ");
                double diametre = Double.parseDouble(teclado.nextLine());

                ImpressoraFilament m = new ImpressoraFilament(codi, model, lab,
                        amplada, profunditat, alcada, diametre);
                llistaMaquines.afegirMaquina(m);
                System.out.println("Màquina afegida correctament.");
            } catch (NumberFormatException e) {
                System.out.println("Error: has d'introduir un número vàlid.");
            } catch (ListaLlenaException | CodigoRepetidoException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Parametres no valids");
            }
        }
    }

    /**
     * Afegeix una nova màquina a la llista de màquines.
     * Es pregunta per les dades de la màquina i es comprova que són vàlides abans d'afegir-la a la llista.
     * @param llistaMaquines llista de màquines on s'afegirà la nova màquina
     */
    private static void opcion4(LlistaMaquines llistaMaquines) {
        if (llistaMaquines == null) {
            throw new IllegalArgumentException("Llista de màquines null");
        }
        else if (llistaMaquines.esPlena()) {
            System.out.println("La llista de màquines està plena. No es pot afegir una nova màquina.");
        } else {
            System.out.println("Afegint un nova màquina...");
            try {
                System.out.print("\nCodi: ");
                String codi = teclado.nextLine();
                System.out.print("\nModel: ");
                String model = teclado.nextLine();
                System.out.print("\nLaboratori: ");
                String lab = teclado.nextLine();
                System.out.print("\nCapacitat del tanc de resina (mL):");
                double capResina = Double.parseDouble(teclado.nextLine());
                System.out.print("\nResolució (micres):");
                double resolucio = Double.parseDouble(teclado.nextLine());

                ImpressoraResina m = new ImpressoraResina(codi, model, lab,
                        capResina, resolucio);
                llistaMaquines.afegirMaquina(m);
                System.out.println("Màquina afegida correctament.");
            } catch (NumberFormatException e) {
                System.out.println("Error: has d'introduir un número vàlid.");
            } catch (ListaLlenaException | CodigoRepetidoException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Parametres no valids");
            }
        }
    }

    /**
     * Afegeix una nova màquina a la llista de màquines.
     * Es pregunta per les dades de la màquina i es comprova que són vàlides abans d'afegir-la a la llista.
     * @param llistaMaquines llista de màquines on s'afegirà la nova màquina
     */
    private static void opcion5(LlistaMaquines llistaMaquines) {
        if (llistaMaquines == null) {
            throw new IllegalArgumentException("Llista de màquines null");
        }
        else if (llistaMaquines.esPlena()) {
            System.out.println("La llista de màquines està plena. No es pot afegir una nova màquina.");
        } else {
            System.out.println("Afegint un nova màquina...");
            try {
                System.out.print("\nCodi: ");
                String codi = teclado.nextLine();
                System.out.print("\nModel: ");
                String model = teclado.nextLine();
                System.out.print("\nLaboratori: ");
                String lab = teclado.nextLine();
                System.out.print("\nPotència (W):");
                double potencia = Double.parseDouble(teclado.nextLine());
                System.out.print("\nAmplada de tall (mm):");
                double amplada = Double.parseDouble(teclado.nextLine());
                System.out.print("\nProfunditat de tall (mm):");
                double profunditat = Double.parseDouble(teclado.nextLine());

                TalladoraLaser m = new TalladoraLaser(codi, model, lab,
                        potencia, amplada, profunditat);
                llistaMaquines.afegirMaquina(m);
                System.out.println("Màquina afegida correctament.");
            } catch (NumberFormatException e) {
                System.out.println("Error: has d'introduir un número vàlid.");
            } catch (ListaLlenaException | CodigoRepetidoException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Parametres invalids");
            }
        }
    }

    /**
     * Mostra la informació d'una màquina pel seu codi. 
     * La seva informació inclou la informació de la màquina, el treball en curs i els treballs pendents.
     * Tambés es mostra el temps estimat de cada treball pendent i el temps total estimat per acabar tots els treballs, incloent el treball en curs.
     * @param llistaTreballs llista de treballs on es buscarà la màquina
     * @param llistaMaquines llista de màquines on es buscarà la màquina
     */
    private static void opcion6(LlistaTreballs llistaTreballs, LlistaMaquines llistaMaquines) {
        Maquina maquina = null;
        String codi = "";
        boolean correcto = false;

        // La màquina ha d'existir
        while (!correcto) {
            System.out.println("Indica el codi de la màquina:");
            codi = teclado.nextLine();
            try {
                maquina = llistaMaquines.cercarMaquina(codi);
                if (maquina == null) {
                    throw new MaquinaNoEncontradaException("No existeix cap màquina amb aquest codi");
                }
                correcto = true;
            } catch (MaquinaNoEncontradaException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.println("Informació de la màquina:");
        System.out.println(maquina);

        double horasAcumuladas = 0.0;

        // Treball en curs (pot no existir)
        System.out.println("Treball en curs:");
        Treball treballEnCurs = llistaTreballs.getEnCurso(codi);
        if (treballEnCurs != null) {
            System.out.println(treballEnCurs);
            horasAcumuladas += treballEnCurs.getDuracion();
        } else {
            System.out.println("No hi ha cap treball en curs per aquesta màquina");
        }

        // Treballs pendents (poden no existir, independentment del treball en curs)
        System.out.println("Treballs pendents:");
        try {
            LlistaTreballs treballsPendents = llistaTreballs.getPendientesDeMaquina(codi);
            if (treballsPendents.getNumTrabajos() == 0) {
                System.out.println("No hi ha cap treball pendent per aquesta màquina");
            } else {
                for (int i = 0; i < treballsPendents.getNumTrabajos(); i++) {
                    Treball treball = treballsPendents.getTrabajo(i);
                    System.out.println(treball);
                    System.out.println("Temps d'espera estimat: " + horasAcumuladas + "h");
                    horasAcumuladas += treball.getDuracion();
                }
            }
        } catch (ListaTrabajosLlenaException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (CodigoRepetidoException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Temps total estimat per acabar tots els treballs: " + horasAcumuladas + "h");
    }

    /**
     * Mostra la informació d'un usuari pel seu àlies, així com els treballs pendents d'aquest usuari.
     * @param llistaUsuaris     llista d'usuaris on es buscarà l'usuari
     * @param llistaTreballs    llista de treballs on es buscaran els treballs pendents de l'usuari
     */
    private static void opcion7(LlistaUsuaris llistaUsuaris, LlistaTreballs llistaTreballs)
    {
        System.out.println("Indica l'àlies de l'usuari:");
        String alies = teclado.nextLine();

        try
        {
            Usuari usuari = llistaUsuaris.cercar(alies);
            System.out.println("Informació de l'usuari:");
            System.out.println(usuari);

            System.out.println("Treballs pendents de l'usuari:");
            LlistaTreballs pendents = llistaTreballs.getPendientesDeUsuario(alies);
            if (pendents.getNumTrabajos() == 0)
            {
                System.out.println("Aquest usuari no té cap treball pendent.");
            }
            else
            {
                System.out.println("Número de treballs pendents: " + pendents.getNumTrabajos());
                for (int i = 0; i < pendents.getNumTrabajos(); i++)
                {
                    System.out.println("Treball pendent " + (i + 1) + ":");
                    System.out.println(pendents.getTrabajo(i));
                }
            }
        }
        catch (LlistaUsuarisElementNoTrobat e)
        {
            System.out.println("Error: " + e.getMessage());
        }
        catch (ListaTrabajosLlenaException e)
        {
            System.out.println("Error: " + e.getMessage());
        }
        catch (CodigoRepetidoException e)
        {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Añade un trabajo a la lista de trabajos, haciendo todas las comprobaciones pertinentes:
     *  - Si el alias no está registrado, pide todos los datos y lo registra
     *  - Comprueba que los datos de la máquina sean correctos
     *  - Añade el trabajo y el usuario (si es nuevo) a su lista.
     * @param llistaTreballs lista de trabajos
     * @param llistaMaquines lista de máquinas
     * @param llistaUsuaris lista de usuarios
     * @param ara tiempo actual
     */
    private static void opcion8(LlistaTreballs llistaTreballs, LlistaMaquines llistaMaquines, LlistaUsuaris llistaUsuaris, LocalDateTime ara) {     // afegir treball

        Usuari usuario = null;

        boolean correcto = false;

        // primero, pide el alias del usuario
        System.out.println("Indicar alies de l'usuari:");
        String alias = teclado.nextLine();
        boolean found = true;
        try {
            usuario = llistaUsuaris.cercar(alias);
        } catch(LlistaUsuarisElementNoTrobat e) {
            found = false;
        }
        if(!found) {        // si el usuario no está registrado, pide todos los datos
            try {
            System.out.println("Indica el nom:");       // primero pide datos generales
            String nombre = teclado.nextLine();
            System.out.println("Indica el correu:");
            String correo = teclado.nextLine();
            System.out.println("Indica el tipus d'usuari: empresa (1), estudiant (2) o investigador (3)");
            int tipo = 0;
            while(!correcto) {
                try {
                    tipo = Integer.parseInt(teclado.nextLine());
                    if(tipo < 1 || tipo > 3) throw new NumberFormatException();
                    correcto = true;
                } catch (NumberFormatException e) {
                    System.out.println("Introdueix una opció vàlida");
                }
            }
            switch(tipo) {              // pide datos específicos del tipo de usuario
                case 1:                 // empresa
                    System.out.println("Introdueix cif");
                    String cif = teclado.nextLine();
                    System.out.println("Introdueix contacte personal:");
                    String contactoPersonal = teclado.nextLine();
                    usuario = new Empresa(alias, nombre, correo, cif, contactoPersonal);
                    break;

                case 2:                 // estudiante
                    System.out.println("Introdueix ensenyament:");
                    String ensenyament = teclado.nextLine();
                    System.out.println("Introdueix any d'inici:");
                    correcto = false;
                    int any = 0;
                    while(!correcto) {
                        try {
                            any = Integer.parseInt(teclado.nextLine());
                            correcto = true;
                        } catch (NumberFormatException e) {
                            System.out.println("Introdueix un número");
                        }
                    }
                    usuario = new Estudiant(alias, nombre, correo, ensenyament, any);
                    break;

                case 3:                 // investigador
                    System.out.println("Introdueix departament:");
                    String departamento = teclado.nextLine();
                    System.out.println("Introdueix el codi del projecte:");
                    String codi = teclado.nextLine();
                    usuario = new Investigador(alias, nombre, correo, departamento, codi);
                    break;
            
            }
            } catch (IllegalArgumentException e) {
                System.out.println("Parametre incorrecte");
                return;
            }
            
        } else {  // si el usuario sí que está registrado, hay que comprobar que no excede el límite de trabajos pendientes
            if(llistaTreballs.getNumPendientesUsuario(alias) >= usuario.getMaxPendents()) {
                System.out.println("Aquest usuari ja te el maxim de treballs pendents");
                return; // sale de la opción
            }
        }

        System.out.println("Introdueix el codi de maquina");      // pide el código de la máquina
        String codigoMaquina = teclado.nextLine();
        Maquina maquina = llistaMaquines.cercarMaquina(codigoMaquina);
        if(maquina == null) {       // si la máquina no está registrada, sale
            System.out.println("Cap maquina esta registrada amb aquest codi");
            return; // sale
        }

        System.out.println("Indicar material: filament (0), resina (1) o cap (2)");    // pide el tipo de material
        int codMaterial = 0;
        correcto = false;
        while(!correcto) {
            try {
                codMaterial = Integer.parseInt(teclado.nextLine());
                if(codMaterial < 0 || codMaterial > 2) throw new NumberFormatException();
                correcto = true;
            } catch (NumberFormatException e) {
                System.out.println("Introdueix una opcio valida");
            }
        }
        Treball.Material material = Treball.Material.values()[codMaterial];

        System.out.println("Introdueix la duracio en hores del treball:");
        double duracion = 0;
        correcto = false;
        while(!correcto) {
            try {
                duracion = Double.parseDouble(teclado.nextLine());
                if(duracion <= 0) throw new NumberFormatException();
                correcto = true;
            } catch (NumberFormatException e) {
                System.out.println("Introdueix una duracio valida");
            }
        }

        double cantidadMaterial = 0;

        if(material != Treball.Material.NINGUNO) {
            System.out.println("Introdueix la quantitat de material (en g o mL, segons el tipus de material):");
            correcto = false;
            while(!correcto) {
                try {
                    cantidadMaterial = Double.parseDouble(teclado.nextLine());
                    if(cantidadMaterial <= 0) throw new NumberFormatException();
                    correcto = true;
                } catch (NumberFormatException e) {
                    System.out.println("Introdueix una quantitat de material valida");
                }
            }
        }

        try {   // comprueba que la duración, la cantidad de material y el tipo de material corresponden con el tipo de máquina. Sale si no.
            maquina.validarTreball(duracion, cantidadMaterial, material);
        } catch (TrabajoNoValidoException e) {
            System.out.println("La duracio, el material o la quantitat de material no estan permesos en aquesta maquina");
            return;     //sale 
        }

        int codigo = llistaTreballs.siguienteCodigo();
        Treball trabajo = new Treball(codigo, maquina.getId(), alias, material, ara, duracion, cantidadMaterial);
        try {       // añade el trabajo a la lista de trabajos

            llistaTreballs.afegir(trabajo);
        } catch (ListaTrabajosLlenaException e) {
            System.out.println("Llista de treballs plena");
            return;
        } catch (CodigoRepetidoException e) {
            System.out.println(e.getMessage());
        }
        if(!found) {    // si el usuario es nuevo, lo añade a la lista de usuarios
            try {
                llistaUsuaris.afegir(usuario);
            } catch (LlistaUsuarisElementDuplicat e) {
                System.out.println(e.getMessage());
            }
        }

        try {
            System.out.println("Temps d'espera: " +llistaTreballs.getHorasRestantes(codigo)+ "h");
        } catch (TrabajoInexistenteException e) {
            System.out.println(e.getMessage());
        }  // siempre existirá el trabajo

        System.out.println(String.format("Import: %.2f euros", trabajo.calcularImporte(maquina, usuario)));
    }

    /**
     * Cancela un trabajo que está en espera, es decir, no está en curso ni está acabado.
     * @param llistaTreballs lista de trabajos
     */
    private static void opcion9(LlistaTreballs llistaTreballs) {
        System.out.println("Llista de treballs pendents: ");
        LlistaTreballs listaPendientes = null;
        try {
            listaPendientes = llistaTreballs.getEnEspera();
            System.out.println(listaPendientes);
        } catch (ListaTrabajosLlenaException e) {
            System.out.println(e.getMessage());
        } catch (CodigoRepetidoException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Introdueix el codi del treball a cancelar:");
        boolean correcto = false;
        int codigo = 0;
        while(!correcto) {
            try {
                codigo = Integer.parseInt(teclado.nextLine());
                correcto = true;
            } catch (NumberFormatException e) {
                System.out.println("Introdueix un codi valid");
            }
        }
        try {
            llistaTreballs.cancelar(codigo);
            System.out.println("Treball cancelat correctament");
        } catch (EstadoTrabajoIncorrectoException e) {
            System.out.println("El treball que has intentat cancelar esta en curs o acabat");
        } catch (TrabajoInexistenteException e) {
            System.out.println("El codi indicat no correspon a cap treball de la llista");
        }
    }

    /**
     * Inicia el siguiente trabajo en espera que hay en una máquina
     * @param llistaMaquines lista de máquinas
     * @param llistaTreballs lista de trabajos
     * @param ara fecha y hora actual
     */
    private static void opcion10(LlistaMaquines llistaMaquines, LlistaTreballs llistaTreballs, LocalDateTime ara) {
        System.out.println("Indicar identificador de la maquina");
        String identificador = teclado.nextLine();
        Maquina maquina = llistaMaquines.cercarMaquina(identificador);
        if(maquina == null) {
            System.out.println("El codi introduit no es correspon amb el de cap maquina registrada");
            return;
        }

        try {
            Treball trabajoIniciado = null;
            trabajoIniciado = llistaTreballs.iniciarSiguiente(maquina.getId(), ara);
            System.out.println("Treball iniciat: " +trabajoIniciado);
        } catch (EstadoTrabajoIncorrectoException e) {
            System.out.println(e.getMessage());
        } catch(MaquinaSaturadaException e) {
            System.out.println("Ja hi ha un treball en curs");
        } catch(MaquinaVaciaException e) {
            System.out.println("No hi ha cap treball en espera que iniciar");
        } catch(IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

    }

    /**
     * Finaliza el trabajo que está en curso de una máquina.
     * @param llistaMaquines lista de máquinas
     * @param llistaTreballs lista de trabajos
     * @param ara fecha y hora actual
     */
    private static void opcion11(LlistaMaquines llistaMaquines, LlistaTreballs llistaTreballs, LocalDateTime ara) {
        System.out.println("Indicar identificador de la maquina");
        String identificador = teclado.nextLine();
        Maquina maquina = llistaMaquines.cercarMaquina(identificador);
        if(maquina == null) {
            System.out.println("El codi introduit no es correspon amb el de cap maquina registrada");
            return;
        }

        try {
            Treball trabajoFinalizado = llistaTreballs.finalizarEnCurso(maquina.getId(), ara);
            System.out.println("Treball finalitzat: " +trabajoFinalizado);
        } catch(EstadoTrabajoIncorrectoException e) {
            System.out.println(e.getMessage());
        } catch (MaquinaVaciaException e) {
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

        /**
     * Muestra los trabajos en espera de todo el taller, agrupados por tipo de máquina,
     * indicando el número de día que hace que se solicitó cada uno.
     * @param llistaTreballs lista de trabajos
     * @param llistaMaquines lista de máquinas
     * @param ara fecha y hora actual
     */
    private static void opcion12(LlistaTreballs llistaTreballs, LlistaMaquines llistaMaquines, LocalDateTime ara) {
        LlistaTreballs enEspera = null;

        try {
            enEspera = llistaTreballs.getPendientes();
        } catch (ListaTrabajosLlenaException error) {
            System.out.println(error.getMessage());
            return;
        } catch(CodigoRepetidoException e) {
            System.out.println(e.getMessage());
        }

        for (int tipo = 0; tipo < 3; tipo++) {
            if(tipo == 0) System.out.println("\nImpressores de Filament:");
            if(tipo == 1) System.out.println("\nImpressores de Resina:");
            if(tipo == 2) System.out.println("\nTalladoras Làser:");
            boolean hayTrabajos = false;

            for (int i = 0; i < enEspera.getNumTrabajos(); i++) {
                Treball trabajo = enEspera.getTrabajo(i);
                Maquina maquina = llistaMaquines.cercarMaquina(trabajo.getIdMaquina());
                if (maquina == null) continue;
                int tipoMaquina = -1;
                if (maquina.getTipo().equals("ImpressoraFilament")) tipoMaquina = 0;
                if (maquina.getTipo().equals("ImpressoraResina")) tipoMaquina = 1;
                if (maquina.getTipo().equals("TalladoraLaser")) tipoMaquina = 2;

                if (tipoMaquina == tipo) {
                    hayTrabajos = true;
                    System.out.println(trabajo);
                    if(ara.isBefore(trabajo.getFechaSolicitud())) {
                        System.out.println("\tSolicitado en una fecha posterior a la actual");
                    } else {
                        System.out.println("\tSolicitado hace "+ trabajo.getDiasEspera(ara) + " días");
                    }
                }
            }
            if (!hayTrabajos) {
                System.out.println("No hay trabajos pendientes");
            }
        }
    }

   /**
     * Calcula la factura mensual de un usuario: muestra los trabajos acabados en el mes indicado,
     * con el importe de cada uno, y el total.
     * @param llistaTreballs lista de trabajos
     * @param llistaMaquines lista de máquinas
     * @param llistaUsuaris lista de usuarios
     */
    private static void opcion13(LlistaTreballs llistaTreballs, LlistaMaquines llistaMaquines, LlistaUsuaris llistaUsuaris) {
        System.out.println("Indica el l'àlies de l'usuari: ");
        String alias = teclado.nextLine();
        Usuari usuario;
        try {
            usuario = llistaUsuaris.cercar(alias);
        } catch (LlistaUsuarisElementNoTrobat error) {
            System.out.println("No hi ha cap usuari amb aquest àlies");
            return;
        }
        
        int mes = leerEntero("Indica el mes (1-12):", 1, 12);
        int ano = leerEntero("Indica el año (1991-2030):", 1991, 2030);

        LlistaTreballs acabados = null;
        try {
            acabados = llistaTreballs.getAcabadosUsuarioMes(alias, mes, ano);
        } catch (ListaTrabajosLlenaException error) {
            System.out.println(error.getMessage());
            return;
        } catch (CodigoRepetidoException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nFactura de "+ usuario + " - " + mes + "/" + ano);
        if (acabados.getNumTrabajos() == 0) {
            System.out.println("No hi ha traballs acabats aquets mes");
        }
        double total = 0;
        for(int i = 0; i < acabados.getNumTrabajos(); i++) {
            Treball trabajo = acabados.getTrabajo(i);
            Maquina maquina = llistaMaquines.cercarMaquina(trabajo.getIdMaquina());
            if (maquina == null) {
                System.out.println("Treball "+ trabajo.getCodigo() +" no facturat: maquina no registrada.");
            } else {
                double importe = trabajo.calcularImporte(maquina, usuario);
                total += importe;
                System.out.println(trabajo);
                System.out.println("\tImporte: "+ String.format("%.2f", importe) +" euros");
            }
        }
        System.out.println("Total: "+ String.format("%.2f", total) +" euros");
    }

    /**
     * (Función auxiliar)
     * Pide un número entero por teclado hasta que esté dentro del rango indicado.
     * @param mensaje texto que se muestra al pedir el número
     * @param minimo valor mínimo aceptado
     * @param maximo valor máximo aceptado
     * @return el número introducido
     */
    private static int leerEntero(String mensaje, int minimo, int maximo) {
        System.out.println(mensaje);
        while (true) {
            try {
                int numero = Integer.parseInt(teclado.nextLine().trim());
                if (numero >= minimo && numero <= maximo) return numero;
            } catch (NumberFormatException error) {}
            System.out.println("Introdueix un nombre entre " + minimo + " i " + maximo);
        }
    }

        /**
     * Muestra la recaudación del taller entre dos fechas (ambas incluidas), desglosada por tipo
     * de máquina y por tipo de usuario. Cuentan los trabajos acabados dentro del intervalo.
     * @param llistaTreballs lista de trabajos
     * @param llistaMaquines lista de máquinas
     * @param llistaUsuaris lista de usuarios
     */
    private static void opcion14(LlistaTreballs llistaTreballs, LlistaMaquines llistaMaquines, LlistaUsuaris llistaUsuaris) {
        
        LocalDateTime inicio = leerFecha("Introdueix els paràmetres de la data incial");

        LocalDateTime fin = leerFecha("Introdueix els paràmetres de la data final");

        try {
            if(fin.isBefore(inicio)) throw new IllegalArgumentException("La data final no pot ser abans de la inicial");
        } catch (IllegalArgumentException error) {
            System.out.println(error.getMessage());
            return;
        }

        LlistaTreballs acabados = null;
        try {
            acabados = llistaTreballs.getAcabadosEntre(inicio, fin);
        } catch (ListaTrabajosLlenaException error) {
            System.out.println(error.getMessage());
            return;
        } catch (CodigoRepetidoException e) {
            System.out.println(e.getMessage());
        }

        String[] tiposMaquina = {"Impresoras de filamento", "Impresoras de resina", "Cortadoras láser"};
        String[] tiposUsuario = {Estudiant.TIPUS, Investigador.TIPUS, Empresa.TIPUS};
        double[] porMaquina = new double[tiposMaquina.length];
        double[] porUsuario = new double[tiposUsuario.length];
        double total = 0;

        for (int i = 0; i < acabados.getNumTrabajos(); i++) {
            Treball trabajo = acabados.getTrabajo(i);
            Maquina maquina = llistaMaquines.cercarMaquina(trabajo.getIdMaquina());
            if (maquina == null || !llistaUsuaris.existeix(trabajo.getIdUsuario())) {
                System.out.println("Traball " + trabajo.getCodigo() + " no contado: maquina o usuari no registrado");
            } else {
                int tipoMaquina  = -1;
                try {
                    Usuari usuario = llistaUsuaris.cercar(trabajo.getIdUsuario());
                    double importe = trabajo.calcularImporte(maquina, usuario);
                    if (maquina.getTipo().equals("ImpressoraFilament")) tipoMaquina = 0;
                    if (maquina.getTipo().equals("ImpressoraResina")) tipoMaquina = 1;
                    if (maquina.getTipo().equals("TalladoraLaser")) tipoMaquina = 2;
                    porMaquina[tipoMaquina] += importe;
                    for (int j = 0; j < tiposUsuario.length; j++) {
                        if (tiposUsuario[j].equals(usuario.getTipus())) {
                            porUsuario[j] += importe;
                        }
                    }
                    total += importe;
                } catch (LlistaUsuarisElementNoTrobat error) {
                    System.out.println(error.getMessage());
                }
            }
        }

        System.out.println("\nRecaudació per tipus de màquina:");
        for (int i = 0; i < tiposMaquina.length; i++) {
            System.out.println(String.format("\t%s: %.2f euros", tiposMaquina[i], porMaquina[i]));
        }

        System.out.println("Recaudació per tipus de usuari:");
        for (int i = 0; i < tiposUsuario.length; i++) {
            System.out.println(String.format("\t%s: %.2f euros", tiposUsuario[i], porUsuario[i]));
        }
        System.out.println(String.format("TOTAL: %.2f euros", total));
    }
    /**
     * (Función auxiliar)
     * Solicita los parametros necesarios para obtener una fecha y hace comprobaciones para evitar
     * fechas inválidas
     * @param mensaje información sobre la fecha a solicitar
     * @return la fecha seleccionada
     */
    private static LocalDateTime leerFecha(String mensaje) {
        System.out.println(mensaje);

        int ano = leerEntero("Introdueix el any", 1992, 2030);

        boolean anoBisiesto = ((ano % 4) == 0 && (ano % 100) != 0 || (ano % 400) == 0);

        int mes = leerEntero("Introdueix el mes", 1, 12);

        int diaMax;
        if(mes == 1 || mes == 3 || mes == 5 || mes == 7 || mes == 8 || mes == 10 || mes == 12) diaMax = 31;
        else if (mes == 2 && anoBisiesto) diaMax = 29;
        else if (mes == 2) diaMax = 28;
        else diaMax = 30;
        int dia = leerEntero("Introdueix el dia", 1, diaMax);

        int hora = leerEntero("Introdueix hora", 0, 23);
        int minut = leerEntero("Introdueix minut", 0, 59);


        return LocalDateTime.of(ano, mes, dia, hora, minut);
    }

    /**
     * Muestra, para cada máquina, las horas de uso entre dos fechas (ambas incluidas).
     * Se suma la duración de los trabajos acabados dentro del intervalo.
     * @param llistaTreballs lista de trabajos
     * @param llistaMaquines lista de máquinas
     */
    private static void opcion15(LlistaTreballs llistaTreballs, LlistaMaquines llistaMaquines) {
        if (llistaMaquines.esBuida()) {
            System.out.println("No hay ninguna maquina registrada");
            return;
        }
        LocalDateTime inicio = leerFecha("Introdueix els paràmetres de la data incial");
        LocalDateTime fin = leerFecha("Introdueix els paràmetres de la data final");

        try {
            if(fin.isBefore(inicio)) throw new IllegalArgumentException("La data final no pot ser abans de la inicial");
        } catch (IllegalArgumentException error) {
            System.out.println(error.getMessage());
            return;
        }

        System.out.println("\nHores d'ús de cada màquina:");
        for (int i = 0; i < llistaMaquines.getNumMaquines(); i++) {
            Maquina maquina = llistaMaquines.getMaquina(i);
            double horas = llistaTreballs.getHorasUsoMaquina(maquina.getId(), inicio, fin);
            System.out.println("\t" + maquina.getId() + " (" + maquina.getModel() + "): " + horas + "h");
        }
    }


    /**
     * Mètode que permet a l'usuari calcular quin usuari d'un tipus concret ha fet més hores de treball.
     * @param llistaUsuaris     llista d'usuaris on es buscarà l'usuari amb més hores de treball
     * @param llistaTreballs    llista de treballs on es buscaran les hores de treball dels usuaris
     */
    private static void opcion16(LlistaUsuaris llistaUsuaris, LlistaTreballs llistaTreballs)
    {
        System.out.println("De quin tipus d'usuari vols calcular-ho?");
        System.out.println("1. Estudiants");
        System.out.println("2. Investigadors");
        System.out.println("3. Empreses");

        int opcio = 0;
        boolean correcte = false;
        while(!correcte)
        {
            try
            {
                opcio = Integer.parseInt(teclado.nextLine());
                if(opcio < 1 || opcio > 3) throw new IllegalArgumentException();
                correcte = true;
            }
            catch (IllegalArgumentException e)
            {
                System.out.println("Has indicat una opció invàlida.");
            }
        }

        String tipus = "";
        if(opcio == 1)
        {
            tipus = Estudiant.TIPUS;
        }
        else if(opcio == 2)
        {
            tipus = Investigador.TIPUS;
        }
        else
        {
            tipus = Empresa.TIPUS;
        }

        Usuari[] usuaris = llistaUsuaris.getUsuarisPerTipus(tipus);
        if(usuaris.length == 0)
        {
            System.out.println("No hi ha cap usuari d'aquest tipus.");
        }
        else
        {
            Usuari millor = usuaris[0];
            double maxHores = llistaTreballs.getHorasUsoUsuario(millor.getAlies());
            for(int i = 1; i < usuaris.length; i++)
            {
                double hores = llistaTreballs.getHorasUsoUsuario(usuaris[i].getAlies());
                if(hores > maxHores)
                {
                    millor = usuaris[i];
                    maxHores = hores;
                }
            }
            if(maxHores == 0)
            {
                System.out.println("Cap usuari d'aquest tipus ha finalitzat encara cap treball.");
            }
            else
            {
                System.out.println("L'usuari d'aquest tipus que ha fet més hores de treball és:");
                System.out.println(millor);
                System.out.println("Hores de treball: " + maxHores);
            }
        }

    }

    private static void opcion17(LlistaMaquines llistaMaquines, LlistaUsuaris llistaUsuaris, LlistaTreballs llistaTreballs) {

        System.out.println("Vols guardar els canvis? Si (0), No (1)");
        int guardar = 0;
        boolean correcte = false;
        while(!correcte) {
            try {
                guardar = Integer.parseInt(teclado.nextLine());
                if(guardar != 0 && guardar != 1) throw new IllegalArgumentException();
                correcte = true;
            } catch(IllegalArgumentException e) {
                System.out.println("Introduir una opcio valida");
            }
        }
        if(guardar == 0) {
            try {
                llistaMaquines.guardarFitxer(FITXER_MAQUINES);
                System.out.println("Fitxer de maquines guardat correctament");
            } catch(IOException e) {
                System.out.println("Error guardant el fitxer");
            }
            try {
                llistaUsuaris.guardarFitxer(FITXER_USUARIS);
                System.out.println("Fitxer d'usuaris guardat correctament");
            } catch(IOException e) {
                System.out.println("Error guardant el fitxer");
            } catch(IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
            try {
                llistaTreballs.guardar(FITXER_TREBALLS);
                System.out.println("Fitxer de treballs guardat correctament");
            } catch(IOException e) {
                System.out.println("Error guardant el fitxer");
            } catch(IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        } 


    }
}