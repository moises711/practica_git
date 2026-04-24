package com.moises.appfiggeo;

public class Rombo extends Figura {

    private float diagonalMayor;
    private float diagonalMenor;

    public Rombo(float dMayor, float dMenor) {
        super("Rombo");
        this.diagonalMayor = dMayor;
        this.diagonalMenor = dMenor;
    }

    @Override
    public float calcularArea() {
        return (diagonalMayor * diagonalMenor) / 2;
    }

    @Override
    public float calcularPerimetro() {
        float lado = (float) Math.sqrt(Math.pow(diagonalMayor / 2, 2) + Math.pow(diagonalMenor / 2, 2));
        return 4 * lado;
    }
}