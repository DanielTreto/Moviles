package cuatrovientos.com.example.julenexamenev1.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import cuatrovientos.com.example.julenexamenev1.R;
import cuatrovientos.com.example.julenexamenev1.models.Book;


public class RecyclerDataAdapter extends RecyclerView.Adapter<RecyclerDataAdapter.RecyclerDataHolder> {

    private List<Book> listData;
    private OnItemClickListener itemListener;
    private Context context;

    // Constructor
    public RecyclerDataAdapter(Context context, List<Book> listData, OnItemClickListener listener) {
        this.context = context;
        this.listData = listData;
        this.itemListener = listener;
    }

    @NonNull
    @Override
    public RecyclerDataHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.activity_recycler_book, parent, false);
        return new RecyclerDataHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerDataHolder holder, int position) {
        holder.assignData(listData.get(position));
    }

    @Override
    public int getItemCount() {
        return listData != null ? listData.size() : 0;
    }

    // Interfaz para manejar los clics
    public interface OnItemClickListener {
        void onItemClick(String titulo, int position);
    }

    public class RecyclerDataHolder extends RecyclerView.ViewHolder {

        TextView tvTitulo, tvAutor, tvEstado;
        ImageView ivGenero, ivFavorito;
        LinearLayout layoutEstrellas;
        ImageView estrella1, estrella2, estrella3, estrella4, estrella5;

        public RecyclerDataHolder(@NonNull View itemView) {
            super(itemView);
            tvTitulo = itemView.findViewById(R.id.titulo);
            tvAutor = itemView.findViewById(R.id.autor);
            tvEstado = itemView.findViewById(R.id.estado);
            ivGenero = itemView.findViewById(R.id.genero);
            ivFavorito = itemView.findViewById(R.id.favorito);
            layoutEstrellas = itemView.findViewById(R.id.linearLayout);

            // 5 estrellas dentro del layout
            estrella1 = itemView.findViewById(R.id.estrella1);
            estrella2 = itemView.findViewById(R.id.estrella2);
            estrella3 = itemView.findViewById(R.id.estrella3);
            estrella4 = itemView.findViewById(R.id.estrella4);
            estrella5 = itemView.findViewById(R.id.estrella5);
        }

        public void assignData(final Book book) {
            tvTitulo.setText(book.getTitulo());
            tvAutor.setText(book.getAutor());
            tvEstado.setText(book.getEstado());
            ivGenero.setImageResource(book.getGenero());
            ImageView[] estrellas = {estrella1, estrella2, estrella3, estrella4, estrella5};
            //if ternario que determina si numEstrellas es null
            int numEstrellas = (book.getEstrellas() != null) ? book.getEstrellas() : 0;
            for (int i = 0; i < estrellas.length; i++) {
                if (i < numEstrellas) {
                    estrellas[i].setImageResource(R.drawable.star);
                } else {
                    estrellas[i].setImageResource(R.drawable.star_empty);
                }
            }

            // Icono de favorito con if ternario
            ivFavorito.setImageResource(
                    book.isEsFavorito() ? R.drawable.heart : R.drawable.heart_empty
            );


            //elige el color de estado con un switch
            int color;
            switch (book.getEstado()) {
                case "Pendiente":
                    color = R.color.pending;
                    break;
                case "Leyendo":
                    color = R.color.reading;
                    break;
                case "Leído":
                    color = R.color.read;
                    break;
                default:
                    color = android.R.color.darker_gray;
                    break;
            }
            tvEstado.setBackgroundResource(color);
            tvEstado.setTextColor(context.getResources().getColor(android.R.color.white));

            // Click del item completo
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    itemListener.onItemClick(book.getTitulo(), getAdapterPosition());
                }
            });
        }
    }
}
