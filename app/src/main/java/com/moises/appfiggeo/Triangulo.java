package com.moises.appfiggeo;

public abstract class Triangulo extends Figura {

    protected float base;
    protected float altura;
    protected String tipoTriangulo;

    public Triangulo(String nombre, float base, float altura) {
        super(nombre);
        this.base = base;
        this.altura = altura;
    }

    public boolean existeTriangulo(float a, float b, float c) {
        return (a + b > c) && (a + c > b) && (b + c > a);
    }
}