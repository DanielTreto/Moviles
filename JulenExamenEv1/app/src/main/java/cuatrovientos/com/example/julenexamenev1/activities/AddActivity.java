package cuatrovientos.com.example.julenexamenev1.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.material.slider.Slider;
import com.google.android.material.switchmaterial.SwitchMaterial;

import cuatrovientos.com.example.julenexamenev1.R;
import cuatrovientos.com.example.julenexamenev1.models.Book;
import io.realm.Realm;

public class AddActivity extends AppCompatActivity {
    private EditText etTitle, etAuthor;
    private Spinner spStatus;
    private Slider sliderRating;
    private MaterialSwitch switchFavorite;
    private String tipoPortada;
    private MaterialButtonToggleGroup groupCovers;
    private MaterialButton btnSave, btnCancel;
    Realm realm = Realm.getDefaultInstance();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add);
        etTitle = findViewById(R.id.etTitle);
        etAuthor = findViewById(R.id.etAuthor);
        spStatus = findViewById(R.id.spStatus);
        sliderRating = findViewById(R.id.sliderRating);
        switchFavorite = findViewById(R.id.switchFavorite);
        groupCovers = findViewById(R.id.groupCovers);
        btnSave = findViewById(R.id.btnSave);
        btnCancel = findViewById(R.id.btnCancel);

        //SetOnClickListener de los botones
        btnSave.setOnClickListener(v -> saveBook());
        btnCancel.setOnClickListener(v -> goBackToMain());
    }
    //función para guardar un libro nuevo
    private void saveBook() {
        //primero, hago que guarde todos los datos
        String titulo = etTitle.getText().toString().trim();
        String autor = etAuthor.getText().toString().trim();
        String estado = spStatus.getSelectedItem().toString();
        int estrellas = (int) sliderRating.getValue();
        boolean esFavorito = switchFavorite.isChecked();
        int checkedId = groupCovers.getCheckedButtonId();
        int genero = 0;

        //validación simple con un Toast
        if (titulo.isEmpty() || autor.isEmpty()) {
            Toast.makeText(this, "Por favor completa todos los campos.", Toast.LENGTH_SHORT).show();
            return;
        }

        //Elegir la portada para el genero
        //No puedo hacer un switch por que las R.id.btn... no son constantes reales
        if (checkedId == R.id.btnCoverFantasy) {
            genero = R.drawable.fantasy;
        } else if (checkedId == R.id.btnCoverScifi) {
            genero = R.drawable.scifi;
        } else if (checkedId == R.id.btnCoverYA) {
            genero = R.drawable.ya;
        } else if (checkedId == R.id.btnCoverHistory) {
            genero = R.drawable.history;
        } else if (checkedId == R.id.btnCoverTerror) {
            genero = R.drawable.terror;
        } else if (checkedId == R.id.btnCoverMistery) {
            genero = R.drawable.mistery;
        } else{
            //validación de portada si no ha elegido ninguna.
            Toast.makeText(this, "Por favor, elige una portada.", Toast.LENGTH_SHORT).show();
            return;
        }
        Book book = new Book(titulo,autor,estado,estrellas,genero,esFavorito);
        realm.beginTransaction();
        realm.copyToRealm(book);
        realm.commitTransaction();
        Toast.makeText(this, "Libro añadido correctamente", Toast.LENGTH_SHORT).show();
        goBackToMain();
    }
    private void goBackToMain() {
        Intent intent = new Intent(AddActivity.this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}