package cuatrovientos.com.example.explicitinplicitintent;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {
    private TextView lblTexto;
    private Button btnToThird;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);
        Intent intent = new Intent(SecondActivity.this, ThirdActivity.class);
        Bundle bundle = getIntent().getExtras();
        String myTxt = bundle.getString("texto");
        btnToThird = findViewById(R.id.btnToThird);
        lblTexto = findViewById(R.id.lblTexto);
        lblTexto.setText(myTxt);
        btnToThird.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view){
                startActivity(intent);
            }
        });
    }
}