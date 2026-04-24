package com.moises.appfiggeo;

public class TriangIsosceles extends Triangulo {

    private float ladosIguales;
    private float ladoDesigual;

    // Solo pedimos los lados. La altura la vamos a calcular con Pitágoras internamente.
    public TriangIsosceles(float ladosIguales, float ladoDesigual) {
        // Pasamos 0 como altura al padre porque la calcularemos en sobreescritura
        super("Triangulo Isosceles", ladoDesigual, 0); 
        this.ladosIguales = ladosIguales;
        this.ladoDesigual = ladoDesigual;
    }

    @Override
    public float calcularArea() {
        // Mitad de la base
        double mitadBase = ladoDesigual / 2.0;

        // Validamos que el lado igual sea mayor que la mitad de la base (si no, no es un triángulo real)
        // NOTA: Si el usuario exige una respuesta incluso con datos falsos, quitamos el candado "return 0", 
        // pero la aplicación devolverá 'NaN' (Not a Number) porque la raíz cuadrada de algo negativo no existe.
        
        // Teorema de Pitágoras: h = √(lado² - (base/2)²)
        double alturaPitagoras = Math.sqrt((ladosIguales * ladosIguales) - (mitadBase * mitadBase));

        // Area = (base * h) / 2
        return (float) ((ladoDesigual * alturaPitagoras) / 2.0);
    }

    @Override
    public float calcularPerimetro() {
        return (2 * ladosIguales) + ladoDesigual;
    }

    public float getLadosIguales() {
        return ladosIguales;
    }

    public float getLadoDesigual() {
        return ladoDesigual;
    }
}