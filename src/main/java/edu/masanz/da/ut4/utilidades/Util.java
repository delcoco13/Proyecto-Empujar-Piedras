package edu.masanz.da.ut4.utilidades;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.modelo.Nivel;

public class Util {

    public static Nivel generarNivel(int n) {
        if (n < 0 || n >= getTotalNiveles()){return null;}

        Nivel nivel = null;
        int idxDesde = 0;
        int idxHasta = Const.NIVELES.length();
        String txtBloque = "";
        for (int i = 0; i < n; i++) {
            idxDesde = Const.NIVELES.indexOf("---", idxDesde) + 4;
        }

        idxHasta = Const.NIVELES.indexOf("---", idxDesde);
        if (idxHasta == -1){
            idxHasta = Const.NIVELES.length();
        }

        txtBloque = Const.NIVELES.substring(idxDesde, idxHasta);

        String titulo = txtBloque.substring(0, txtBloque.indexOf('\n'));
        String txtNivel = txtBloque.substring(txtBloque.indexOf('\n')+1, txtBloque.length());
        nivel = new Nivel(titulo, txtNivel, n);
        return nivel;
    }

    public static int getTotalNiveles() {
        int numNiveles = 0;
        if (Const.NIVELES.isBlank()){return 0;}
        int idxSeparador = Const.NIVELES.indexOf("---");
        if (idxSeparador == -1){return 1;}
        numNiveles = 1;
        while (idxSeparador != -1) {
            idxSeparador = Const.NIVELES.indexOf("---", idxSeparador + 3);
            numNiveles++;
        }
        return numNiveles;
//        String[] a = Const.NIVELES.split("---\n");
//        return a.length;
    }
}
