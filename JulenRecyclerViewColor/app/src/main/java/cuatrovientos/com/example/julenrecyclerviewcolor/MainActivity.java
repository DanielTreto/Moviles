package cuatrovientos.com.example.julenrecyclerviewcolor;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerName;
    private RecyclerDataAdapter nameAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ArrayList<ColorView> colores = new ArrayList<>();
        colores.add(new ColorView("Indigo","#4b0082"));
        colores.add(new ColorView("Pink","#ffc0cb"));
        colores.add(new ColorView("Orange","#ffa500"));
        colores.add(new ColorView("Green","#4caf50"));
        colores.add(new ColorView("Gray","#607d8b"));
        colores.add(new ColorView("Cyan","#00bcd4"));
        colores.add(new ColorView("Amber","#ffc107"));
        colores.add(new ColorView("Brown","#795548"));

        nameAdapter = new RecyclerDataAdapter(colores, new RecyclerDataAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(String name, String color) {
                Toast.makeText(MainActivity.this, name+": "+color, Toast.LENGTH_SHORT).show();
            }

        });

        recyclerName.setAdapter(nameAdapter);
        recyclerName.setLayoutManager(new GridLayoutManager(this, 2));
    }
}