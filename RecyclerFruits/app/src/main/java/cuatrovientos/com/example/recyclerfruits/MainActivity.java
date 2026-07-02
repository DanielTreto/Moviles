package cuatrovientos.com.example.recyclerfruits;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Switch;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import cuatrovientos.com.example.recyclerfruits.model.Fruit;
import io.realm.Realm;
import io.realm.RealmChangeListener;
import io.realm.RealmResults;

public class MainActivity extends AppCompatActivity {
    private boolean isGrid = false;
    private RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        Realm realm = Realm.getDefaultInstance();
        RealmResults<Fruit> fruits;
        fruits= realm.where(Fruit.class).findAll();
        recyclerView = (RecyclerView) findViewById(R.id.recyclerId);


        RecyclerDataAdapter recyclerDataAdapter = new RecyclerDataAdapter(fruits, new RecyclerDataAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(String name, int position) {
                Toast.makeText(MainActivity.this, name, Toast.LENGTH_SHORT).show();
            }
        }, isGrid);

        recyclerView.setAdapter(recyclerDataAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL,false));

        Switch switch1 = findViewById(R.id.switch1);
        switch1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                recyclerDataAdapter.setIsGrid(isGrid);
                recyclerView.setAdapter(recyclerDataAdapter);
                if (isGrid) {
                    recyclerView.setLayoutManager(new GridLayoutManager(MainActivity.this, 2));
                } else {
                    recyclerView.setLayoutManager(new LinearLayoutManager(MainActivity.this, LinearLayoutManager.VERTICAL, false));
                }

                isGrid = !isGrid;

            }
        });
        Button btnFruit = findViewById(R.id.btnFruit);
        btnFruit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                realm.beginTransaction();
                realm.copyToRealm(new Fruit("Fresa",R.drawable.fresa));
                realm.commitTransaction();
            }
        });
        fruits.addChangeListener(new RealmChangeListener<RealmResults<Fruit>>() {
            @Override
            public void onChange(RealmResults<Fruit> note) {
                recyclerDataAdapter.notifyDataSetChanged();
            }
        });

    }
}