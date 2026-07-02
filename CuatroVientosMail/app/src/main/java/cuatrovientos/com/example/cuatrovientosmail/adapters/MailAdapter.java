package cuatrovientos.com.example.cuatrovientosmail.adapters;

import android.content.Context;
import android.graphics.Color; // FIX: Import the correct Android graphics Color class
import android.graphics.PorterDuff; // FIX: Import PorterDuff for color filtering
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Random;

import cuatrovientos.com.example.cuatrovientosmail.R;
import cuatrovientos.com.example.cuatrovientosmail.models.Mail;

public class MailAdapter extends RecyclerView.Adapter<MailAdapter.RecyclerDataHolder> {

    private List<Mail> listMail;
    private OnItemClickListener itemListener;

    public interface OnItemClickListener {
        void onItemClick(Mail mail, int position);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.itemListener = listener;
    }

    public MailAdapter(Context context, List<Mail> listMail) {
        this.listMail = listMail;
    }

    @NonNull
    @Override
    public RecyclerDataHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.mail_item, parent, false);
        return new RecyclerDataHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerDataHolder holder, int position) {
        Mail mail = listMail.get(position);
        holder.tvSubject.setText(mail.getSubject());
        String preview = mail.getMessage();
        if (preview != null && preview.length() > 40) {
            preview = preview.substring(0, 40) + "...";
        }
        holder.tvPreview.setText(preview);
        String sender = mail.getSenderName();
        if (sender != null && !sender.isEmpty()) {
            holder.tvCircle.setText(sender.substring(0, 1).toUpperCase());
        }
        int color = Color.parseColor("#" + mail.getColor());
        holder.tvCircle.getBackground().setColorFilter(color, PorterDuff.Mode.SRC_IN);
        holder.itemView.setOnClickListener(v -> {
            if (itemListener != null) {
                itemListener.onItemClick(mail, holder.getAdapterPosition());
            }
        });
    }

    @Override
    public int getItemCount() {
        return listMail != null ? listMail.size() : 0;
    }
    public static class RecyclerDataHolder extends RecyclerView.ViewHolder {

        TextView tvSubject, tvPreview, tvCircle;

        public RecyclerDataHolder(@NonNull View itemView) {
            super(itemView);
            tvSubject = itemView.findViewById(R.id.textSubject);
            tvPreview = itemView.findViewById(R.id.textPreview);
            tvCircle = itemView.findViewById(R.id.circleText);
        }
    }
}
