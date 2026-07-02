package cuatrovientos.com.example.appfragments.fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.provider.Telephony;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import java.text.BreakIterator;

import cuatrovientos.com.example.appfragments.R;
public class DetailsFragment extends Fragment {
    private TextView textView;

    public DetailsFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_details, container, false);
        textView = view.findViewById(R.id.TextView1);

        return view;
    }
    public void renderData(String text) {
        textView.setText(text);
    }
}