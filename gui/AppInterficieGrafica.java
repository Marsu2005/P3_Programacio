package gui;

import java.time.LocalDateTime;

import maquinas.ImpressoraFilament;
import maquinas.ImpressoraResina;
import maquinas.LlistaMaquines;
import maquinas.TalladoraLaser;
import trabajos.LlistaTreballs;
import trabajos.Treball;

public class AppInterficieGrafica {
    
    public static void main(String[] args) throws Exception{


        // DAVID, ESTO LO PUEDES BORRAR TODO, LO HE PUESTO PARA VER SI FUNCIONABA O NO

    LlistaMaquines lm = new LlistaMaquines(100);
    LlistaTreballs lt = new LlistaTreballs(100);

    lm.afegirMaquina(new ImpressoraFilament("F01", "Prusa MK4", "Lab1", 250, 210, 220, 1.75));
    lm.afegirMaquina(new ImpressoraFilament("F02", "Ender 3", "Lab1", 220, 220, 250, 1.75));
    lm.afegirMaquina(new ImpressoraFilament("F03", "Bambu X1", "Lab2", 256, 256, 256, 1.75));
    lm.afegirMaquina(new ImpressoraFilament("F04", "Prusa Mini", "Lab3", 180, 180, 180, 1.75));
    lm.afegirMaquina(new ImpressoraResina("R01", "Form 3", "Lab1", 1000, 25));
    lm.afegirMaquina(new ImpressoraResina("R02", "Saturn", "Lab2", 500, 50));
    lm.afegirMaquina(new ImpressoraResina("R03", "Mars 4", "Lab3", 400, 35));
    lm.afegirMaquina(new TalladoraLaser("L01", "Epilog", "Lab2", 60, 600, 400));
    lm.afegirMaquina(new TalladoraLaser("L02", "Trotec", "Lab2", 80, 1000, 600));
    lm.afegirMaquina(new TalladoraLaser("L03", "Glowforge", "Lab3", 45, 500, 300));

    lt.afegir(new Treball(1, "F01", "anna", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 9, 0), 2, 50));
    lt.afegir(new Treball(2, "F01", "pere", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 10, 0), 3, 80));
    lt.afegir(new Treball(3, "F01", "joan", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 11, 0), 1, 10));
    lt.afegir(new Treball(4, "F01", "marta", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 12, 0), 5, 120));
    lt.afegir(new Treball(5, "F02", "anna", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 1, 9, 30), 4, 90));
    lt.afegir(new Treball(6, "F03", "laura", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 2, 8, 0), 6, 150));
    lt.afegir(new Treball(7, "F03", "pere", Treball.Material.FILAMENTO, LocalDateTime.of(2026, 12, 2, 9, 0), 2, 40));
    lt.afegir(new Treball(8, "R01", "marta", Treball.Material.RESINA, LocalDateTime.of(2026, 12, 1, 10, 0), 4, 200));
    lt.afegir(new Treball(9, "R01", "joan", Treball.Material.RESINA, LocalDateTime.of(2026, 12, 1, 13, 0), 3, 150));
    lt.afegir(new Treball(10, "R02", "laura", Treball.Material.RESINA, LocalDateTime.of(2026, 12, 2, 10, 0), 2, 80));
    lt.afegir(new Treball(11, "L01", "pere", Treball.Material.NINGUNO, LocalDateTime.of(2026, 12, 1, 9, 0), 1.5, 0));
    lt.afegir(new Treball(12, "L02", "anna", Treball.Material.NINGUNO, LocalDateTime.of(2026, 12, 2, 9, 0), 1, 0));
    lt.afegir(new Treball(13, "L02", "joan", Treball.Material.NINGUNO, LocalDateTime.of(2026, 12, 2, 10, 0), 2, 0));
    lt.afegir(new Treball(14, "L02", "marta", Treball.Material.NINGUNO, LocalDateTime.of(2026, 12, 2, 11, 0), 0.5, 0));

    lt.iniciarSiguiente("F01", LocalDateTime.of(2026, 12, 2, 9, 0));
    lt.iniciarSiguiente("F03", LocalDateTime.of(2026, 12, 2, 10, 0));
    lt.iniciarSiguiente("R01", LocalDateTime.of(2026, 12, 2, 9, 0));
    lt.iniciarSiguiente("L02", LocalDateTime.of(2026, 12, 2, 12, 0));

    lt.iniciarSiguiente("F02", LocalDateTime.of(2026, 12, 2, 8, 0));
    lt.finalizarEnCurso("F02", LocalDateTime.of(2026, 12, 2, 12, 0));
    lt.iniciarSiguiente("L01", LocalDateTime.of(2026, 12, 1, 10, 0));
    lt.finalizarEnCurso("L01", LocalDateTime.of(2026, 12, 1, 11, 30));

    new Ventana("Taller", lm, lt);
    }
}
