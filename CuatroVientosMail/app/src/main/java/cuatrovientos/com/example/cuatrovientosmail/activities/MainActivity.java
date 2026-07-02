package cuatrovientos.com.example.cuatrovientosmail.activities;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import cuatrovientos.com.example.cuatrovientosmail.R;
import cuatrovientos.com.example.cuatrovientosmail.fragments.InboxFragment;
import cuatrovientos.com.example.cuatrovientosmail.fragments.MailFragment;
import cuatrovientos.com.example.cuatrovientosmail.models.Mail;
import io.realm.Realm;

public class MainActivity extends AppCompatActivity implements InboxFragment.MailListener {
    boolean isMultiPanel;
    private Realm realm;
    private int selectedMailId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        realm = Realm.getDefaultInstance();
        setMultiPanel();

        if (savedInstanceState != null) {
            selectedMailId = savedInstanceState.getInt("UltimoMail", -1);
        }

        if (isMultiPanel && selectedMailId != -1) {
            Mail mail = realm.where(Mail.class).equalTo("Id", selectedMailId).findFirst();
            if (mail != null) {
                renderMailFragment(mail);
            }
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("UltimoMail", selectedMailId);
    }

    @Override
    public void onMailClicked(Mail mail) {
        this.selectedMailId = mail.getId();

        if (isMultiPanel) {
            renderMailFragment(mail);
        } else {
            Mail mailIntent = realm.copyFromRealm(mail);
            Intent intent = new Intent(this, SecondActivity.class);
            intent.putExtra("mail", mailIntent);
            startActivity(intent);
        }
    }

    private void renderMailFragment(Mail mail) {
        MailFragment mailFragment = (MailFragment) getSupportFragmentManager().findFragmentById(R.id.mailFragment);
        if (mailFragment != null) {
            mailFragment.renderMail(mail);
        }
    }

    private void setMultiPanel(){
        isMultiPanel = (findViewById(R.id.mailFragment) != null);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (realm != null) {
            realm.close();
        }
    }
}
