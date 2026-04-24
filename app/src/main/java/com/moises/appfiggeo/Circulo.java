package com.moises.appfiggeo;

public class Circulo extends Figura {

    private float radio;

    public Circulo(float radio) {
        super("Circulo");
        this.radio = radio;
    }

    @Override
    public float calcularArea() {

        return (float) (Math.PI * radio * radio);
    }

    @Override
    public float calcularPerimetro() {

        return (float) (2 * Math.PI * radio);
    }
}