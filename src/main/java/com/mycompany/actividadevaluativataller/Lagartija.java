package com.mycompany.actividadevaluativataller;

public class Lagartija {
    int estomago;

    public Lagartija() {
        estomago = 0;
    }

    public void comerMosca(Mosca m) {
        estomago += m.getEnergia();
        if (m.tipo == 1) {
            System.out.println("La lagartija comio una mosca azul. Estomago: " + estomago);
        } else if (m.tipo == 2) {
            System.out.println("La lagartija comio una mosca verde. Estomago: " + estomago);
        }
    }

    public void comerDona(Dona d) {
        estomago += d.getEnergia();
        System.out.println("La lagartija comio una dona. Estomago: " + estomago);
    }

    public void mostrarEstado() {
        System.out.println("Nivel del estomago: " + estomago);

        if (estomago < 0) {
            System.out.println("Estado: MUERTA momentoneamente.");
        } else {
            System.out.println("Estado: VIVA.");
        }

        if (estomago >= 10) {
            System.out.println("Esta SACIADA.");
        } else {
            System.out.println("Todavia tiene hambre.");
        }
    }
}

