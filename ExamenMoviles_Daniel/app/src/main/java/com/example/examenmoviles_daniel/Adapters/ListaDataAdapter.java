package com.example.examenmoviles_daniel.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.examenmoviles_daniel.Models.Item;
import com.example.examenmoviles_daniel.R;

import java.util.List;

public class ListaDataAdapter extends RecyclerView.Adapter<ListaDataAdapter.RecyclerDataHolder>{

    private List<Item> listdata;
    private OnItemClickListener itemListener;

    public ListaDataAdapter(List<Item> listdata, OnItemClickListener listener){
        this.listdata = listdata;
        this.itemListener = listener;
    }

    public static class RecyclerDataHolder extends RecyclerView.ViewHolder{

        TextView textViewNombre;
        TextView textViewCategoria;
        TextView textViewPrecio;
        TextView textViewCantidad;
        TextView buttonMas, buttonMenos;

        public RecyclerDataHolder(@NonNull View itemView) {
            super(itemView);
            textViewNombre = itemView.findViewById(R.id.textViewNombre);
            textViewCategoria = itemView.findViewById(R.id.textViewCategoria);
            textViewPrecio = itemView.findViewById(R.id.textViewPrecio);
            textViewCantidad = itemView.findViewById(R.id.textViewCantidad);
            buttonMas = itemView.findViewById(R.id.buttonMas);
            buttonMenos = itemView.findViewById(R.id.buttonMenos);
        }

        public void assignData(final Item item, final OnItemClickListener onItemClickListener){

            textViewNombre.setText(item.getName());
            textViewCategoria.setText(item.getCategory());
            textViewPrecio.setText(item.getPrice() + " €");
            textViewCantidad.setText(String.valueOf(item.getQuantity()));

            buttonMas.setText("+");
            buttonMenos.setText("-");

            buttonMas.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    onItemClickListener.onPlusClick(item);
                }
            });

            buttonMenos.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    onItemClickListener.onMinusClick(item);
                }
            });
        }
    }

    @NonNull
    @Override
    public RecyclerDataHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.lista_list, parent, false);
        return new RecyclerDataHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerDataHolder holder, int position) {
        holder.assignData(listdata.get(position), itemListener);
    }

    @Override
    public int getItemCount() {
        return this.listdata.size();
    }

    public interface OnItemClickListener {
        void onPlusClick(Item item);
        void onMinusClick(Item item);
    }
}
