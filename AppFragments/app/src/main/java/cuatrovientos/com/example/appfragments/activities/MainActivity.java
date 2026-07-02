package cuatrovientos.com.example.appfragments.activities;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;

import cuatrovientos.com.example.appfragments.R;
import cuatrovientos.com.example.appfragments.fragments.DataFragment;
import cuatrovientos.com.example.appfragments.fragments.DetailsFragment;

public class MainActivity extends FragmentActivity implements DataFragment.DataListener {
    private boolean isMultipanel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        setMultiPanel();
    }

    @Override
    public void sendData(String data) {
        if (isMultipanel){
            DetailsFragment detailsFragment = (DetailsFragment) getSupportFragmentManager().findFragmentById(R.id.detailsFragment);
            detailsFragment.renderData(data);
        }else{
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("data", data);
            startActivity(intent);
        }
    }

    private void setMultiPanel(){
        isMultipanel = (getSupportFragmentManager().findFragmentById(R.id.detailsFragment)!=null);
    }
}