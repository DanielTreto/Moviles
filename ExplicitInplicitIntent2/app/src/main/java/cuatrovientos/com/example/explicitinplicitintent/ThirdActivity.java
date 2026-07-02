package cuatrovientos.com.example.explicitinplicitintent;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ThirdActivity extends AppCompatActivity {
    private Button btnCallMe;
    private Button btnMailMe;
    private ImageButton btnImage;
    private EditText txtPhoneNumber;
    private EditText txtEmail;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_third);
        btnCallMe = findViewById(R.id.btnCallMe);
        btnMailMe = findViewById(R.id.btnMailMe);
        btnImage = findViewById(R.id.btnImage);
        txtPhoneNumber = findViewById(R.id.txtPhone);
        txtEmail = findViewById(R.id.txtEmail);
        new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:"));
        btnCallMe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view){
                Intent callIntent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:"+txtPhoneNumber.getText().toString()));
                startActivity(Intent.createChooser(callIntent,"Elige entre las siguientes aplicaciones"));
            }
        });
        btnMailMe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view){
                Intent mailIntent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:"+txtEmail.getText().toString()));
                startActivity(Intent.createChooser(mailIntent,"Elige entre las siguientes aplicaciones"));
            }
        });
        btnImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view){
                Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                startActivity(intent);
            }
        });
    }
}