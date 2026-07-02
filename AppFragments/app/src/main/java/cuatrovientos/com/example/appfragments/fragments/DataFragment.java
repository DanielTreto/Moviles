package cuatrovientos.com.example.appfragments.fragments;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import cuatrovientos.com.example.appfragments.R;

public class DataFragment extends Fragment {
    public DataFragment() {
        // Required empty public constructor
    }

    public interface DataListener{
        public void sendData(String data);
    }
    private DataListener callback;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragmet
        View view = inflater.inflate(R.layout.fragment_data, container, false);
        EditText editText = view.findViewById(R.id.editTextText);
        Button button = view.findViewById(R.id.button2);

        button.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                callback.sendData(editText.getText().toString());
            }
        });
        return view;
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);

        try {
            callback = (DataListener) context;
        }catch (Exception e){
            throw new ClassCastException(context.toString() + " should implement DataListener");
        }
    }
}