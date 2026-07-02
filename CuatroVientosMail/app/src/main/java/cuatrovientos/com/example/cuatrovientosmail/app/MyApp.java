package cuatrovientos.com.example.cuatrovientosmail.app;

import android.app.Application;

import java.util.concurrent.atomic.AtomicInteger;

import cuatrovientos.com.example.cuatrovientosmail.models.Mail;
import io.realm.Realm;
import io.realm.RealmConfiguration;
import io.realm.RealmObject;
import io.realm.RealmResults;

public class MyApp extends Application {
    public static AtomicInteger mailID= new AtomicInteger();
    private <T extends RealmObject> AtomicInteger getIdByTable(Realm realm, Class<T> anyClass){
        RealmResults<T> results = realm.where(anyClass).findAll();
        if (results.size()>0){
            return new AtomicInteger(results.max("Id").intValue());
        }else{
            return  new AtomicInteger(0);
        }
    }
    public void onCreate() {
        super.onCreate();
        setUpRealmConfig();
        Realm realm = Realm.getDefaultInstance();
        mailID = getIdByTable(realm, Mail.class);
        realm.close();
    }
    private void setUpRealmConfig() {
        Realm.init(getApplicationContext());
        RealmConfiguration config = new RealmConfiguration
                .Builder()
                .deleteRealmIfMigrationNeeded()
                .build();
        Realm.setDefaultConfiguration(config);
    }


}