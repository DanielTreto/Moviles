package cuatrovientos.com.example.julenrecyclerviewcolor;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.MenuView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class RecyclerDataAdapter extends RecyclerView.Adapter<RecyclerDataAdapter.RecyclerDataHolder> {
    ArrayList<ColorView> listData;
    public RecyclerDataAdapter(ArrayList<ColorView> listData){
        this.listData = listData;
    }
    @NonNull
    @Override
    public RecyclerDataHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.colorview, parent, false);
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

    public class RecyclerDataHolder extends RecyclerView.ViewHolder {
        TextView texto;
        LinearLayout colorFondo;

        public RecyclerDataHolder(@NonNull View itemView) {
            super(itemView);
            texto = itemView.findViewById(R.id.TextViewData);
            colorFondo = itemView.findViewById(R.id.ColorLayout);
        }
        public void assignData(ColorView color){

        }

    }
}
