package consola;

import excepciones.*;
import maquinas.*;
import usuarios.*;
import trabajos.*;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Scanner;

public class AppConsola {
    static Scanner teclado = new Scanner(System.in);

    private static final String FITXER_TREBALLS = "trabajos.dat";
    private static final String FITXER_MAQUINES = "maquinas.txt";
    private static final String FITXER_USUARIS = "usuarios.txt";
    public static void main(String[] args) {
        int opcion = 0;
        LlistaMaquines llistaMaquines = new LlistaMaquines(100);
        LlistaUsuaris llistaUsuaris = new LlistaUsuaris();
        LlistaTreballs llistaTreballs = new LlistaTreballs(100);
        LocalDateTime ara = LocalDateTime.now(); // para la opción 1
        // Inicializamos con fichero supongo

        try {
            llistaMaquines.carregarFitxer(FITXER_MAQUINES);
        } catch(FileNotFoundException e) {
            System.out.println("Fitxer no trobar");
        } catch(IOException e) {
            System.out.println("Error obrint el fitxer");
        }
        try {
            llistaUsuaris.carregarFitxer(FITXER_USUARIS);
        } catch(FileNotFoundException e) {
            System.out.println("Fitxer no trobat");
        } catch(IOException e) {
            System.out.println("Error obrint el fitxer");
        }
        try {
            llistaTreballs.cargar(FITXER_TREBALLS);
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
        }

        boolean correcte;

        do {

            mostraMenu();
            correcte = false;
            while(!correcte) {
                try {
                    opcion = Integer.parseInt(teclado.nextLine());
                    if(opcion < 1 || opcion > 17) throw new IllegalArgumentException();
                    correcte = true;
                } catch (IllegalArgumentException e) {
                    System.out.println("Indica una opcio valida");
                }
            }
            
            switch(opcion) {

            case 1:
                break;
            case 2:
                break;
            case 3:
                opcion3(llistaMaquines);
                break;
            case 4:
                opcion4(llistaMaquines);
                break;
            case 5:
                opcion5(llistaMaquines);
                break;
            case 6:
                opcion6(llistaTreballs, llistaMaquines);
                break;
            case 7:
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
            case 12:    // trabajos en espera por tipo de máquina
                opcion12(llistaMaquines, llistaTreballs, ara);
                break;
            case 13:
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                break;
            case 17:
                System.out.println("Vols guardar els canvis? Si (0), No (1)");
                int guardar = 0;
                correcte = false;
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
                    } catch(IOException e) {
                        System.out.println("Error guardant el fitxer");
                    }
                    try {
                        llistaUsuaris.guardarFitxer(FITXER_USUARIS);
                    } catch(IOException e) {
                        System.out.println("Error guardant el fitxer");
                    } catch(IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    try {
                        llistaTreballs.guardar(FITXER_TREBALLS);
                    } catch(IOException e) {
                        System.out.println("Error guardant el fitxer");
                    } catch(IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                } 
                break;

            default:
                System.out.println("Opcio inexistent");
            }

        } while (opcion != 17);
    }

    /**
     * Mostra el menú principal de l'aplicació.
     */
    public static void mostraMenu() {
        System.out.println("\n\nOpcions del menu:");
        System.out.println("\n\t1. ");
        System.out.println("\n\t2. ");
        System.out.println("\n\t3. Afegir una nova impressora 3D de filament");
        System.out.println("\n\t4. Afegir una nova impressora 3D de resina");
        System.out.println("\n\t5. Afegir una nova talladora làser");
        System.out.println("\n\t6. Mostrar dades d'una màquina pel seu codi");
        System.out.println("\n\t7. ");
        System.out.println("\n\t8. Enviar treball a una maquina");
        System.out.println("\n\t9. ");
        System.out.println("\n\t10. ");
        System.out.println("\n\t11. ");
        System.out.println("\n\t12. ");
        System.out.println("\n\t13. ");
        System.out.println("\n\t14. ");
        System.out.println("\n\t15. ");
        System.out.println("\n\t16. ");
        System.out.println("\n\t17. Sortir."); // Se podría añadir una opción para guardar los datos antes de salir
        System.out.print("\n\t\t\tIndica una opcio vàlida:\n");
    }

    /**
     * Mètode per afegir una nova impressora 3D de resina a la llista de màquines.
     * Es pregunta per les dades de la màquina i es comprova que són vàlides abans d'afegir-la a la llista.
     * @param llistaMaquines llista de màquines on s'afegirà la nova impressora
     */
    public static void opcion3(LlistaMaquines llistaMaquines) {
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
            }
        }
    }

    /**
     * Afegeix una nova màquina a la llista de màquines.
     * Es pregunta per les dades de la màquina i es comprova que són vàlides abans d'afegir-la a la llista.
     * @param llistaMaquines llista de màquines on s'afegirà la nova màquina
     */
    public static void opcion4(LlistaMaquines llistaMaquines) {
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
            }
        }
    }

    /**
     * Afegeix una nova màquina a la llista de màquines.
     * Es pregunta per les dades de la màquina i es comprova que són vàlides abans d'afegir-la a la llista.
     * @param llistaMaquines llista de màquines on s'afegirà la nova màquina
     */
    public static void opcion5(LlistaMaquines llistaMaquines) {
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
    public static void opcion6(LlistaTreballs llistaTreballs, LlistaMaquines llistaMaquines) {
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
        }

        System.out.println("Temps total estimat per acabar tots els treballs: " + horasAcumuladas + "h");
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
    public static void opcion8(LlistaTreballs llistaTreballs, LlistaMaquines llistaMaquines, LlistaUsuaris llistaUsuaris, LocalDateTime ara) {     // afegir treball

        Usuari usuario = null;

        boolean correcto = false;

        // primero, pide el alias del usuario
        System.out.println("Indicar alies del usuari:");
        String alias = teclado.nextLine();
        int i = 0;
        boolean found = false;
        while(i < llistaUsuaris.getNumUsuaris() && !found) {
            if(llistaUsuaris.getUsuari(i).getAlies().equals(alias)) {
                found = true;
                usuario = llistaUsuaris.getUsuari(i).copia();
            } else {
                i++;
            }
        }
        if(!found) {        // si el usuario no esá registrado, pide todos los datos
            System.out.println("Indica el nombre:");       // primero pide datos generales
            String nombre = teclado.nextLine();
            System.out.println("Indica el correo:");
            String correo = teclado.nextLine();
            System.out.println("Indica el tipo de usuario: empresa (1), estudiante (2) o investigador (3)");
            int tipo = 0;
            while(!correcto) {
                try {
                    tipo = Integer.parseInt(teclado.nextLine());
                    if(tipo < 1 || tipo > 3) throw new NumberFormatException();
                    correcto = true;
                } catch (NumberFormatException e) {
                    System.out.println("Introduce una opción válida");
                }
            }
            switch(tipo) {              // pide datos específicos del tipo de usuario
                case 1:                 // empresa
                    System.out.println("Introduce cif");
                    String cif = teclado.nextLine();
                    System.out.println("Introduce contacto personal:");
                    String contactoPersonal = teclado.nextLine();
                    usuario = new Empresa(alias, nombre, correo, cif, contactoPersonal);
                    break;

                case 2:                 // estudiante
                    System.out.println("Introduce ensenyament:");
                    String ensenyament = teclado.nextLine();
                    System.out.println("Introduce any de inicio:");
                    correcto = false;
                    int any = 0;
                    while(!correcto) {
                        try {
                            any = Integer.parseInt(teclado.nextLine());
                            correcto = true;
                        } catch (NumberFormatException e) {
                            System.out.println("Introduce un numero");
                        }
                    }
                    usuario = new Estudiant(alias, nombre, correo, ensenyament, any);
                    break;

                case 3:                 // investigador
                    System.out.println("Introduce departamento:");
                    String departamento = teclado.nextLine();
                    System.out.println("Introduce el codigo del proyecto:");
                    String codi = teclado.nextLine();
                    usuario = new Investigador(alias, nombre, correo, departamento, codi);
                    break;
            
            }
            
        } else {  // si el usuario sí que está registrado, hay que comprobar que no excede el límite de trabajos pendientes
            if(llistaTreballs.getNumPendientesUsuario(alias) >= usuario.getMaxPendents()) {
                System.out.println("Este usuario ya tiene el maximo de trabajos pendientes");
                return; // sale de la opción
            }
        }

        System.out.println("Introduce el codigo de maquina:");      // pide el código de la máquina
        String codigoMaquina = teclado.nextLine();
        Maquina maquina = llistaMaquines.cercarMaquina(codigoMaquina);
        if(maquina == null) {       // si la máquina no está registrada, sale
            System.out.println("Ninguna maquina esta registrada con ese codigo");
            return; // sale
        }

        System.out.println("Indicar material: filamento (0), resina (1) o ninguno (2)");    // pide el tipo de material
        int codMaterial = 0;
        correcto = false;
        while(!correcto) {
            try {
                codMaterial = Integer.parseInt(teclado.nextLine());
                if(codMaterial < 0 || codMaterial > 2) throw new NumberFormatException();
                correcto = true;
            } catch (NumberFormatException e) {
                System.out.println("Introduce una opcion valida");
            }
        }
        Treball.Material material = Treball.Material.values()[codMaterial];

        System.out.println("Introduce la duracion en horas del trabajo:");
        double duracion = 0;
        correcto = false;
        while(!correcto) {
            try {
                duracion = Double.parseDouble(teclado.nextLine());
                if(duracion <= 0) throw new NumberFormatException();
                correcto = true;
            } catch (NumberFormatException e) {
                System.out.println("Introduce una duracion valida");
            }
        }

        double cantidadMaterial = 0;

        if(material != Treball.Material.NINGUNO) {
            System.out.println("Introducir cantidad de material (en g o mL, segun el tipo de material):");
            correcto = false;
            while(!correcto) {
                try {
                    cantidadMaterial = Double.parseDouble(teclado.nextLine());
                    if(cantidadMaterial <= 0) throw new NumberFormatException();
                    correcto = true;
                } catch (NumberFormatException e) {
                    System.out.println("Introduce una cantidad de material valida");
                }
            }
        }

        try {   // comprueba que la duración, la cantidad de material y el tipo de material corresponden con el tipo de máquina. Sale si no.
            maquina.validarTreball(duracion, cantidadMaterial, material);
        } catch (TrabajoNoValidoException e) {
            System.out.println("La duracion, la cantidad de material o el tipo de material no estan permitidos en esta maquina");
            return;     //sale 
        }

        int codigo = llistaTreballs.siguienteCodigo();
        Treball trabajo = new Treball(codigo, maquina.getId(), alias, material, ara, duracion, cantidadMaterial);
        try {       // añade el trabajo a la lista de trabajos

            llistaTreballs.afegir(trabajo);
        } catch (ListaTrabajosLlenaException e) {
            System.out.println("Lista de trabajos llena");
            return;
        }       // si el usuario es nuevo, lo añade a la lista de usuarios
        if(!found) {
            try {
                llistaUsuaris.afegir(usuario);
            } catch (LlistaUsuarisElementDuplicat e) {
                System.out.println(e.getMessage());
            }
        }

        try {
            System.out.println("Tiempo de espera: " +llistaTreballs.getHorasRestantes(codigo)+ "h");
        } catch (TrabajoInexistenteException e) {
            System.out.println(e.getMessage());
        }  // siempre existirá el trabajo

        System.out.println(String.format("Importe: %.2f euros", trabajo.calcularImporte(maquina, usuario)));
    }

    /**
     * Cancela un trabajo que está en espera, es decir, no está en curso ni está acabado.
     * @param llistaTreballs lista de trabajos
     */
    public static void opcion9(LlistaTreballs llistaTreballs) {
        System.out.println("Lista de trabajos pendientes: ");
        LlistaTreballs listaPendientes = null;
        try {
            listaPendientes = llistaTreballs.getEnEspera();
            System.out.println(listaPendientes);
        } catch (ListaTrabajosLlenaException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Introduce el codigo del trabajo a cancelar:");
        boolean correcto = false;
        int codigo = 0;
        while(!correcto) {
            try {
                codigo = Integer.parseInt(teclado.nextLine());
                correcto = true;
            } catch (NumberFormatException e) {
                System.out.println("Introduce un codigo valido");
            }
        }
        try {
            llistaTreballs.cancelar(codigo);
            System.out.println("Trabajo cancelado correctamente");
        } catch (EstadoTrabajoIncorrectoException e) {
            System.out.println("El trabajo que has intentado cancelar está en curso o acabado");
        } catch (TrabajoInexistenteException e) {
            System.out.println("El codigo indicado no se corresponde con ningun trabajo de la lista");
        }
    }

    /**
     * Inicia el siguiente trabajo en espera que hay en una máquina
     * @param llistaMaquines lista de máquinas
     * @param llistaTreballs lista de trabajos
     * @param ara fecha y hora actual
     */
    public static void opcion10(LlistaMaquines llistaMaquines, LlistaTreballs llistaTreballs, LocalDateTime ara) {
        System.out.println("Indicar identificador de la maquina");
        String identificador = teclado.nextLine();
        Maquina maquina = llistaMaquines.cercarMaquina(identificador);
        if(maquina == null) {
            System.out.println("El codigo introducido no se corresponde con el de ninguna maquina registrada");
            return;
        }

        try {
            Treball trabajoIniciado = null;
            trabajoIniciado = llistaTreballs.iniciarSiguiente(maquina.getId(), ara);
            System.out.println("Trabajo iniciado: " +trabajoIniciado);
        } catch (EstadoTrabajoIncorrectoException e) {
            System.out.println(e.getMessage());
        } catch(MaquinaSaturadaException e) {
            System.out.println("Ya hay un trabajo en curso");
        } catch(MaquinaVaciaException e) {
            System.out.println("No hay ningun trabajo en espera que iniciar");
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
    public static void opcion11(LlistaMaquines llistaMaquines, LlistaTreballs llistaTreballs, LocalDateTime ara) {
        System.out.println("Indicar identificador de la maquina");
        String identificador = teclado.nextLine();
        Maquina maquina = llistaMaquines.cercarMaquina(identificador);
        if(maquina == null) {
            System.out.println("El codigo introducido no se corresponde con el de ninguna maquina registrada");
            return;
        }

        try {
            Treball trabajoFinalizado = llistaTreballs.finalizarEnCurso(maquina.getId(), ara);
            System.out.println("Trabajo finalizado: " +trabajoFinalizado);
        } catch(EstadoTrabajoIncorrectoException e) {
            System.out.println(e.getMessage());
        } catch (MaquinaVaciaException e) {
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void opcion12(LlistaTreballs llistaTreballs, LlistaMaquines llistaMaquines, LocalDateTime ara) {
        LlistaTreballs enEspera;

        try {
            enEspera = llistaTreballs.getEnEspera();
        } catch (ListaTrabajosLlenaException error) {
            System.out.println(error.getMessage());
            return;
        }

        for (int tipo = 0; tipo < 3; tipo++) {
            if(tipo == 0) System.out.println("\nImpressores de Filament:");
            if(tipo == 1) System.out.println("\nImpressores de Resina:");
            if(tipo == 2) System.out.println("\nTalladoras Làser:");
            boolean hayTrabajos = false;

            for (int i = 0; i <enEspera.getNumTrabajos(); i++) {
                Treball trabajo = enEspera.getTrabajo(i);
                Maquina maquina = llistaMaquines.cercarMaquina(trabajo.getIdMaquina());
                int tipoMaquina = -1;
                if (maquina instanceof ImpressoraFilament) tipoMaquina = 0;
                if (maquina instanceof ImpressoraResina) tipoMaquina = 1;
                if (maquina instanceof TalladoraLaser) tipoMaquina = 2;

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
                System.out.println("No hay trabajos en espera");
            }
        }
    }







}