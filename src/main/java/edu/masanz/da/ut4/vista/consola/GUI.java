package edu.masanz.da.ut4.vista.consola;

import java.sql.SQLOutput;
import java.util.Scanner;

public class GUI {

    /**
     * Declaramos un atributo de tipo Scanner para no tener que declararlo cada vez
     */
    private static Scanner scanner = new Scanner(System.in);


    /**
     * Muestra el tiutlo
     */
    public static void mostrarTitulo() {
        mostrarMensaje("PROYECTO UT4");
    }

    /**
     * Muestra el menu con sus opciones
     */
    public static void mostrarMenu() {
        System.out.println("Opciones disponibles: \n" +
                "   W. Mover arriba\n" +
                "   A. Mover izquierda\n" +
                "   S. Mover abajo\n" +
                "   D. Mover derecha\n" +
                "   0. Salir");
    }

    /**
     * Muestra el simbolo dentro de corchetes "[]"
     * @param simbolo el simbolo de la casillla
     */
    public static void mostrarCasilla(String simbolo) {
        System.out.println("[" + simbolo + "]");
    }

    /**
     * Añade una linea
     */
    public static void nuevaLinea() {
        System.out.println();
    }

    /**
     * Muestra el mensaje que queramos
     * @param mensaje el texto que tenemos que introducir
     */
    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    /**
     * Le pide una accion al usuario, la devuelve en mayusculas
     * @return devuelve 0 si esta vacio, sino devuelve la accion
     */
    public static String pedirAccion() {
        mostrarMensaje("Introduce una accion: ");
        String accion = scanner.nextLine().toUpperCase();

        if (accion.isBlank()){
            return "0";
        }
        return accion;
    }

}
