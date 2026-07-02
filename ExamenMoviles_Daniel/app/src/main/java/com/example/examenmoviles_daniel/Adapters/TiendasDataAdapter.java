package com.example.examenmoviles_daniel.Adapters;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.examenmoviles_daniel.Models.Store;
import com.example.examenmoviles_daniel.R;

import java.util.ArrayList;
import java.util.List;


public class TiendasDataAdapter extends RecyclerView.Adapter<TiendasDataAdapter.RecyclerDataHolder>{

    private List<Store> listdata;
    private View.OnClickListener listener;
    private OnItemClickListener itemListener;

    public TiendasDataAdapter(List<Store> listdata, OnItemClickListener listener){
        this.listdata = listdata;
        this.itemListener = listener;
    }

    public static class RecyclerDataHolder extends RecyclerView.ViewHolder{

        TextView textViewNombre;
        TextView textViewDireccion;
        TextView textViewCoords;
        TextView textViewActiva;

        public RecyclerDataHolder(@NonNull View itemView) {
            super(itemView);
            textViewNombre = itemView.findViewById(R.id.textViewNombre);
            textViewDireccion = itemView.findViewById(R.id.textViewDireccion);
            textViewCoords = itemView.findViewById(R.id.textViewCoords);
            textViewActiva = itemView.findViewById(R.id.textViewActiva);

        }
        public void assignData(final Store store, final OnItemClickListener onItemClickListener){

            textViewNombre.setText(store.getName());

            textViewDireccion.setText(store.getAddress());

            textViewCoords.setText("Lat: " + store.getLat() + ", Lon: " + store.getLon());

            if (store.isActive()){
                textViewActiva.setVisibility(View.VISIBLE);
            }else{
                textViewActiva.setVisibility(View.INVISIBLE);
            }

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    onItemClickListener.onItemClick(store);
                }
            });

            itemView.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View view) {
                    onItemClickListener.onItemLongClick(store);
                    return true;
                }
            });
        }


    }

    @NonNull
    @Override
    public RecyclerDataHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.tienda_list,parent,false);
        return new RecyclerDataHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerDataHolder holder, int position) {
        holder.assignData(listdata.get(position),itemListener);
    }

    @Override
    public int getItemCount() {
        return this.listdata.size();
    }

    public interface OnItemClickListener {
        void onItemClick(Store store);
        void onItemLongClick(Store store);
    }

}



