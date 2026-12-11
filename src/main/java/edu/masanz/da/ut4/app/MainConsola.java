package edu.masanz.da.ut4.app;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.modelo.Nivel;
import edu.masanz.da.ut4.utilidades.Util;
import edu.masanz.da.ut4.vista.consola.GUI;

public class MainConsola {

    public static void main(String[] args) {

            Nivel nivel = Util.generarNivel(0);

            // Completar el primer nivel.
            nivel.mover("D");
            nivel.mover("D");

            System.out.println("Nivel terminado: " + nivel.estaTerminada());
            nivel.mostrarMapa();

            // Reiniciar el nivel.
            nivel.reiniciar();

            System.out.println("Nivel terminado: " + nivel.estaTerminada());
            nivel.mostrarMapa();

            // Volver a completar el nivel.
            nivel.mover("D");
            nivel.mover("D");

            // Pasar al segundo escenario.
            nivel.siguienteNivel();

            System.out.println(nivel.getTitulo());
            System.out.println(nivel.getNumNivel());
            nivel.mostrarMapa();

            // Pasar al tercer escenario.
            nivel.siguienteNivel();

            System.out.println(nivel.getTitulo());
            System.out.println(nivel.getNumNivel());
            nivel.mostrarMapa();
    }
}
