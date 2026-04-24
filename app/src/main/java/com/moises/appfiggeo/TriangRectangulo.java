package com.moises.appfiggeo;

public class TriangRectangulo extends Triangulo {

    public TriangRectangulo(float base, float altura) {
        super("Triangulo Rectangulo", base, altura);
    }

    @Override
    public float calcularArea() {
        return (base * altura) / 2;
    }

    @Override
    public float calcularPerimetro() {
        // En un Triángulo Rectángulo, la hipotenusa (ladoC) se calcula con Pitágoras: c = √(a² + b²)
        float hipotenusa = (float) Math.sqrt((base * base) + (altura * altura));
        
        // El perímetro es la suma de los dos catetos (base y altura) más la hipotenusa
        return base + altura + hipotenusa;
    }
}