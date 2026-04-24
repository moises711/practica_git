package com.moises.appfiggeo;


public class Rectangulo extends Figura {

    private float base;
    private float altura;

    public Rectangulo(float base, float altura) {
        super("Rectangulo");
        this.base = base;
        this.altura = altura;
    }

    @Override
    public float calcularArea() {

        return base * altura;
    }

    @Override
    public float calcularPerimetro() {

        return 2 * (base + altura);
    }
}