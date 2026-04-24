package com.moises.appfiggeo;

public class TrianguloEscaleno extends Figura {

    private float ladoa;
    private float ladob;
    private float ladoc;

    public TrianguloEscaleno(float a, float b, float c) {
        super("Triangulo Escaleno");
        this.ladoa = a;
        this.ladob = b;
        this.ladoc = c;
    }

    @Override
    public float calcularPerimetro() {
        return ladoa + ladob + ladoc;
    }

    @Override
    public float calcularArea() {
        // Validación básica: Para formar un triángulo, la suma de 2 lados siempre debe ser mayor al 3ro
        if((ladoa + ladob <= ladoc) || (ladoa + ladoc <= ladob) || (ladob + ladoc <= ladoa)){
           return 0; // "No es un triángulo válido"
        }
        
        // FÓRMULA DE HERÓN
        // Paso 1: Sacar el semiperímetro (s)
        float s = calcularPerimetro() / 2;
        
        // Paso 2: Aplicar la raíz cuadrada de: s(s-a)(s-b)(s-c)
        double contenidoRaiz = s * (s - ladoa) * (s - ladob) * (s - ladoc);
        
        return (float) Math.sqrt(contenidoRaiz);
    }
}