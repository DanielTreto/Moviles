package com.example.examenmoviles_daniel.Adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.examenmoviles_daniel.Models.Item;
import com.example.examenmoviles_daniel.R;

import java.util.List;

public class ResumenDataAdapter extends RecyclerView.Adapter<ResumenDataAdapter.RecyclerDataHolder>{

    private List<Item> listdata;
    private OnItemClickListener itemListener;

    public ResumenDataAdapter(List<Item> listdata, OnItemClickListener listener){
        this.listdata = listdata;
        this.itemListener = listener;
    }

    public static class RecyclerDataHolder extends RecyclerView.ViewHolder{

        TextView textViewNombre;
        TextView textViewDetalles;
        TextView textViewSubtotal;
        CardView cardView;

        public RecyclerDataHolder(@NonNull View itemView) {
            super(itemView);
            textViewNombre = itemView.findViewById(R.id.textViewNombre);
            textViewDetalles = itemView.findViewById(R.id.textViewDetalles);
            textViewSubtotal = itemView.findViewById(R.id.textViewSubtotal);
            cardView = (CardView) itemView;
        }

        public void assignData(final Item item, final OnItemClickListener onItemClickListener){

            textViewNombre.setText(item.getName());

            String detailsText = "x" + item.getQuantity() + " · " + item.getPrice() + " €";
            textViewDetalles.setText(detailsText);

            double subVal = item.getQuantity() * item.getPrice();
            textViewSubtotal.setText("Subtotal: " + subVal + " €");

            if (item.isPurchased()) {
                cardView.setCardBackgroundColor(Color.parseColor("#E0E0E0"));
            } else {
                cardView.setCardBackgroundColor(Color.parseColor("#FFFFFF"));
            }

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    onItemClickListener.onItemClick(item);
                }
            });
        }
    }

    @NonNull
    @Override
    public RecyclerDataHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.resumen_list, parent, false);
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
        void onItemClick(Item item);
    }
}
