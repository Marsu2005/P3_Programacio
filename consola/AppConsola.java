package consola;

import excepciones.*;
import maquinas.*;
import trabajos.LlistaTreballs;
import usuarios.*;
import dades.*;

import java.time.LocalDateTime;
import java.util.Scanner;

public class AppConsola {
    static Scanner teclado = new Scanner(System.in);
    public static void main(String[] args) {
        int opcion;
        LlistaMaquines llistaMaquines = new LlistaMaquines(100);
        LlistaUsuaris llistaUsuaris = new LlistaUsuaris(100);
        LlistaTreballs llistaTreballs = new LlistaTreballs(100);
        LocalDateTime ara = LocalDateTime.now(); // para la opción 1
        // Inicializamos con fichero supongo

        mostraMenu();
        opcion = Integer.parseInt(teclado.nextLine());
        while (opcion != 17) {
            switch(opcion) {

            case 1:

            case 2:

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

            case 8:

            case 9:

            case 10:

            case 11:

            case 12:

            case 13:

            case 14:

            case 15:

            case 16:

            case 17:

            default:

                System.out.println("Opcio inexistent");

            }

            mostraMenu();
			opcion = Integer.parseInt(teclado.nextLine());
        }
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
        System.out.println("\n\t8. ");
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
     * @param llistaTreballs llista de treballs on es buscarà la màquina
     * @param llistaMaquines llista de màquines on es buscarà la màquina
     */
    public static void opcion6(LlistaTreballs llistaTreballs, LlistaMaquines llistaMaquines) {
        
    }
}
