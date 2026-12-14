package gui;

import javax.swing.*;

import excepciones.CodigoRepetidoException;
import excepciones.ListaTrabajosLlenaException;
import excepciones.TrabajoInexistenteException;

import java.awt.*;
import maquinas.*;
import trabajos.*;

/**
 * Clase ventana
 * Es la ventana de la interfaz gráfica del taller de máquinas.
 */
public class Ventana extends JFrame{

    private static final long serialVersionUID = 1L;
    
    private JPanel panelFiltros;        // panel donde irán los botones y el TextField de los filtros
    private JButton[] filtroTipo;       // botones para filtrar por tipo de máquina
    private JTextField nombreLab;       // campo de texto para indicar el laboratorio que se quiere filtrar
    private JButton filtrarLab;         // boton para filtrar por el laboratorio que se ha indicado en el TextField
    private JPanel panelMaquinas;       // panel para mostrar la cuadrícula de máquinas
    private JTextArea infoMaquina;      // área de texto para mostrar la información de la máquina que se pulsa

    LlistaMaquines lm;
    LlistaTreballs lt;

    private String tipo = "todos";
    private String laboratorio = "";

    /**
     * Crea la ventana para visualizar el estado de las máquinas del taller, poder filtrarlas
     * por tipo y por laboratorio, y poder acceder a información detallada de una máquina.
     * @param titulo es el titulo de la ventana
     * @param lm es la lista de máquinas
     * @param lt es la lista de trabajos
     */
    public Ventana(String titulo, LlistaMaquines lm, LlistaTreballs lt) {
        super(titulo);
        setSize(900, 900);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        this.lm = lm;
        this.lt = lt;

        AccionFiltro accionFiltro = new AccionFiltro(this);

        panelFiltros = new JPanel(new FlowLayout());    // crea la parte de arriba: los filtros
        filtroTipo = new JButton[4];                    // hay 4 botones para los filtros por tipo de máquina
        for(int i = 0; i < 4; i++)
            filtroTipo[i] = new JButton();
        filtroTipo[0].setText("Tots els tipus");
        filtroTipo[1].setText("Resina");
        filtroTipo[2].setText("Filament");
        filtroTipo[3].setText("Laser");
        for(int i = 0; i < 4; i++) {
            panelFiltros.add(filtroTipo[i]);            // añade los 4 botones de filtro por tipo al panel
            filtroTipo[i].addActionListener(accionFiltro);
        }
        nombreLab = new JTextField(10);
        panelFiltros.add(nombreLab);                    // añade el campo de texto para indicar el lab que se quiere filtrar
        filtrarLab = new JButton("Filtrar laboratori");
        panelFiltros.add(filtrarLab);
        filtrarLab.addActionListener(accionFiltro);
        add(panelFiltros, BorderLayout.NORTH);

        infoMaquina = new JTextArea(10,10);
        add(infoMaquina, BorderLayout.SOUTH);

        panelMaquinas = new JPanel(new GridLayout(0, 5, 10,10));
        add(panelMaquinas, BorderLayout.CENTER);

        actualizarCuadricula();

        setVisible(true);
    }

    /**
     * Cambia el filtro de tipo al indicado por parámetro y actualiza la cuadrícula de máquinas
     * @param t es el tipo de máquina que se quiere filtrar
     */
    public void cambiarFiltroTipo(String t) {
        tipo = t;
        actualizarCuadricula();
    }

    /**
     * Cambia el filtro de laboratorio al indicado por parámetro y actualiza la cuadrícula de máquinas
     * @param l es el laboratorio que se quiere filtrar
     */
    public void cambiarFiltroLab(String l) {
        laboratorio = l;
        actualizarCuadricula();
    }

    /**
     * Getter del nombre del laboratorio
     * @return nombre del laboratorio
     */
    public String getNombreLab() {
        return nombreLab.getText();
    }

    /**
     * Elimina la cuadrícula de máquinas, y vuelve a crear una nueva según los filtros
     * de tipo y de laboratorio, además de asignar un color a cada máquina según si tiene
     * un trabajo en curso o no.
     */
    public void actualizarCuadricula() {

        panelMaquinas.removeAll();                      // vacía todas las maquinas

        LlistaMaquines lista = lm;                      // inicialmente, la lista es la misma
        if(tipo.equals("Filament")) {                  // si hay algún filtro de tipo de máquina, se aplica
            lista = lista.filtrarFilament();
        } else if(tipo.equals("Resina")) {
            lista = lista.filtrarResina();
        } else if(tipo.equals("Laser")) {
            lista = lista.filtrarLaser();
        }

        if(!laboratorio.isEmpty()) {                    // si hay algún filtro de laboratorio, se aplica
            lista = lista.filtrarPerLaboratori(laboratorio);
        }

        AccionMaquina accion = new AccionMaquina(this);
        for(int i = 0; i < lista.getNumMaquines(); i++) {           // por cada máquina de la lista, crea un botón con su ID y sus trabajos pendientes
            Maquina m = lista.getMaquina(i);
            String id = m.getId();
            int numPendientes = lt.getNumPendientesMaquina(id);
            JButton boton = new JButton(id+ " - "  +numPendientes+ " pendents");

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

    /**
     * Muestra la información de la máquina, del trabajo en curso que tiene (si lo tiene) y de 
     * los trabjos pendientes, en un JTextArea.
     * @param id es el identificador de la máquina de la que se quiere mostrar la información.
     */
    public void mostrarDetall(String id) {

        String text = "Info de la maquina:\n" +lm.cercarMaquina(id).toString() + "\n";
        text += "Info del treball en curs:\n" +lt.getEnCurso(id) + "\n";
        text += "Treballs pendents:\n";
        LlistaTreballs pendientes = null;
        try {
            pendientes = lt.getPendientesDeMaquina(id);
        } catch(ListaTrabajosLlenaException e) {
            System.out.println(e.getMessage());
        } catch(CodigoRepetidoException e) {
            System.out.println(e.getMessage());
        }
        try {
            for(int i = 0; i < pendientes.getNumTrabajos(); i++) {
                Treball t = pendientes.getTrabajo(i);
                text += t + "; TEMPS D'ESPERA: " +lt.getHorasRestantes(t.getCodigo())+ "h\n";
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch(TrabajoInexistenteException e) {
            System.out.println(e.getMessage());
        }
        infoMaquina.setText(text);
    }

}
