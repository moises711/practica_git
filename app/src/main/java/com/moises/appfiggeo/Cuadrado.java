package com.moises.appfiggeo;

public class Cuadrado extends Figura {

    private float lado;

    public Cuadrado(float lado) {
        super("Cuadrado");
        this.lado = lado;
    }

    @Override
    public float calcularArea() {

        return lado * lado;
    }

    @Override
    public float calcularPerimetro() {

        return 4 * lado;
    }
}