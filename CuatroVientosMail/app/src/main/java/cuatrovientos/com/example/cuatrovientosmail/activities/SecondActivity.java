package cuatrovientos.com.example.cuatrovientosmail.activities;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import cuatrovientos.com.example.cuatrovientosmail.R;
import cuatrovientos.com.example.cuatrovientosmail.fragments.MailFragment;
import cuatrovientos.com.example.cuatrovientosmail.models.Mail;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        Mail mail = null;
        if (getIntent() != null && getIntent().getExtras() != null) {
            mail = (Mail) getIntent().getSerializableExtra("mail");
        }

        MailFragment mailFragment = (MailFragment) getSupportFragmentManager().findFragmentById(R.id.mailFragmentSecond);

        if (mailFragment != null && mail != null) {
            mailFragment.renderMail(mail);
        }
    }
}
