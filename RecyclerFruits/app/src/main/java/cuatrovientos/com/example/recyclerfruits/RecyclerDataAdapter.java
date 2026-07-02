package cuatrovientos.com.example.recyclerfruits;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import cuatrovientos.com.example.recyclerfruits.model.Fruit;
import io.realm.RealmResults;

public class RecyclerDataAdapter extends RecyclerView.Adapter<RecyclerDataAdapter.RecyclerDataHolder>{
    private List<Fruit> listData;
    private OnItemClickListener itemListener;
    private boolean isGrid;

    public RecyclerDataAdapter(RealmResults<Fruit> listData, OnItemClickListener listener, boolean isGrid) {
        this.listData = listData;
        this.itemListener = listener;
        this.isGrid = isGrid;
    }
    @NonNull
    @Override
    public RecyclerDataHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        if (isGrid){
            view = LayoutInflater.from(parent.getContext()).inflate(R.layout.view_recyclerview_grid, parent, false);
        }
        else {
            view = LayoutInflater.from(parent.getContext()).inflate(R.layout.view_recyclerview, parent, false);
        }
        return new RecyclerDataHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerDataHolder holder, int position) {
        holder.assignData(listData.get(position));
    }

    @Override
    public int getItemCount() {
        return listData.size();
    }
    public interface OnItemClickListener {
        void onItemClick(String name, int position);
    }

    public class RecyclerDataHolder extends RecyclerView.ViewHolder {
        TextView texto;
        ImageView imagen;
        public RecyclerDataHolder(@NonNull View itemView) {
            super(itemView);
            texto = itemView.findViewById(R.id.textView);
            imagen = itemView.findViewById(R.id.imageView);
        }
        public void assignData(final Fruit s) {
            texto.setText(s.getNombre());
            imagen.setImageResource(s.getImagen());
            itemView.setOnClickListener(new View.OnClickListener(){
                @Override
                public void onClick(View v) {
                    itemListener.onItemClick(s.getNombre(), getAdapterPosition());
                }
            });
        }

    }
    public void setIsGrid(boolean isGrid){
        this.isGrid = isGrid ;
    }
}
