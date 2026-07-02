package com.example.examenmoviles_daniel.Fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.examenmoviles_daniel.Adapters.ListaDataAdapter;
import com.example.examenmoviles_daniel.Models.Item;
import com.example.examenmoviles_daniel.Models.Store;
import com.example.examenmoviles_daniel.R;

import java.util.ArrayList;
import java.util.List;

import io.realm.OrderedCollectionChangeSet;
import io.realm.OrderedRealmCollectionChangeListener;
import io.realm.Realm;
import io.realm.RealmChangeListener;
import io.realm.RealmList;
import io.realm.RealmResults;

public class ListaFragment extends Fragment {

    private RecyclerView recyclerViewLista;
    private ListaDataAdapter adaptador;
    private Realm realm;
    private RealmResults<Store> tiendaActiva;
    private List<Item> itemsActuales = new ArrayList<>();
    private TextView textViewTiendaActiva;

    public ListaFragment() {

    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_lista, container, false);

        textViewTiendaActiva = view.findViewById(R.id.textViewTiendaActiva);

        recyclerViewLista = view.findViewById(R.id.recyclerViewLista);
        recyclerViewLista.setLayoutManager(new LinearLayoutManager(getContext()));

        realm = Realm.getDefaultInstance();

        tiendaActiva = realm.where(Store.class).equalTo("isActive", true).findAll();
        itemsActuales.addAll(tiendaActiva.first().getItems());
        textViewTiendaActiva.setText("Tienda activa: " + tiendaActiva.first().getName());

        adaptador = new ListaDataAdapter(itemsActuales, new ListaDataAdapter.OnItemClickListener() {
            @Override
            public void onPlusClick(Item item) {
                realm.beginTransaction();
                item.setQuantity(item.getQuantity() + 1);
                realm.commitTransaction();
            }

            @Override
            public void onMinusClick(Item item) {
                realm.beginTransaction();
                if (item.getQuantity() > 0) {
                    item.setQuantity(item.getQuantity() - 1);
                    if (item.getQuantity() == 0) {
                        item.setPurchased(false);
                    }
                }
                realm.commitTransaction();
            }
        });
        recyclerViewLista.setAdapter(adaptador);

        tiendaActiva.addChangeListener(new RealmChangeListener<RealmResults<Store>>() {
            @Override
            public void onChange(RealmResults<Store> tiendas) {
                itemsActuales.clear();
                itemsActuales.addAll(tiendas.first().getItems());
                textViewTiendaActiva.setText("Tienda activa: " + tiendas.first().getName());
                adaptador.notifyDataSetChanged();
            }
        });

        return view;
    }
}