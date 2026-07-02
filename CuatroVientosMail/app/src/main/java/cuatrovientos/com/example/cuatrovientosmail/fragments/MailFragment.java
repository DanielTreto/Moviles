package cuatrovientos.com.example.cuatrovientosmail.fragments;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import cuatrovientos.com.example.cuatrovientosmail.R;
import cuatrovientos.com.example.cuatrovientosmail.models.Mail;

public class MailFragment extends Fragment {

    // Vistas que mostrarán la información del correo
    private TextView tvSubject;
    private TextView tvSender;
    private TextView tvMessage;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_mail, container, false);

        tvSubject = view.findViewById(R.id.mailSubject);
        tvSender = view.findViewById(R.id.mailSender);
        tvMessage = view.findViewById(R.id.mailMessage);

        return view;
    }

    public void renderMail(Mail mail) {
        if (mail != null && tvSubject != null && tvSender != null && tvMessage != null) {
            tvSubject.setText(mail.getSubject());
            tvSender.setText(mail.getSenderName());
            tvMessage.setText(mail.getMessage());
        }
    }
}
