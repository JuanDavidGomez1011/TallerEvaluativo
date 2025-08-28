package com.mycompany.actividadevaluativataller;

public class Mosca {
    int tipo; // 1 = azul, 2 = verde

    public Mosca(int tipo) {
        this.tipo = tipo;
    }

    public int getEnergia() {
        if (tipo == 1) {
            return 1;
        } else if (tipo == 2) {
            return 2;
        } else {
            return 0;
        }
    }
}
