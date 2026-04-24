package com.moises.appfiggeo;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.moises.appfiggeo.R;
import com.moises.appfiggeo.Circulo;
import com.moises.appfiggeo.Cuadrado;
import com.moises.appfiggeo.Figura;
import com.moises.appfiggeo.Rectangulo;
import com.moises.appfiggeo.Rombo;
import com.moises.appfiggeo.TriangIsosceles;

public class MainActivity extends AppCompatActivity {

    LinearLayout layoutOpcionesFiguras; // Nuevo reemplazo de Spinner
    LinearLayout layoutAtributos;
    Button btnCalcular;
    TextView txtArea, txtPerimetro;

    // Variables para gestionar la selección
    int figuraSeleccionadaIndex = 0;

    // Nuevas variables para el diseño visual
    View layoutFiguraVisual;
    ImageView imgFiguraResult;
    TextView txtMedidaTop, txtMedidaBottom, txtMedidaLeft, txtMedidaRight;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Referencias a los elementos de la interfaz
        layoutOpcionesFiguras = findViewById(R.id.layoutOpcionesFiguras);
        layoutAtributos = findViewById(R.id.layoutAtributos);
        btnCalcular = findViewById(R.id.btnCalcular);
        txtArea = findViewById(R.id.txtArea);
        txtPerimetro = findViewById(R.id.txtPerimetro);

        // Enlazar referencias del layout visual interactivo
        layoutFiguraVisual = findViewById(R.id.layoutFiguraVisual);
        imgFiguraResult = findViewById(R.id.imgFiguraResult);
        txtMedidaTop = findViewById(R.id.txtMedidaTop);
        txtMedidaBottom = findViewById(R.id.txtMedidaBottom);
        txtMedidaLeft = findViewById(R.id.txtMedidaLeft);
        txtMedidaRight = findViewById(R.id.txtMedidaRight);

        // Nombres e Iconos de las figuras
        String[] figuras = {"Círculo", "Rectángulo", "Cuadrado", "Rombo", "Trapecio", "Equifromula del tlátero", "Isósceles", "Escaleno", "Rectángulo(Tr)"};
        int[] iconos = {
                R.drawable.shape_circulo, R.drawable.shape_rectangulo, R.drawable.shape_cuadrado,
                 R.drawable.shape_rombo, R.drawable.shape_trapecio,
                R.drawable.shape_triangulo, R.drawable.shape_triangulo, R.drawable.shape_triangulo_escaleno, R.drawable.shape_triangulo_rectangulo
        };

        // Construir Carrusel Visual (Estilo Botones Píldora/Chips)
        for (int i = 0; i < figuras.length; i++) {
            final int index = i;
            
            LinearLayout itemLayout = new LinearLayout(this);
            itemLayout.setOrientation(LinearLayout.HORIZONTAL); // Orientación horizontal: [Icono | Texto]
            itemLayout.setGravity(android.view.Gravity.CENTER_VERTICAL);
            itemLayout.setPadding(32, 16, 32, 16); // Relleno interno del botón
            
            // Márgenes para separar los botones entre sí
            LinearLayout.LayoutParams itemParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            itemParams.setMargins(12, 8, 12, 16);
            itemLayout.setLayoutParams(itemParams);

            // Fondo por defecto (borde gris)
            itemLayout.setBackgroundResource(R.drawable.bg_chip_normal);
            
            // Icono
            ImageView icon = new ImageView(this);
            icon.setImageResource(iconos[i]);
            // Icono más pequeño para que quepa bien al lado del texto
            icon.setLayoutParams(new LinearLayout.LayoutParams(60, 60)); 
            
            // Texto
            TextView label = new TextView(this);
            label.setText(figuras[i]);
            label.setTextSize(15f);
            label.setPadding(20, 0, 0, 0); // Separar el texto del icono
            
            itemLayout.addView(icon);
            itemLayout.addView(label);
            
            itemLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    seleccionarFigura(index);
                }
            });
            
            layoutOpcionesFiguras.addView(itemLayout);
        }

        // Evento Botón Calcular
        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcular();
            }
        });

        // Inicializar con la primera figura seleccionada
        seleccionarFigura(0);
    }

    private void seleccionarFigura(int position) {
        figuraSeleccionadaIndex = position;

        // Pintar el fondo del botón seleccionado y restaurar los demás
        for(int i = 0; i < layoutOpcionesFiguras.getChildCount(); i++){
            View view = layoutOpcionesFiguras.getChildAt(i);
            if(i == position){
                view.setBackgroundResource(R.drawable.bg_chip_selected); 
            } else {
                view.setBackgroundResource(R.drawable.bg_chip_normal);
            }
        }

        // Ocultar el resultado visual anterior
        layoutFiguraVisual.setVisibility(View.GONE);

        // Limpiar campos anteriores
        layoutAtributos.removeAllViews();

        switch (position) {
            case 0: // Círculo
                crearCampo("Radio");
                break;
            case 1: // Rectángulo
                crearCampo("Base");
                crearCampo("Altura");
                break;
            case 2: // Cuadrado
                crearCampo("Lado");
                break;
            case 3: // Rombo
                crearCampo("Diagonal Mayor");
                crearCampo("Diagonal Menor");
                break;
            case 4: // Trapecio
                crearCampo("Base Mayor");
                crearCampo("Base Menor");
                crearCampo("Altura");
                break;
            case 5: // Triangulo Equilátero
                crearCampo("Lado");
                break;
            case 6: // Triangulo Isósceles
                crearCampo("Lados Iguales");
                crearCampo("Lado Diferente");
                break;
            case 7: // Triangulo Escaleno
                crearCampo("Lado 1");
                crearCampo("Lado 2");
                crearCampo("Lado 3");
                break;
            case 8: // Triángulo Rectángulo
                crearCampo("Base (Cateto adyacente)");
                crearCampo("Altura (Cateto opuesto)");
                break;
        }
    }

    private void calcular() {
        int selection = figuraSeleccionadaIndex;
        Figura figura = null;

        try {
            // Ocultar todos los textos del mockup flotante por defecto
            txtMedidaTop.setVisibility(View.GONE);
            txtMedidaBottom.setVisibility(View.GONE);
            txtMedidaLeft.setVisibility(View.GONE);
            txtMedidaRight.setVisibility(View.GONE);

            switch (selection) {
                case 0: // Círculo
                    float radio = getValor(0);
                    figura = new Circulo(radio);
                    // Mockup visual
                    txtMedidaRight.setText("r=" + radio);
                    txtMedidaRight.setVisibility(View.VISIBLE);
                    imgFiguraResult.setImageResource(R.drawable.shape_circulo);
                    break;
                case 1: // Rectángulo
                    float baseR = getValor(0);
                    float alturaR = getValor(1);
                    figura = new Rectangulo(baseR, alturaR);
                    // Mockup visual
                    txtMedidaBottom.setText(String.valueOf(baseR));
                    txtMedidaBottom.setVisibility(View.VISIBLE);
                    txtMedidaLeft.setText(String.valueOf(alturaR));
                    txtMedidaLeft.setVisibility(View.VISIBLE);
                    imgFiguraResult.setImageResource(R.drawable.shape_rectangulo);
                    break;
                case 2: // Cuadrado
                    float ladoC = getValor(0);
                    figura = new Cuadrado(ladoC);
                    // Mockup visual
                    txtMedidaBottom.setText(String.valueOf(ladoC));
                    txtMedidaBottom.setVisibility(View.VISIBLE);
                    txtMedidaLeft.setText(String.valueOf(ladoC));
                    txtMedidaLeft.setVisibility(View.VISIBLE);
                    imgFiguraResult.setImageResource(R.drawable.shape_cuadrado);
                    break;
                case 3: // Rombo
                    float diagonalMayor = getValor(0);
                    float diagonalMenor = getValor(1);
                    figura = new Rombo(diagonalMayor, diagonalMenor);
                    // Mockup visual
                    txtMedidaTop.setText("D=" + diagonalMayor);
                    txtMedidaTop.setVisibility(View.VISIBLE);
                    txtMedidaRight.setText("d=" + diagonalMenor);
                    txtMedidaRight.setVisibility(View.VISIBLE);
                    imgFiguraResult.setImageResource(R.drawable.shape_rombo);
                    break;
                case 4: // Trapecio
                    float baseMay = getValor(0);
                    float baseMen = getValor(1);
                    float alturaTrap = getValor(2);
                    figura = new Trapecio(baseMay, baseMen, alturaTrap);
                    // Mockup visual
                    txtMedidaBottom.setText("B=" + baseMay);
                    txtMedidaBottom.setVisibility(View.VISIBLE);
                    txtMedidaTop.setText("b=" + baseMen);
                    txtMedidaTop.setVisibility(View.VISIBLE);
                    txtMedidaLeft.setText("h=" + alturaTrap);
                    txtMedidaLeft.setVisibility(View.VISIBLE);
                    imgFiguraResult.setImageResource(R.drawable.shape_trapecio);
                    break;
                case 5: // Triangulo Equilátero
                    float ladoEq = getValor(0);
                    figura = new TriangEquilatero(ladoEq);
                    // Mockup visual
                    txtMedidaBottom.setText("L=" + ladoEq);
                    txtMedidaBottom.setVisibility(View.VISIBLE);
                    txtMedidaLeft.setText("L=" + ladoEq);
                    txtMedidaLeft.setVisibility(View.VISIBLE);
                    txtMedidaRight.setText("L=" + ladoEq);
                    txtMedidaRight.setVisibility(View.VISIBLE);
                    imgFiguraResult.setImageResource(R.drawable.shape_triangulo); // Usa el triángulo normal para equilátero
                    break;
                case 6: // Triangulo Isósceles
                    float ladosIg = getValor(0);
                    float ladoDif = getValor(1);
                    
                    // Ahora la clase solo requiere los dos campos que pides, ella calculará la altura
                    figura = new TriangIsosceles(ladosIg, ladoDif); 
                    
                    // Mockup visual
                    txtMedidaBottom.setText("b=" + ladoDif);
                    txtMedidaBottom.setVisibility(View.VISIBLE);
                    txtMedidaLeft.setText("L=" + ladosIg);
                    txtMedidaLeft.setVisibility(View.VISIBLE);
                    txtMedidaRight.setText("L=" + ladosIg);
                    txtMedidaRight.setVisibility(View.VISIBLE);
                    imgFiguraResult.setImageResource(R.drawable.shape_triangulo);
                    break;
                case 7: // Triangulo Escaleno
                    // Asumiendo que tu clase Triangulo Escaleno pide 3 lados distintos
                    float lado1 = getValor(0);
                    float lado2 = getValor(1);
                    float lado3 = getValor(2);
                    
                    // AHORA SÍ usa su propia clase con la regla de Herón calculada correctamente
                    figura = new TrianguloEscaleno(lado1, lado2, lado3); 
                    
                    // Mockup visual
                    txtMedidaBottom.setText("L1=" + lado1);
                    txtMedidaBottom.setVisibility(View.VISIBLE);
                    txtMedidaLeft.setText("L2=" + lado2);
                    txtMedidaLeft.setVisibility(View.VISIBLE);
                    txtMedidaRight.setText("L3=" + lado3);
                    txtMedidaRight.setVisibility(View.VISIBLE);
                    imgFiguraResult.setImageResource(R.drawable.shape_triangulo_escaleno);
                    break;
                case 8: // Triángulo Rectángulo
                    float baseTR = getValor(0);
                    float alturaTR = getValor(1);
                    figura = new TriangRectangulo(baseTR, alturaTR);
                    // Mockup visual
                    txtMedidaBottom.setText("b=" + baseTR);
                    txtMedidaBottom.setVisibility(View.VISIBLE);
                    txtMedidaLeft.setText("h=" + alturaTR);
                    txtMedidaLeft.setVisibility(View.VISIBLE);
                    // Mostramos la hipotenusa calculada
                    txtMedidaRight.setText("hip=" + String.format("%.2f", Math.sqrt((baseTR*baseTR)+(alturaTR*alturaTR))));
                    txtMedidaRight.setVisibility(View.VISIBLE);
                    imgFiguraResult.setImageResource(R.drawable.shape_triangulo_rectangulo);
                    break;
            }

            if (figura != null) {
                float area = figura.calcularArea();
                float perimetro = figura.calcularPerimetro();

                if (figura instanceof TriangIsosceles) {
                    TriangIsosceles ti = (TriangIsosceles) figura;
                    float ladosIg = ti.getLadosIguales();
                    float base = ti.getLadoDesigual();
                    float mitad = base / 2f;

                    double altura = Math.sqrt(Math.max(0.0, (ladosIg * ladosIg) - (mitad * mitad)));

                    if (area == 0f) {
                        double areaMitad = (base * altura) / 4.0; // cada mitad corresponde a base/2 * altura /2
                        txtArea.setText("División: base/2=" + String.format("%.2f", mitad) + " y " + String.format("%.2f", mitad)
                                + " → altura=" + String.format("%.2f", altura)
                                + ", área cada mitad=" + String.format("%.2f", areaMitad));
                    } else {
                        txtArea.setText("Área: " + String.format("%.2f", area));
                    }
                } else {
                    txtArea.setText("Área: " + String.format("%.2f", area));
                }

                txtPerimetro.setText("Perímetro: " + String.format("%.2f", perimetro));

                // Hace visible el cuadro con la imagen
                layoutFiguraVisual.setVisibility(View.VISIBLE);
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error en los datos ingresados", Toast.LENGTH_SHORT).show();
        }
    }

    private float getValor(int index) {
        // Cada campo tiene un TextView y luego un EditText
        int viewIndex = index * 2 + 1;
        if (viewIndex < layoutAtributos.getChildCount()) {
            View v = layoutAtributos.getChildAt(viewIndex);
            if (v instanceof EditText) {
                String text = ((EditText) v).getText().toString();
                if (!text.isEmpty()) {
                    return Float.parseFloat(text);
                }
            }
        }
        return 0;
    }

    // Método para crear dinámicamente un campo de entrada
    private void crearCampo(String etiqueta){

        TextView label = new TextView(this);
        label.setText(etiqueta);

        EditText input = new EditText(this);
        input.setHint("Ingrese " + etiqueta);
        input.setInputType(android.text.InputType.TYPE_CLASS_NUMBER |
                android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT);

        params.setMargins(0,10,0,20);

        layoutAtributos.addView(label);
        layoutAtributos.addView(input, params);
    }
}