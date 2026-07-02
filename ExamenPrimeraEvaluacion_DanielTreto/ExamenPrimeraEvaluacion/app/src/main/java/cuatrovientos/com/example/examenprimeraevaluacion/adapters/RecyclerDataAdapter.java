package cuatrovientos.com.example.examenprimeraevaluacion.adapters;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import org.w3c.dom.Text;

import java.util.ArrayList;
import java.util.List;

import cuatrovientos.com.example.examenprimeraevaluacion.model.Book;
import cuatrovientos.com.example.examenprimeraevaluacion.R;


public class RecyclerDataAdapter extends RecyclerView.Adapter<RecyclerDataAdapter.RecyclerDataHolder>{

    private List<Book> listdata;
    private View.OnClickListener listener;
    private OnItemClickListener itemListener;

    public RecyclerDataAdapter(List<Book> listdata, OnItemClickListener listener){
        this.listdata = listdata;
        this.itemListener = listener;
    }

    public static class RecyclerDataHolder extends RecyclerView.ViewHolder{

        TextView nombre;
        TextView autor;
        TextView estado;
        ImageView imagen;
        ImageView favorito;

        ArrayList<ImageView> rating = new ArrayList<>();


        public RecyclerDataHolder(@NonNull View itemView) {
            super(itemView);
            nombre = itemView.findViewById(R.id.textViewNombre);
            autor = itemView.findViewById(R.id.textViewAutor);
            estado = itemView.findViewById(R.id.textViewEstado);
            imagen = itemView.findViewById(R.id.imageView);
            favorito = itemView.findViewById(R.id.imageViewFavorito);
            rating.add(itemView.findViewById(R.id.imageViewEstrella1));
            rating.add(itemView.findViewById(R.id.imageViewEstrella2));
            rating.add(itemView.findViewById(R.id.imageViewEstrella3));
            rating.add(itemView.findViewById(R.id.imageViewEstrella4));
            rating.add(itemView.findViewById(R.id.imageViewEstrella5));
        }

        public void assignData(final Book book, final OnItemClickListener onItemClickListener){

            nombre.setText(book.getNombre());

            autor.setText(book.getAutor());

            // Establecer color de estado dependiendo del estado
            // ContextCompat permite obtener el color de un recurso en especifico
            if (book.getEstado().equals("Pendiente")){
                estado.setBackgroundColor(ContextCompat.getColor(itemView.getContext(), R.color.pending));
            }else if (book.getEstado().equals("Leído")){
                estado.setBackgroundColor(ContextCompat.getColor(itemView.getContext(),R.color.read));
            }else{
                estado.setBackgroundColor(ContextCompat.getColor(itemView.getContext(),R.color.reading));
            }
            estado.setText(book.getEstado());

            imagen.setImageResource(book.getImagen());

            // Establecer favorito dependiendo de si esta o no
            if (book.isFavorito()){
                favorito.setImageResource(R.drawable.heart);
            }else{
                favorito.setImageResource(R.drawable.heart_empty);
            }

            // Calificacion de estrellas
            Integer ratingNum;
            if (book.getRating() != null){
                ratingNum = book.getRating();
            }else{
                ratingNum = 0;
            }

            // Establecer estrellas dependiendo de la calificacion
            for (int i = 0; i < 5; i++) {
                ImageView star = rating.get(i);
                if (i < ratingNum) {
                    star.setImageResource(R.drawable.star);
                } else {
                    star.setImageResource(R.drawable.star_empty);
                }
            }

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    onItemClickListener.onItemClick(book);
                }
            });

            itemView.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View view) {
                    onItemClickListener.onItemLongClick(book);
                    return true;
                }
            });
        }


    }

    @NonNull
    @Override
    public RecyclerDataHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_list,parent,false);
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
        void onItemClick(Book book);
        void onItemLongClick(Book book);
    }

}



