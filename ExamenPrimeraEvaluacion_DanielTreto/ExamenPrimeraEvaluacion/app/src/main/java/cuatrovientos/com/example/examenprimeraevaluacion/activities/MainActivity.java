package cuatrovientos.com.example.examenprimeraevaluacion.activities;

import static cuatrovientos.com.example.examenprimeraevaluacion.model.Utils.getSampleBooks;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import cuatrovientos.com.example.examenprimeraevaluacion.R;
import cuatrovientos.com.example.examenprimeraevaluacion.adapters.RecyclerDataAdapter;
import cuatrovientos.com.example.examenprimeraevaluacion.model.Book;
import io.realm.Realm;
import io.realm.RealmChangeListener;
import io.realm.RealmResults;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerName;
    private RecyclerDataAdapter nameAdapter;
    private Realm realm;
    private RealmResults<Book> books;
    private FloatingActionButton fab;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        fab = findViewById(R.id.fab);
        recyclerName = (RecyclerView) findViewById(R.id.recyclerId);
        realm = Realm.getDefaultInstance();
        Intent intent = new Intent(MainActivity.this,MainActivity2.class);

        //Cargar datos de muestra solo si la base de datos está vacía
        if (realm.where(Book.class).findAll().isEmpty()) {
            realm.beginTransaction();
            realm.copyToRealm(getSampleBooks());
            realm.commitTransaction();
        }

        books = realm.where(Book.class).findAll();

        nameAdapter = new RecyclerDataAdapter(books, new RecyclerDataAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Book book) {
                realm.beginTransaction();
                // Cambiamos el estado del libro dependiendo del estado actual
                if (book.getEstado().equalsIgnoreCase("Pendiente") ){
                    book.setEstado("Leyendo");
                }else if (book.getEstado().equalsIgnoreCase("Leyendo")){
                    book.setEstado("Leído");
                }else{
                    book.setEstado("Pendiente");
                }
                realm.commitTransaction();
            }

            @Override
            public void onItemLongClick(Book book) {
                realm.beginTransaction();
                // Cambiamos el estado de favorito del libro dependiendo del estado actual
                book.setFavorito();
                realm.commitTransaction();
            }
        });

        recyclerName.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        recyclerName.setAdapter(nameAdapter);

        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(intent);
            }
        });

        books.addChangeListener(new RealmChangeListener<RealmResults<Book>>() {
            @Override
            public void onChange(RealmResults<Book> book) {
                nameAdapter.notifyDataSetChanged();
            }
        });


    }
}