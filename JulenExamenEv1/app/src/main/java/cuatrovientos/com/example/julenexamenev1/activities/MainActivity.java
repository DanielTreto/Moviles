package cuatrovientos.com.example.julenexamenev1.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

import cuatrovientos.com.example.julenexamenev1.R;
import cuatrovientos.com.example.julenexamenev1.adapters.RecyclerDataAdapter;
import cuatrovientos.com.example.julenexamenev1.app.Utils;
import cuatrovientos.com.example.julenexamenev1.models.Book;
import io.realm.Realm;
import io.realm.RealmResults;

public class MainActivity extends AppCompatActivity {
    private Utils utils = new Utils();
    private RecyclerView recyclerView;
    private RecyclerDataAdapter recyclerDataAdapter;
    private FloatingActionButton fabAdd;
    private List<Book> bookList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        Realm realm = Realm.getDefaultInstance();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        RealmResults<Book> books;

        if (realm.where(Book.class).count() == 0) {
            bookList = utils.getSampleBooks();
            for (Book book : bookList) {
                realm.beginTransaction();
                realm.copyToRealm(book);
                realm.commitTransaction();
            }
        }
        books= realm.where(Book.class).findAll();

        recyclerView = findViewById(R.id.recyclerView);
        fabAdd = findViewById(R.id.fabAdd);

        // Configurar adaptador
        recyclerDataAdapter = new RecyclerDataAdapter(this, books, new RecyclerDataAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(String titulo, int position) {
                Toast.makeText(MainActivity.this, "Has pulsado: " + titulo, Toast.LENGTH_SHORT).show();
            }
        });
        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddActivity.class);
            startActivity(intent);
        });

        recyclerView.setAdapter(recyclerDataAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));

    }
}