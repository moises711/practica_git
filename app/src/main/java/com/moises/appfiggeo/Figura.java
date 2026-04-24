package com.moises.appfiggeo;

public abstract class Figura {

    protected String nombre;

    public Figura(String nombre) {
        this.nombre = nombre;
    }

    public abstract float calcularArea();

    public abstract float calcularPerimetro();

    public String getNombre() {
        return nombre;
    }
}