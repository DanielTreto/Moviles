package cuatrovientos.com.example.carrusel;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ImageView imgImagen;
    private Button btnAnterior, btnSiguiente, btnAnterior2, btnSiguiente2;
    private int[] imagenes = {
            R.drawable.brainrot1,
            R.drawable.brainrot2,
            R.drawable.brainrot3,
            R.drawable.brainrot4,
            R.drawable.brainrot5
    };

    private int indice = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        imgImagen = findViewById(R.id.imgImagen);
        btnAnterior = findViewById(R.id.btnAnterior);
        btnAnterior2 = findViewById(R.id.btnAnterior2);
        btnSiguiente = findViewById(R.id.btnSiguiente);
        btnSiguiente2 = findViewById(R.id.btnSiguiente2);
        imgImagen.setImageResource(imagenes[indice]);

        btnSiguiente.setOnClickListener(v -> {
            indice++;
            if (indice == imagenes.length) {
                indice = 0; // volver al inicio
            }
            imgImagen.setImageResource(imagenes[indice]);
        });
        btnSiguiente2.setOnClickListener(v -> {
            indice++;
            if (indice == imagenes.length) {
                indice = 0; // volver al inicio
            }
            imgImagen.setImageResource(imagenes[indice]);
        });

        btnAnterior.setOnClickListener(v -> {
            indice--;
            if (indice < 0) {
                indice = imagenes.length - 1; // ir al final
            }
            imgImagen.setImageResource(imagenes[indice]);
        });
        btnAnterior2.setOnClickListener(v -> {
            indice--;
            if (indice < 0) {
                indice = imagenes.length - 1; // ir al final
            }
            imgImagen.setImageResource(imagenes[indice]);
        });
    }
}