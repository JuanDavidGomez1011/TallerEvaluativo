package com.mycompany.actividadevaluativataller;

public class Main {
    public static void main(String[] args) {
        Lagartija l = new Lagartija();

        l.comerMosca(new Mosca(1));
        l.comerMosca(new Mosca(2));
        l.comerDona(new Dona());
        l.comerDona(new Dona());

        l.mostrarEstado();

        l.comerMosca(new Mosca(2));
        l.mostrarEstado();
        while (l.estomago < 10) {
            l.comerMosca(new Mosca(2));
        }
        l.mostrarEstado();
    }
}
