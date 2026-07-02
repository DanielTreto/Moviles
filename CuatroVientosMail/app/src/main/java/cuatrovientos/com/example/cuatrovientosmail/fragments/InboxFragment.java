package cuatrovientos.com.example.cuatrovientosmail.fragments;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.List;

import cuatrovientos.com.example.cuatrovientosmail.R;
import cuatrovientos.com.example.cuatrovientosmail.adapters.MailAdapter;
import cuatrovientos.com.example.cuatrovientosmail.models.Mail;
import cuatrovientos.com.example.cuatrovientosmail.utils.Util;
import io.realm.Realm;
import io.realm.RealmResults;

public class InboxFragment extends Fragment {

    private MailListener callback;
    private Realm realm;
    private RealmResults<Mail> mails;

    public interface MailListener {
        void onMailClicked(Mail mail);
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        try {
            callback = (MailListener) context;
        } catch (ClassCastException e) {
            throw new ClassCastException(context.toString() + " should implement MailListener");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_inbox, container, false);

        realm = Realm.getDefaultInstance();

        if (realm.where(Mail.class).count() == 0) {
            realm.executeTransaction(r -> {
                List<Mail> mailList = Util.getDummyData();
                r.copyToRealm(mailList);
            });
        }
        mails = realm.where(Mail.class).findAll();

        RecyclerView recyclerView = view.findViewById(R.id.recyclerInbox);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        MailAdapter adapter = new MailAdapter(getContext(), mails);

        adapter.setOnItemClickListener((mail, position) -> {
            if (callback != null) {
                callback.onMailClicked(mail);
            }
        });

        recyclerView.setAdapter(adapter);

        return view;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (realm != null && !realm.isClosed()) {
            realm.close();
        }
    }
}
