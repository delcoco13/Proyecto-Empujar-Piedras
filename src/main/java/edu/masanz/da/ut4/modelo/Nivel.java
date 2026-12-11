package edu.masanz.da.ut4.modelo;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.utilidades.Util;
import edu.masanz.da.ut4.vista.consola.GUI;

import java.util.IllegalFormatCodePointException;

public class Nivel {

    private String titulo;
    private int numNivel;
    private String nivelIncial;
    private String nivelActual;
    private Personaje personaje;


    /**
     * Crear un nivel con su titulo, tablero y numero
     * @param titulo EL titulo del nivel
     * @param numNivel El numero del nivel
     * @param nivel El texto inicial del tablero
     */
    public Nivel(String titulo, String nivel, int numNivel) {
        this.titulo = titulo;
        this.numNivel = numNivel;
        this.nivelIncial = nivel;
        this.nivelActual = nivel;

        this.personaje = buscarPersonaje();

    }

    /**
     * Busca el personaje dentro del tabler actual
     * @return Personaje encontrado o null si no existe
     */
    public Personaje buscarPersonaje() {
        int idxPersonaje = nivelActual.indexOf(Const.JUGADOR);

        if (idxPersonaje == -1){
            return null;
        }

        int longitudFila = nivelActual.indexOf('\n') + 1;
        int fila = idxPersonaje / longitudFila;
        int columna = idxPersonaje % longitudFila;
        return new Personaje(fila, columna);
    }

    /**
     * Obtiene el simbolo de la casilla
     * @param fila Fila de la casilla
     * @param columna Columna de la casilla
     * @return Simbolo de la casilla o null si no existe
     */
    public String obtenerCasilla(int fila, int columna) {
        if (!contiene(fila, columna)){return null;}
        int idx = fila * (getColumnas() + 1) + columna;
        return nivelActual.substring(idx, idx + 1);
    }

    /**
     * Modifica el simbolo de una casilla
     * @param fila Fila de la casilla
     * @param columna Columna de la casilla
     * @param casilla Nuevo simbolo de la casilla
     */
    public void modificarCasilla(int fila, int columna, String casilla) {
        if (!contiene(fila, columna)){return;}
        int idx = fila * (getColumnas() + 1) + columna;

        nivelActual = nivelActual.substring(0, idx) + casilla + nivelActual.substring(idx + 1);
    }

    /**
     * Comprubea si una posicion pertenece al tablero
     * @param fila Fila que se quiere comprobar
     * @param columna Columna que se quiere comprobar
     * @return true si la posicion existe
     */
    public boolean contiene(int fila, int columna) {
        if (fila >= 0 && fila < getFilas()
                && columna >= 0 && columna < getColumnas()){
            return true;
        }
        return false;
    }

    /**
     * Obtiene el numero de filas del tablero
     * @return Devuelve el numero de filas.
     */
    public int getFilas() {
        int filas = 0;
        for (int i = 0; i < nivelActual.length(); i++) {
            if (nivelActual.charAt(i) == '\n'){
                filas++;
            }
        }
        return filas;
    }

    /**
     * Obtiene el numero de columnas
     * @return Numero de columnas
     */
    public int getColumnas() {
        return nivelActual.indexOf('\n');
    }

    /**
     * Comprueba si quedan piedras en el mapa
     * @return true si no quedan piedras, false si quedan
     */
    public boolean estaTerminada() {
        if (nivelActual.contains(Const.PIEDRA)) {
            return false;
        }
        return true;
    }

    /**
     * Mueve al personaje o empuja la piedra
     * @param accion Direccion del movimiento
     * @return true si realiza movimiento, false si no lo realiza
     */
    public boolean mover(String accion) {
        if (accion == null || estaTerminada()){return false;}

        int fila = personaje.getFila();
        int columna = personaje.getColumna();

        int cambioFila = 0;
        int cambioColumna = 0;

        switch (accion){
            case "W":
                cambioFila = -1;
                break;
            case "A":
                cambioColumna = -1;
                break;
            case "S":
                cambioFila = 1;
                break;
            case "D":
                cambioColumna = 1;
                break;
            default:
                return false;
        }

        int nuevaFila = fila + cambioFila;
        int nuevaColumna = columna + cambioColumna;

        if (!contiene(nuevaFila, nuevaColumna)){return false;}
        String casilla = obtenerCasilla(nuevaFila, nuevaColumna);

        if (Const.LIBRE.equals(casilla)){
            modificarCasilla(fila, columna, Const.LIBRE);
            modificarCasilla(nuevaFila, nuevaColumna, Const.JUGADOR);
            personaje.setFila(nuevaFila);
            personaje.setColumna(nuevaColumna);

            return true;
        }
        if (Const.PIEDRA.equals(casilla)){
            int filaPiedra = nuevaFila + cambioFila;
            int columnaPiedra = nuevaColumna + cambioColumna;

            if (!contiene(filaPiedra, columnaPiedra)){
                return false;
            }
            String casillaPiedra = obtenerCasilla(filaPiedra, columnaPiedra);

            if (Const.LIBRE.equals(casillaPiedra) || Const.DESTINO.equals(casillaPiedra)){
                if (Const.DESTINO.equals(casillaPiedra)) {
                    modificarCasilla(filaPiedra, columnaPiedra, Const.COLOCADA);
                } else {
                    modificarCasilla(filaPiedra, columnaPiedra, Const.PIEDRA);
                }

                modificarCasilla(fila, columna, Const.LIBRE);
                modificarCasilla(nuevaFila, nuevaColumna, Const.JUGADOR);

                personaje.setFila(nuevaFila);
                personaje.setColumna(nuevaColumna);
                return true;
            }
        }
        return false;
    }

    /**
     * Muestra el mapa
     */
    public void mostrarMapa() {
        GUI.nuevaLinea();
        for (int fila = 0; fila < getFilas(); fila++) {
            for (int columna = 0; columna < getColumnas(); columna++) {
                String casilla = obtenerCasilla(fila, columna);
                GUI.mostrarCasilla(casilla);
            }
            GUI.nuevaLinea();
        }

    }

    /**
     * Gestiona la accion de los movimientos
     * @param accion Accion que se va a realizar
     */
    public void gestionarAccion(String accion) {
        switch (accion){
            case "W":
            case "A":
            case "S":
            case "D":
                boolean movimiento = mover(accion);
                if (movimiento){
                    int fila = personaje.getFila();
                    int columna = personaje.getColumna();

                    GUI.mostrarMensaje("Te has desplazado a la fila "
                                        + fila + ", columna " + columna + ".");
                }
                break;

            case "0":
                break;
            default:
                GUI.mostrarMensaje("Accion desconocida");
                break;
        }
    }

    /**
     * Devuelve el titulo
     * @return Titulo del nivel
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * Recupera el estado inicial
     */
    public void reiniciar() {
        nivelActual = nivelIncial;
        personaje = buscarPersonaje();
    }

    /**
     * Cargar el siguiente nivel
     */
    public void siguienteNivel() {
        if (numNivel+ 1 >= Util.getTotalNiveles()){
            return;
        }

        Nivel nuevoNivel = Util.generarNivel(numNivel +1);

        this.titulo = nuevoNivel.titulo;
        this.numNivel = nuevoNivel.numNivel;
        this.nivelIncial = nuevoNivel.nivelIncial;
        this.nivelActual = nuevoNivel.nivelActual;
        this.personaje = nuevoNivel.personaje;
    }

    /**
     * Obtiene el numero del nivel
     * @return Numero del nivel
     */
    public int getNumNivel() {
        return numNivel;
    }

    /**
     * Obtiene el nivel inicial
     * @return texto original del tablero
     */
    public String getNivelInicial() {
        return nivelIncial;
    }
}
