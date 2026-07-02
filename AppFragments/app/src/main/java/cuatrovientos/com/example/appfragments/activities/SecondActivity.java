package cuatrovientos.com.example.appfragments.activities;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import cuatrovientos.com.example.appfragments.R;
import cuatrovientos.com.example.appfragments.fragments.DetailsFragment;

public class SecondActivity extends AppCompatActivity {
    private String data;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);

        if (getIntent().getExtras()!=null){
            Bundle bundle = getIntent().getExtras();
            data = bundle.getString("data");
        }

        DetailsFragment detailsFragment = (DetailsFragment) getSupportFragmentManager().findFragmentById(R.id.detailsFragment);
        detailsFragment.renderData(data);
    }
}