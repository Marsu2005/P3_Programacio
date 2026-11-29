package trabajos;

import java.time.LocalDateTime;

import excepciones.EstadoTrabajoIncorrectoException;
import excepciones.ListaTrabajosLlenaException;
import excepciones.MaquinaSaturadaException;
import excepciones.MaquinaVaciaException;
import excepciones.TrabajoInexistenteException;

public class LlistaTreballs {
    private Treball[] lista;
    private int numElem;

    public LlistaTreballs(int capacidad) {
        if(capacidad <= 0) throw new IllegalArgumentException("la capacidad debe ser mayor a 0");
        lista = new Treball[capacidad];
        numElem = 0;
    }

    public int getNumTrabajos() {
        return numElem;
    }

    public Treball getTrabajo(int pos) {
        if(pos < 0 || pos >= numElem) throw new IllegalArgumentException("la posicion a consultar debe de existir");
        return lista[pos].copia();
    }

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

    public int siguienteCodigo() {
        int codigoMax = 1;
        if(numElem == 0) return codigoMax;
        for(int i = 0; i < numElem; i++) {
            if(lista[i].getCodigo() > codigoMax) codigoMax = lista[i].getCodigo();
        }
        return ++codigoMax;
    }

    private void insertar(Treball t, int pos) throws ListaTrabajosLlenaException{
        if(pos < 0 || pos > numElem) throw new IllegalArgumentException("posicion de la lista inexistente");
        if(numElem == lista.length) throw new ListaTrabajosLlenaException("la lista ya esta llena");
        for(int i = numElem-1; i >= pos; i--) {
            lista[i+1] = lista[i];
        }
        lista[pos] = t.copia();
        numElem++;
    }

    public void afegir(Treball t) throws ListaTrabajosLlenaException {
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
        if(found) throw new IllegalArgumentException("ya hay un trabajo con ese codigo");
        i = 0;
        while(i < numElem && !t.getFechaSolicitud().isBefore(lista[i].getFechaSolicitud())) {
            i++;
        }
        insertar(t, i);
    }

    private void eliminar(int pos) {
        if(pos < 0 || pos >= numElem) throw new IllegalArgumentException("indicar una posicion existente a eliminar");
        for(int i = pos+1; i < numElem; i++) {
            lista[i-1] = lista[i];
        }
        lista[numElem-1] = null;
        numElem--;
    }

    public void cancelar(int codigo) throws EstadoTrabajoIncorrectoException, TrabajoInexistenteException {
        boolean found = false;
        int i = 0;
        while(i < numElem && !found) {
            if(lista[i].getCodigo() == codigo) {
                if(lista[i].getEstado() != Treball.Estado.PENDIENTE) {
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

    public Treball getEnCurso(String idMaquina) {
        Treball t = null;
        int i = 0;
        while(i < numElem && t == null) {
            if(lista[i].esDeMaquina(idMaquina) && lista[i].getEstado() == Treball.Estado.EN_CURSO) {
                t = lista[i].copia();
            } else {
                i++;
            }
        }
        return t;
    }

    public Treball iniciarSiguiente(String idMaquina, LocalDateTime ahora) throws EstadoTrabajoIncorrectoException, MaquinaSaturadaException, MaquinaVaciaException {
        if(getEnCurso(idMaquina) != null) throw new MaquinaSaturadaException("Ya hay un trabajo en curso en la maquina");
        if(ahora == null) throw new IllegalArgumentException("fecha y hora null");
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

    public Treball finalizarEnCurso(String idMaquina, LocalDateTime ahora) throws EstadoTrabajoIncorrectoException, MaquinaVaciaException{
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
        if(t == null) throw new MaquinaVaciaException("No hay trabajos en curso que realizar");
        return t;
    }

    public LlistaTreballs getPendientesDeMaquina(String id) throws ListaTrabajosLlenaException{
        if(id == null) throw new IllegalArgumentException("id de maquina null");
        LlistaTreballs sublista = new LlistaTreballs(lista.length);
        for(int i = 0; i < numElem; i++) {
            if(lista[i].esDeMaquina(id) && lista[i].estaEnEspera()) {
                sublista.afegir(lista[i].copia());
            }
        }
        return sublista;
    }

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

    public double getHorasRestantes(int codigo) throws TrabajoInexistenteException{
        double horas = 0;
        int i = 0;
        boolean found = false;
        while(i < numElem && !found) {
            if(lista[i].getCodigo() == codigo) {
                found = true;
            } else {
                i++;
            }
        }
        if(!found) throw new TrabajoInexistenteException("No se ha encontrado el trabajo");
        String idMaquina = lista[i].getIdMaquina();
        for(i = i-1; i >= 0; i--) {
            if(lista[i].esDeMaquina(idMaquina) && lista[i].estaEnEspera()) {
                horas += lista[i].getDuracion();
            }
        }
        Treball enCurso = getEnCurso(idMaquina);
        if(enCurso != null && enCurso.getCodigo() != codigo) horas += enCurso.getDuracion();
        return horas;
    }

    public double getHorasUsoMaquina(String id, LocalDateTime ini, LocalDateTime fin) {
        if(id == null || ini == null || fin == null) throw new IllegalArgumentException("argumento null");
        if(ini.isAfter(fin)) throw new IllegalArgumentException("la fecha inicial debe ser anterior a la fecha final");
        double horas = 0;
        for(int i = 0; i < numElem; i++) {
            if(lista[i].getIdMaquina().equals(id) && lista[i].acabadoEntre(ini, fin)) {
                horas += lista[i].getDuracion();
            }
        }
        return horas;
    }

    public int getNumPendientesUsuario(String alias) {
        if(alias == null) throw new IllegalArgumentException("alias null");
        int num = 0;
        for(int i = 0; i < numElem; i++) {
            if(lista[i].getIdUsuario().equals(alias) && lista[i].estaPendiente()) {
                num++;
            }
        }
        return num;
    }

    public LlistaTreballs getPendientesDeUsuario(String alias) throws ListaTrabajosLlenaException {
        if(alias == null) throw new IllegalArgumentException("alias null");
        LlistaTreballs sublista = new LlistaTreballs(lista.length);
        for(int i = 0; i < numElem; i++) {
            if(lista[i].getIdUsuario().equals(alias) && lista[i].estaPendiente()) {
                sublista.afegir(lista[i].copia());
            }
        }
        return sublista;
    }

    public LlistaTreballs getAcabadosUsuarioMes(String alias, int mes, int ano) throws ListaTrabajosLlenaException{
        if(alias == null) throw new IllegalArgumentException("alias null");
        LlistaTreballs sublista = new LlistaTreballs(lista.length);
        for(int i = 0; i < numElem; i++) {
            if(lista[i].getIdUsuario().equals(alias) && lista[i].acabadoAlMes(mes, ano)) {
                sublista.afegir(lista[i].copia());
            }
        }
        return sublista;
    }

    public LlistaTreballs getPendientes() throws ListaTrabajosLlenaException{
        LlistaTreballs sublista = new LlistaTreballs(lista.length);
        for(int i = 0; i < numElem; i++) {
            if(lista[i].estaPendiente()) {
                sublista.afegir(lista[i].copia());
            }
        }
        return sublista;
    }

    public LlistaTreballs getAcabadosEntre(LocalDateTime ini, LocalDateTime fin) throws ListaTrabajosLlenaException{
        if(ini == null || fin == null) throw new IllegalArgumentException("fecha null");
        LlistaTreballs sublista = new LlistaTreballs(lista.length);
        for(int i = 0; i < numElem; i++) {
            if(lista[i].acabadoEntre(ini, fin)) {
                sublista.afegir(lista[i].copia());
            }
        }
        return sublista;
    }

    public double getHorasUsoUsuario(String alias) {
        if(alias == null) throw new IllegalArgumentException("alias null");
        double horas = 0;
        for(int i = 0; i < numElem; i++) {
            if(lista[i].getIdUsuario().equals(alias) && lista[i].estaAcabado()) {
                horas += lista[i].getDuracion();
            }
        }
        return horas;
    }
}
