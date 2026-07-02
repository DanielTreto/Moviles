package cuatrovientos.com.example.explicitintent;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private RadioGroup radioGroup;
    private RadioButton rbDragon, rbLeprechaun, rbVampire;
    private ImageView imageView;
    private int selectedImage = R.drawable._34_dragon;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        radioGroup = findViewById(R.id.radioGroup);
        rbDragon = findViewById(R.id.rbDragon);
        rbLeprechaun = findViewById(R.id.rbLeprechaun);
        rbVampire = findViewById(R.id.rbVampire);
        imageView = findViewById(R.id.imgImagen);
        Button btnToSecond = findViewById(R.id.btnToSecond);
        Button btnToThird = findViewById(R.id.btnToThird);

        selectedImage = getIntent().getIntExtra("selectedImage", R.drawable._34_dragon);

        imageView.setImageResource(selectedImage);
        marcarSeleccion(selectedImage);

        radioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbDragon) {
                selectedImage = R.drawable._34_dragon;
            } else if (checkedId == R.id.rbLeprechaun) {
                selectedImage = R.drawable._27_mad_hatter;
            } else if (checkedId == R.id.rbVampire) {
                selectedImage = R.drawable._32_vampire;
            }
        });

        btnToSecond.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("selectedImage", selectedImage);
            startActivity(intent);
        });

        btnToThird.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ThirdActivity.class);
            intent.putExtra("selectedImage", selectedImage);
            startActivity(intent);
        });
    }

    private void marcarSeleccion(int imagen) {
        if (imagen == R.drawable._34_dragon) rbDragon.setChecked(true);
        else if (imagen == R.drawable._27_mad_hatter) rbLeprechaun.setChecked(true);
        else if (imagen == R.drawable._32_vampire) rbVampire.setChecked(true);
    }
}