package trabajos;

import java.time.LocalDateTime;
import java.io.*;

import excepciones.CodigoRepetidoException;
import excepciones.EstadoTrabajoIncorrectoException;
import excepciones.ListaTrabajosLlenaException;
import excepciones.MaquinaSaturadaException;
import excepciones.MaquinaVaciaException;
import excepciones.TrabajoInexistenteException;

/**
 * Clase que guarda en una lista los diferentes trabajos de máquinas y usuarios de un taller.
 */
public class LlistaTreballs {
    private Treball[] lista;
    private int numElem;

    /**
     * Constructor: crea una nueva instáncia de LlistaTreballs, con la capacidad máxima indicada por parámetro.
     * @param capacidad es la cantidad máxima de trabajos que caben en el taller.
     * @throws IllegalArgumentException si la capacidad es negativa
     */
    public LlistaTreballs(int capacidad) {
        if(capacidad <= 0) throw new IllegalArgumentException("la capacidad debe ser mayor a 0");
        lista = new Treball[capacidad];
        numElem = 0;
    }

    /**
     * Getter
     * @return cantidad de trabajos en el taller
     */
    public int getNumTrabajos() {
        return numElem;
    }

    /**
     * Getter
     * @param pos posición del trabajo que se quiere consultar
     * @return instancia del trabajo que se quiere consultar
     * @throws IllegalArgumentException si la posición no existe en la lista
     */
    public Treball getTrabajo(int pos) {
        if(pos < 0 || pos >= numElem) throw new IllegalArgumentException("la posicion a consultar debe de existir");
        return lista[pos].copia();
    }

    /**
     * Busca el trabajo con el código indicado por parámetro
     * @param codigo del trabajo
     * @return instancia del trabajo con el código, null si no existe
     */
    public Treball buscarTrabajo(int codigo) {
        Treball t = null;
        int i = 0;
        while(i < numElem && t == null) {
            if(lista[i].getCodigo() == codigo) {
                t = lista[i].copia();
            } else {
                i++;
            }
        }
        return t;
    }

    /**
     * Proporciona un nuevo código para un nuevo trabajo.
     * @return nuevo código.
     */
    public int siguienteCodigo() {
        int codigoMax = 1;
        if(numElem == 0) return codigoMax;
        for(int i = 0; i < numElem; i++) {
            if(lista[i].getCodigo() > codigoMax) codigoMax = lista[i].getCodigo();
        }
        return ++codigoMax;
    }

    /**
     * Inserta un nuevo trabajo en una posición indicada por parámetro en la lista.
     * @param t trabajo
     * @param pos posición
     * @throws IllegalArgumentException si la posición no existe en la lista
     * @throws ListaTrabajosLlenaException si el taller está lleno de trabajos
     */
    private void insertar(Treball t, int pos) throws ListaTrabajosLlenaException{
        if(pos < 0 || pos > numElem) throw new IllegalArgumentException("posicion de la lista inexistente");
        if(numElem == lista.length) throw new ListaTrabajosLlenaException("la lista ya esta llena");
        for(int i = numElem-1; i >= pos; i--) {
            lista[i+1] = lista[i];
        }
        lista[pos] = t.copia();
        numElem++;
    }

    /**
     * Añade un nuevo trabajo al taller ordenado según su fecha de solicitud.
     * @param t trabajo
     * @throws ListaTrabajosLlenaException si el taller está lleno de trabajos.
     * @throws IllegalArgumentException si el trabajo es null
     * @throws CodigoRepetidoException si ya hay un trabajo con ese código.
     */
    public void afegir(Treball t) throws ListaTrabajosLlenaException, IllegalArgumentException, CodigoRepetidoException {
        if(t == null) throw new IllegalArgumentException("trabajo null");
        boolean found = false;
        int i = 0; 
        while(i < numElem && !found) {
            if(lista[i].getCodigo() == t.getCodigo()) {
                found = true;
            } else {
                i++;
            }
        }
        if(found) throw new CodigoRepetidoException("ya hay un trabajo con ese codigo");
        i = 0;
        while(i < numElem && !t.getFechaSolicitud().isBefore(lista[i].getFechaSolicitud())) {
            i++;
        }
        insertar(t, i);
    }

    /**
     * Elimina un trabajo de la lista del taller.
     * @param pos posición del trabajo que se quiere eliminar.
     * @throws IllegalArgumentException si la posición no existe
     */
    private void eliminar(int pos) {
        if(pos < 0 || pos >= numElem) throw new IllegalArgumentException("indicar una posicion existente a eliminar");
        for(int i = pos+1; i < numElem; i++) {
            lista[i-1] = lista[i];
        }
        lista[numElem-1] = null;
        numElem--;
    }

    /**
     * Cancela y elimina un trabajo en espera indicado
     * @param codigo identificador del trabajo
     * @throws EstadoTrabajoIncorrectoException si el trabajo no está en espera 
     * @throws TrabajoInexistenteException si el código no se corresponde con ningún trabajo
     */
    public void cancelar(int codigo) throws EstadoTrabajoIncorrectoException, TrabajoInexistenteException {
        boolean found = false;
        int i = 0;
        while(i < numElem && !found) {
            if(lista[i].getCodigo() == codigo) {
                if(!lista[i].estaEnEspera()) {
                    throw new EstadoTrabajoIncorrectoException("no se puede cancelar un trabajo que no esta pendiente");
                } else {
                    eliminar(i);
                }
                found = true;
            } else {
                i++;
            }
        }
        if(!found) throw new TrabajoInexistenteException("no existe ningun trabajo con ese codigo");
    }

    /**
     * Devuelve el trabajo que está en curso de una determinada máquina.
     * @param idMaquina identificador de la máquina
     * @return copia de la instancia del trabajo que está en curso.
     * @throws IllegalArgumentException si el identificador de la máquina es null
     */
    public Treball getEnCurso(String idMaquina) {
        if(idMaquina == null) throw new IllegalArgumentException("identificador null");
        Treball t = null;
        int i = 0;
        while(i < numElem && t == null) {
            if(lista[i].esDeMaquina(idMaquina) && lista[i].estaEnCurso()) {
                t = lista[i].copia();
            } else {
                i++;
            }
        }
        return t;
    }

    /**
     * Inicia el trabajo pendiente solicitado antes de una máquina.
     * @param idMaquina identificador de la máquina
     * @param ahora fecha y hora actual
     * @return copia de la instancia del trabajo que se ha iniciado
     * @throws EstadoTrabajoIncorrectoException si ha intentado iniciar un trabajo que no está pendiente
     * @throws MaquinaSaturadaException si ya hay un trabajo en curso en la máquina
     * @throws MaquinaVaciaException si no hay ningún trabajo pendiente en la máquina
     * @throws IllegalArgumentException si la fecha y hora o si el identificador son null
     */
    public Treball iniciarSiguiente(String idMaquina, LocalDateTime ahora) throws EstadoTrabajoIncorrectoException, MaquinaSaturadaException, MaquinaVaciaException {
        if(idMaquina == null || ahora == null) throw new IllegalArgumentException("identificador o fecha y hora null");
        if(getEnCurso(idMaquina) != null) throw new MaquinaSaturadaException("Ya hay un trabajo en curso en la maquina");
        int i = 0;
        boolean found = false;
        while(i < numElem && !found) {
            if(lista[i].esDeMaquina(idMaquina) && lista[i].estaEnEspera()) {
                lista[i].iniciar(ahora);
                found = true;
            } else {
                i++;
            }
        }
        if(!found) throw new MaquinaVaciaException("No hay trabajos pendientes en la maquina");
        return lista[i].copia();
    }

    /**
     * Finaliza el trabajo que está en curso de una máquina.
     * @param idMaquina identificador de la máquina
     * @param ahora fecha y hora actual
     * @return copia de la instáncia del trabajo que se ha finalizado
     * @throws EstadoTrabajoIncorrectoException si se intenta finalizar un trabajo que no está en curso
     * @throws MaquinaVaciaException si no hay ningún trabajo en curso que finalizar en la máquina.
     * @throws IllegalArgumentException si el identificador es null
     */
    public Treball finalizarEnCurso(String idMaquina, LocalDateTime ahora) throws EstadoTrabajoIncorrectoException, MaquinaVaciaException{
        if(idMaquina == null) throw new IllegalArgumentException("identificador null");
        if(getEnCurso(idMaquina) == null) throw new MaquinaVaciaException("No hay trabajos en curso en la maquina");
        if(ahora == null) throw new IllegalArgumentException("fecha y hora null");
        Treball t = null;
        int i = 0; 
        while(i < numElem && t == null) {
            if(lista[i].esDeMaquina(idMaquina) && lista[i].estaEnCurso()) {
                lista[i].finalizar(ahora);
                t = lista[i].copia();
            } else {
                i++;
            }
        }
        return t;
    }

    /**
     * Devuelve una instancia de LlistaTreballs con todos los trabajos pendientes de una máquina.
     * @param id identificador de la máquina
     * @return lista de trabajos pendientes
     * @throws ListaTrabajosLlenaException si la lista de trabajos pendientes se llena
     * @throws IllegalArgumentException si el identificador de la maquina es null
     */
    public LlistaTreballs getPendientesDeMaquina(String id) throws ListaTrabajosLlenaException, CodigoRepetidoException{
        if(id == null) throw new IllegalArgumentException("id de maquina null");
        LlistaTreballs sublista = new LlistaTreballs(lista.length);
        for(int i = 0; i < numElem; i++) {
            if(lista[i].esDeMaquina(id) && lista[i].estaEnEspera()) {
                sublista.afegir(lista[i].copia());
            }
        }
        return sublista;
    }

    /**
     * Calcula la cantidad de trabajos pendientes que hay en una máquina.
     * @param id identificador de la máquina
     * @return cantidad de trabajos pendientes
     * @throws IllegalArgumentException si el identificador es null
     */
    public int getNumPendientesMaquina(String id) {
        if(id == null) throw new IllegalArgumentException("id de maquina null");
        int num = 0;
        for(int i = 0; i < numElem; i++) {
            if(lista[i].esDeMaquina(id) && lista[i].estaEnEspera()) {
                num++;
            }
        }
        return num;
    }

    /**
     * Calcula la cantidad de horas que faltan para que un trabajo pueda ser iniciado.
     * @param codigo identificador del trabajo
     * @return suma de las duraciones de todos los trabajos anteriores al trabajo indicado de la máquina
     * @throws TrabajoInexistenteException si no se encuentra el trabajo
     */
    public double getHorasRestantes(int codigo) throws TrabajoInexistenteException{
        double horas = 0;
        int i = 0;
        boolean found = false;
        while(i < numElem && !found) {      // comprueba que el codigo existe
            if(lista[i].getCodigo() == codigo) {
                found = true;
            } else {
                i++;
            }
        }
        if(!found) throw new TrabajoInexistenteException("No se ha encontrado el trabajo");
        String idMaquina = lista[i].getIdMaquina();
        for(i = i-1; i >= 0; i--) {     // acumula las duraciones de todos los trabajos en espera de la máquina que van antes del trabajo en cuestión
            if(lista[i].esDeMaquina(idMaquina) && lista[i].estaEnEspera()) {
                horas += lista[i].getDuracion();
            }
        }
        Treball enCurso = getEnCurso(idMaquina);        // obtiene el trabajo en curso actual
        if(enCurso != null && enCurso.getCodigo() != codigo) horas += enCurso.getDuracion();    // si hay un trabajo en curso y no es el trabajo en cuestión, se suma sus horas tamibién
        return horas;
    }

    /**
     * Calcula la cantidad de horas que se ha utilizado una máquina en un intervalo determinado de tiempo
     * @param id identificador de la máquina
     * @param ini fecha y hora inicial
     * @param fin fecha y hora final
     * @return suma de las duraciones de los trabajos acabados en el intervalo de tiempo indicado
     * @throws IllegalArgumentException si algun parámetro de entrada es null
     */
    public double getHorasUsoMaquina(String id, LocalDateTime ini, LocalDateTime fin) {
        if(id == null || ini == null || fin == null) throw new IllegalArgumentException("argumento null");
        double horas = 0;
        for(int i = 0; i < numElem; i++) {
            if(lista[i].esDeMaquina(id) && lista[i].acabadoEntre(ini, fin)) {
                horas += lista[i].getDuracion();
            }
        }
        return horas;
    }

    /**
     * Calcula la cantidad de trabajos pendientes que tiene un determinado usuario.
     * @param alias del usuario
     * @return cantidad de trabajos que no están acabados del usuario
     * @throws IllegalArgumentException si el alias es null
     */
    public int getNumPendientesUsuario(String alias) {
        if(alias == null) throw new IllegalArgumentException("alias null");
        int num = 0;
        for(int i = 0; i < numElem; i++) {
            if(lista[i].esDeUsuario(alias) && lista[i].estaPendiente()) {
                num++;
            }
        }
        return num;
    }

    /**
     * Devuelve una instancia de LlistaTreballs con todos los trabajos que no están acabados de un usuario
     * @param alias del usuario
     * @return lista de trabajos pendientes
     * @throws ListaTrabajosLlenaException si la lista de trabajos pendientes se llena
     * @throws IllegalArgumentException si el alias es null
     */
    public LlistaTreballs getPendientesDeUsuario(String alias) throws ListaTrabajosLlenaException, CodigoRepetidoException {
        if(alias == null) throw new IllegalArgumentException("alias null");
        LlistaTreballs sublista = new LlistaTreballs(lista.length);
        for(int i = 0; i < numElem; i++) {
            if(lista[i].esDeUsuario(alias) && lista[i].estaPendiente()) {
                sublista.afegir(lista[i].copia());
            }
        }
        return sublista;
    }

    /**
     * Devuelve una instancia de LlistaTreballs con todos los trabajos acabados de un usuario en un determinado mes.
     * @param alias del usuario
     * @param mes mes a consultar
     * @param ano año del mes a consultar
     * @return lista de trabajos acabados en el mes indicado
     * @throws ListaTrabajosLlenaException si la lista de trabajos acabados se llena
     * @throws IllegalArgumentException si el alias es null, o si el mes o el año son incorrectos
     */
    public LlistaTreballs getAcabadosUsuarioMes(String alias, int mes, int ano) throws ListaTrabajosLlenaException, CodigoRepetidoException {
        if(alias == null) throw new IllegalArgumentException("alias null");
        LlistaTreballs sublista = new LlistaTreballs(lista.length);
        for(int i = 0; i < numElem; i++) {
            if(lista[i].esDeUsuario(alias) && lista[i].acabadoAlMes(mes, ano)) {
                sublista.afegir(lista[i].copia());
            }
        }
        return sublista;
    }

    /**
     * Devuelve una instancia de la clase LlistaTreballs con todos los trabajos no acabados del taller.
     * @return lista de trabajos pendientes
     * @throws ListaTrabajosLlenaException si la lista de trabajos pendientes se llena
     */
    public LlistaTreballs getPendientes() throws ListaTrabajosLlenaException, CodigoRepetidoException {
        LlistaTreballs sublista = new LlistaTreballs(lista.length);
        for(int i = 0; i < numElem; i++) {
            if(lista[i].estaPendiente()) {
                sublista.afegir(lista[i].copia());
            }
        }
        return sublista;
    }

    /**
     * Devuelve una instancia de la clase LlistaTreballs con todos los trabajos en espera del taller.
     * @return lista de trabajos en espera
     * @throws ListaTrabajosLlenaException si la lista de trabajos pendientes se llena
     */
    public LlistaTreballs getEnEspera() throws ListaTrabajosLlenaException, CodigoRepetidoException {
        LlistaTreballs sublista = new LlistaTreballs(lista.length);
        for(int i = 0; i < numElem; i++) {
            if(lista[i].estaEnEspera()) {
                sublista.afegir(lista[i].copia());
            }
        }
        return sublista;
    }

    /**
     * Devuelve una instancia de LlistaTreballs con todos los trabajos acabados en un determinado intervalo de tiempo en el taller
     * @param ini fecha inicial
     * @param fin fecha final
     * @return lista de trabajos acabados
     * @throws ListaTrabajosLlenaException si la lista de trabajos acabados se llena
     * @throws IllegalArgumentException si alguna de las fechas y horas es null
     */
    public LlistaTreballs getAcabadosEntre(LocalDateTime ini, LocalDateTime fin) throws ListaTrabajosLlenaException, CodigoRepetidoException {
        if(ini == null || fin == null) throw new IllegalArgumentException("fecha null");
        LlistaTreballs sublista = new LlistaTreballs(lista.length);
        for(int i = 0; i < numElem; i++) {
            if(lista[i].acabadoEntre(ini, fin)) {
                sublista.afegir(lista[i].copia());
            }
        }
        return sublista;
    }

    /**
     * Devuelve la cantidad de horas que un usuario determinado ha utilizado máquinas.
     * @param alias del usuario
     * @return suma de las duraciones de los trabajos acabados del usuario
     * @throws IllegalArgumentException si el alias es null
     */
    public double getHorasUsoUsuario(String alias) {
        if(alias == null) throw new IllegalArgumentException("alias null");
        double horas = 0;
        for(int i = 0; i < numElem; i++) {
            if(lista[i].esDeUsuario(alias) && lista[i].estaAcabado()) {
                horas += lista[i].getDuracion();
            }
        }
        return horas;
    }

    /**
     * Guarda todos los trabajos en un fichero binario serializado
     * @param nomFitxer nombre del fichero
     * @throws IOException si hay algún problema con la escritura del fichero
     * @throws FileNotFoundException si no se puede crear el fichero
     * @throws IllegalArgumentException si el nombre del fichero es null
     */
     public void guardar(String nomFitxer) throws IOException, FileNotFoundException {
        if(nomFitxer == null) throw new IllegalArgumentException("Nombre del fichero null");
        ObjectOutputStream fitxer = new ObjectOutputStream(new FileOutputStream(nomFitxer));
        for(int i = 0; i < numElem; i++) {
            fitxer.writeObject(lista[i]);
        }
        fitxer.close();
    }

    /**
     * Carga todos los trabajos de un fichero binario serializado
     * @param nomFitxer nombre del fichero
     * @throws IOException si hay algún problema con la lectura del fichero
     * @throws ClassNotFoundException si el fichero contiene alguna instancia de una clase que no existe
     * @throws ListaTrabajosLlenaException si la lista de trabajos se llena
     * @throws FileNotFoundException si no existe el fichero
     * @throws IllegalArgumentException si el nombre del fichero es null
     */
    public void cargar(String nomFitxer) throws IOException, FileNotFoundException, ClassNotFoundException, ListaTrabajosLlenaException, CodigoRepetidoException {
        if(nomFitxer == null) throw new IllegalArgumentException("nombre del fichero null");
        FileInputStream fis = new FileInputStream(nomFitxer);
        ObjectInputStream fitxer = new ObjectInputStream(fis);
        while(fis.available() > 0) {
            afegir((Treball) fitxer.readObject());
        }
        fitxer.close();
    }

    /**
     * Devuelve un String con toda la información de la lista de trabajos
     * @return String con toda la info
     */
    public String toString() {
        String txt = "";
        for(int i = 0; i < numElem; i++) {
            txt += lista[i] + "\n";
        }
        return txt;
    }
}
