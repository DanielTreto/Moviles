package cuatrovientos.com.example.recyclerviewprueba;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
public class RecyclerDataAdapter extends RecyclerView.Adapter<RecyclerDataAdapter.RecyclerDataHolder>{
    private ArrayList<String> listData;
    private OnItemClickListener itemListener;
    public RecyclerDataAdapter(ArrayList<String> listData, OnItemClickListener listener ) {
        this.listData = listData;
        this.itemListener = listener;
    }
    @NonNull
    @Override
    public RecyclerDataHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.view_recyclerview, parent, false);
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
        TextView data;
        public RecyclerDataHolder(@NonNull View itemView) {
            super(itemView);
            data = itemView.findViewById(R.id.TextViewData);
        }
        public void assignData(final String s) {
            data.setText(s);
            itemView.setOnClickListener(new View.OnClickListener(){
                @Override
                public void onClick(View v) {
                    itemListener.onItemClick(s, getAdapterPosition());
                }
            });
        }


    }
}
