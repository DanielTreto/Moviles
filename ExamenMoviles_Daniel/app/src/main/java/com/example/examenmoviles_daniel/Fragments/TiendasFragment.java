package com.example.examenmoviles_daniel.Fragments;

import static com.example.examenmoviles_daniel.Models.Utils.openStoreInMaps;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.examenmoviles_daniel.Adapters.TiendasDataAdapter;
import com.example.examenmoviles_daniel.Models.Store;
import com.example.examenmoviles_daniel.R;

import io.realm.Realm;
import io.realm.RealmChangeListener;
import io.realm.RealmResults;

public class TiendasFragment extends Fragment {

    private RecyclerView recyclerViewTiendas;
    private TiendasDataAdapter adaptador;
    private Realm realm;
    private RealmResults<Store> tiendas;

    public TiendasFragment() {

    }


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_tiendas, container, false);

        realm = Realm.getDefaultInstance();
        tiendas = realm.where(Store.class).findAll();

        recyclerViewTiendas = view.findViewById(R.id.recyclerViewTiendas);
        recyclerViewTiendas.setLayoutManager(new LinearLayoutManager(getContext()));

        adaptador = new TiendasDataAdapter(tiendas, new TiendasDataAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Store tienda) {
                realm.beginTransaction();

                Store antesActiva = realm.where(Store.class).equalTo("isActive", true).findFirst();
                if (antesActiva != null && antesActiva.getId() != tienda.getId()) {
                    antesActiva.setActive(false);
                }

                if (!tienda.isActive()){
                    tienda.setActive(true);
                }
                realm.commitTransaction();
            }

            @Override
            public void onItemLongClick(Store tienda) {
                String uri = openStoreInMaps(tienda);
                android.content.Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(uri));
                startActivity(intent);
            }
        });

        recyclerViewTiendas.setAdapter(adaptador);

        tiendas.addChangeListener(new RealmChangeListener<RealmResults<Store>>() {
            @Override
            public void onChange(RealmResults<Store> tiendas) {
                adaptador.notifyDataSetChanged();
            }
        });

        return view;
    }

}