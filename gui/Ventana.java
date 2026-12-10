package gui;

import javax.swing.*;
import java.awt.*;
import maquinas.*;
import trabajos.*;

public class Ventana extends JFrame{

    private static final long serialVersionUID = 1L;
    
    private JPanel panelFiltros;        // panel donde irán los botones y el TextField de los filtros
    private JButton[] filtroTipo;       // botones para filtrar por tipo de máquina
    private JButton cualquierLab;       // botón para mostrar máquinas de todos los laboratorios
    private JTextField nombreLab;       // campo de texto para indicar el laboratorio que se quiere filtrar
    private JButton filtrarLab;         // boton para filtrar por el laboratorio que se ha indicado en el TextField
    private JPanel panelMaquinas;       // panel para mostrar la cuadrícula de máquinas
    private JTextArea infoMaquina;      // área de texto para mostrar la información de la máquina que se pulsa

    LlistaMaquines lm;
    LlistaTreballs lt;

    private String tipo;
    private String laboratorio;

    public Ventana(String titulo, LlistaMaquines lm, LlistaTreballs lt) {
        super(titulo);
        setSize(900, 900);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        this.lm = lm;
        this.lt = lt;

        panelFiltros = new JPanel(new FlowLayout());    // crea la parte de arriba: los filtros
        filtroTipo = new JButton[4];                    // hay 4 botones para los filtros por tipo de máquina
        for(int i = 0; i < 4; i++)
            filtroTipo[i] = new JButton();
        filtroTipo[0].setText("Todos los tipos");
        filtroTipo[1].setText("Resina");
        filtroTipo[2].setText("Filamento");
        filtroTipo[3].setText("Talladora");
        for(int i = 0; i < 4; i++)
            panelFiltros.add(filtroTipo[i]);            // añade los 4 botones de filtro por tipo al panel
        cualquierLab = new JButton("Todos los labs");
        panelFiltros.add(cualquierLab);                 // añade el botón para no filtrar por laboratorio
        nombreLab = new JTextField(10);
        panelFiltros.add(nombreLab);                    // añade el campo de texto para indicar el lab que se quiere filtrar
        filtrarLab = new JButton("Filtrar");
        panelFiltros.add(filtrarLab);
        add(panelFiltros, BorderLayout.NORTH);

        infoMaquina = new JTextArea(10,10);
        add(infoMaquina, BorderLayout.SOUTH);

        actualizarCuadricula();

        setVisible(true);
    }

    public void cambiarFiltroTipo(String t) {
        tipo = t;
        actualizarCuadricula();
    }

    public void cambiarFiltroLab(String l) {
        laboratorio = l;
        actualizarCuadricula();
    }

    public void actualizarCuadricula() {

        panelMaquinas.removeAll();                      // vacía todas las maquinas

        LlistaMaquines lista = lm;                      // inicialmente, la lista es la misma
        if(tipo.equals("Filamento")) {                  // si hay algún filtro de tipo de máquina, se aplica
            lista.filtrarFilament();
        } else if(tipo.equals("Resina")) {
            lista.filtrarResina();
        } else if(tipo.equals("Talladora")) {
            lista.filtrarLaser();
        }

        if(!laboratorio.isEmpty()) {                    // si hay algún filtro de laboratorio, se aplica
            lista.filtrarPerLaboratori(laboratorio);
        }

        AccionMaquina accion = new AccionMaquina(this);
        for(int i = 0; i < lista.getNumMaquines(); i++) {           // por cada máquina de la lista, crea un botón con su ID y sus trabajos pendientes
            Maquina m = lista.getMaquina(i);
            String id = m.getId();
            int numPendientes = lt.getNumPendientesMaquina(id);
            JButton boton = new JButton(id+ " - "  +numPendientes+ " pendientes");

            if(lt.getEnCurso(id) != null) {
                boton.setBackground(Color.GREEN);
            } else {
                boton.setBackground(Color.GRAY);
            }
            boton.addActionListener(accion);
            panelMaquinas.add(boton);
        }

        panelMaquinas.revalidate();
        panelMaquinas.repaint();
    }

}
