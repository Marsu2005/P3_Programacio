package consola;

import excepciones.*;
import maquinas.*;
import trabajos.LlistaTreballs;
import usuarios.*;
import dades.*;

import java.util.Scanner;

public class AppConsola {
    static Scanner teclado = new Scanner(System.in);
    public static void main(String[] args) {
        int opcion;
        LlistaTreballs llistaTreballs = new LlistaTreballs(100);
        // Inicializamos con fichero supongo

        mostraMenu();
        opcion = Integer.parseInt(teclado.nextLine());
        while (opcion != 17) {
            switch(opcion) {
            case 0:

            case 1:

            case 2:

            case 3:
                opcion3(llistaTreballs);
                break;
            case 4:
                opcion4(llistaTreballs);
                break;
            case 5:
                opcion5(llistaTreballs);
                break;
            case 6:
                opcion6(llistaTreballs);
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
        System.out.println("\n\t17. Sortir.");
        System.out.print("\n\t\t\tIndica una opcio vàlida:\n");
    }

    public static void opcion3(LlistaTreballs llistaTreballs) {}
    public static void opcion4(LlistaTreballs llistaTreballs) {}
    public static void opcion5(LlistaTreballs llistaTreballs) {}
    public static void opcion6(LlistaTreballs llistaTreballs) {}
}
