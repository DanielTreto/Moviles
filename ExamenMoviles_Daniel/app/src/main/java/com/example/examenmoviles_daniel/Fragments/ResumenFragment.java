package com.example.examenmoviles_daniel.Fragments;

import static com.example.examenmoviles_daniel.Models.Utils.buildShoppingListEmailBody;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.examenmoviles_daniel.Adapters.ResumenDataAdapter;
import com.example.examenmoviles_daniel.Models.Item;
import com.example.examenmoviles_daniel.Models.Store;
import com.example.examenmoviles_daniel.R;

import java.util.ArrayList;
import java.util.List;

import io.realm.OrderedCollectionChangeSet;
import io.realm.OrderedRealmCollectionChangeListener;
import io.realm.Realm;
import io.realm.RealmChangeListener;
import io.realm.RealmResults;

public class ResumenFragment extends Fragment {

    private RecyclerView recyclerViewResumen;
    private ResumenDataAdapter adaptador;
    private Realm realm;
    private RealmResults<Store> tiendasActivas;
    private List<Item> itemsResumen = new ArrayList<>();
    
    private TextView textViewTiendaActiva;
    private TextView textViewContadorProductos;
    private TextView textViewContadorUnidades;
    private TextView textViewPrecioTotal;
    
    private Button buttonCompartir;
    private Button buttonLimpiar;

    public ResumenFragment() {

    }


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_resumen, container, false);

        textViewTiendaActiva = view.findViewById(R.id.textViewTiendaActiva);
        textViewContadorProductos = view.findViewById(R.id.textViewContadorProductos);
        textViewContadorUnidades = view.findViewById(R.id.textViewContadorUnidades);
        textViewPrecioTotal = view.findViewById(R.id.textViewPrecioTotal);
        
        buttonCompartir = view.findViewById(R.id.buttonCompartir);
        buttonLimpiar = view.findViewById(R.id.buttonLimpiar);

        recyclerViewResumen = view.findViewById(R.id.recyclerViewResumen);
        recyclerViewResumen.setLayoutManager(new LinearLayoutManager(getContext()));

        realm = Realm.getDefaultInstance();
        tiendasActivas = realm.where(Store.class).equalTo("isActive", true).findAll();

        actualizarDatos();

        adaptador = new ResumenDataAdapter(itemsResumen, new ResumenDataAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Item item) {
                realm.beginTransaction();
                item.setPurchased(!item.isPurchased());
                realm.commitTransaction();
                adaptador.notifyDataSetChanged();
            }
        });
        recyclerViewResumen.setAdapter(adaptador);

        buttonCompartir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Store tiendaActiva = tiendasActivas.first();
                if (!itemsResumen.isEmpty()) {
                    String cuerpo = buildShoppingListEmailBody(tiendaActiva, itemsResumen);

                    Intent intent = new Intent(Intent.ACTION_SENDTO);
                    intent.setData(Uri.parse("mailto:"));
                    intent.putExtra(Intent.EXTRA_SUBJECT, "Lista de compra - " + tiendaActiva.getName());
                    intent.putExtra(Intent.EXTRA_TEXT, cuerpo);

                    try {
                        startActivity(intent);
                    } catch (android.content.ActivityNotFoundException e) {
                        Toast.makeText(getContext(), "No se ha encontrado ningún cliente de correo electrónico", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(getContext(), "La lista está vacía", Toast.LENGTH_SHORT).show();
                }
            }
        });

        buttonLimpiar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Store tiendaActiva = tiendasActivas.first();
                realm.beginTransaction();
                for (Item item : tiendaActiva.getItems()) {
                    item.setQuantity(0);
                    item.setPurchased(false);
                }
                realm.commitTransaction();
                Toast.makeText(getContext(), "Lista limpiada", Toast.LENGTH_SHORT).show();
            }
        });

        tiendasActivas.addChangeListener(new RealmChangeListener<RealmResults<Store>>() {
            @Override
            public void onChange(RealmResults<Store> tiendas) {
                actualizarDatos();
                adaptador.notifyDataSetChanged();
            }
        });

        return view;
    }

    private void actualizarDatos() {
        Store tiendaActiva = tiendasActivas.first();
        textViewTiendaActiva.setText("Tienda activa: " + tiendaActiva.getName());

        itemsResumen.clear();
        int totalUnidades = 0;
        double precioTotal = 0.0;

        for (Item item : tiendaActiva.getItems()) {
            if (item.getQuantity() > 0) {
                itemsResumen.add(item);
                totalUnidades += item.getQuantity();
                precioTotal += (item.getQuantity() * item.getPrice());
            }
        }

        textViewContadorProductos.setText("Productos: " + itemsResumen.size());
        textViewContadorUnidades.setText("Unidades: " + totalUnidades);
        textViewPrecioTotal.setText(precioTotal + " €");
    }


}