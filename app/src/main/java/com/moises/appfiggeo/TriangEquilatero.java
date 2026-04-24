package com.moises.appfiggeo;

public class TriangEquilatero extends Triangulo {

        private float lado;

        public TriangEquilatero(float lado) {
            super("Triangulo Equilatero", lado, (float)(Math.sqrt(3)/2 * lado));
            this.lado = lado;
        }

        @Override
        public float calcularArea() {
            return (float)((Math.sqrt(3) / 4) * lado * lado);
        }

        @Override
        public float calcularPerimetro() {
            return 3 * lado;
        }
    }