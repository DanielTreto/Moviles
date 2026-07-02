package cuatrovientos.com.example.examenprimeraevaluacion.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.material.slider.Slider;
import com.google.android.material.textfield.TextInputEditText;

import cuatrovientos.com.example.examenprimeraevaluacion.R;
import cuatrovientos.com.example.examenprimeraevaluacion.model.Book;
import io.realm.Realm;

public class MainActivity2 extends AppCompatActivity {

    private Button cancelar;
    private TextInputEditText titulo;
    private TextInputEditText autor;
    private Button guardar;
    private Spinner estado;
    private Slider rating;
    private MaterialSwitch favorito;
    private MaterialButtonToggleGroup genero;
    private Realm realm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add);

        cancelar = findViewById(R.id.btnCancel);
        titulo = findViewById(R.id.etTitle);
        autor = findViewById(R.id.etAuthor);
        guardar = findViewById(R.id.btnSave);
        estado = findViewById(R.id.spStatus);
        rating = findViewById(R.id.sliderRating);
        favorito = findViewById(R.id.switchFavorite);
        genero = findViewById(R.id.groupCovers);

        realm = Realm.getDefaultInstance();

        Intent intent = new Intent(MainActivity2.this,MainActivity.class);
        


        guardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (titulo.getText().toString().trim().isEmpty() || autor.getText().toString().trim().isEmpty()){
                    Toast.makeText(MainActivity2.this,"Rellene todos los campos",Toast.LENGTH_SHORT).show();
                    return;
                }else if (genero.getCheckedButtonId() == -1){
                    Toast.makeText(MainActivity2.this,"Seleccione un género",Toast.LENGTH_SHORT).show();
                    return;
                }

                int imagen = getImagen();
                // Redondeamos la calificacion ya que el slider devuelve un valor float
                int calificacion = Math.round(rating.getValue());

                realm.beginTransaction();
                realm.copyToRealm(new Book(titulo.getText().toString(),autor.getText().toString(),estado.getSelectedItem().toString(),calificacion,imagen,favorito.isChecked()));
                realm.commitTransaction();
                startActivity(intent);
            }
        });

        cancelar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(intent);
            }
        });


    }

    // Obtenemos la imagen seleccionada dependiendo del boton seleccionado en el MaterialButtonToggleGroup
    private int getImagen() {
        int imagen;
        if (genero.getCheckedButtonId() == R.id.btnCoverFantasy){
            imagen = R.drawable.fantasy;
        }else if (genero.getCheckedButtonId() == R.id.btnCoverScifi){
            imagen = R.drawable.scifi;
        }else if (genero.getCheckedButtonId() == R.id.btnCoverYA){
            imagen = R.drawable.ya;
        }else if (genero.getCheckedButtonId() == R.id.btnCoverHistory){
            imagen = R.drawable.history;
        }else if (genero.getCheckedButtonId() == R.id.btnCoverTerror){
            imagen = R.drawable.terror;
        }else{
            imagen = R.drawable.mistery;
        }
        return imagen;
    }
}