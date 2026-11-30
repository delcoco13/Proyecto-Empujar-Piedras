package edu.masanz.da.ut4.modelo;

public class Personaje {

    private int fila;
    private int columna;

    /**
     * Crea un personaje en la posicion que le digamos
     *
     * @param fila es la fila inicial de personaje
     * @param columna es la columna inicial del personaje.
     */

    public Personaje(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    /**
     * Devuelve la fila actual del personaje
     * @return fila actual
     */
    public int getFila() {
        return fila;
    }

    /**
     * Modifica la fila del personaje con la fila que le digamos
     * @param fila nueva fila
     */
    public void setFila(int fila) {
        this.fila = fila;
    }

    /**
     * Devuelve la columna actual del personaje
     * @return columna actual
     */

    public int getColumna() {
        return columna;
    }

    /**
     * Modifica la columna del personaje con la columna que le digamos
     * @param columna nueva columna
     */
    public void setColumna(int columna) {
        this.columna = columna;
    }
}
