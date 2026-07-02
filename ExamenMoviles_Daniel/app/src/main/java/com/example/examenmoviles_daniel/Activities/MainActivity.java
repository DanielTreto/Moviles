package com.example.examenmoviles_daniel.Activities;

import static com.example.examenmoviles_daniel.Models.Utils.getSampleData;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.example.examenmoviles_daniel.Adapters.SwipeAdapter;
import com.example.examenmoviles_daniel.Adapters.TiendasDataAdapter;
import com.example.examenmoviles_daniel.Models.Item;
import com.example.examenmoviles_daniel.Models.Store;
import com.example.examenmoviles_daniel.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

import io.realm.Realm;
import io.realm.RealmResults;

public class MainActivity extends AppCompatActivity {

    private Realm realm;
    private RealmResults<Store> stores;
    private RealmResults<Item> items;
    private BottomNavigationView bottomNavigation;
    private ViewPager2 viewPager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Inicializar Realm
        realm = Realm.getDefaultInstance();

        //Cargar datos de muestra solo si la base de datos está vacía
        if (realm.where(Store.class).findAll().isEmpty() && realm.where(Item.class).findAll().isEmpty()) {
            realm.beginTransaction();
            realm.copyToRealm(getSampleData());
            realm.commitTransaction();
        }

        stores = realm.where(Store.class).findAll();
        items = realm.where(Item.class).findAll();

        viewPager = findViewById(R.id.viewPager);
        bottomNavigation = findViewById(R.id.bottomNavigation);

        // Configurar el adapter del ViewPager2
        SwipeAdapter adapter = new SwipeAdapter(this);
        viewPager.setAdapter(adapter);

        bottomNavigation.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                Fragment fragment = null;

                if (menuItem.getItemId() == R.id.nav_user) {
                    viewPager.setCurrentItem(0, true);
                    return true;
                } else if (menuItem.getItemId() == R.id.nav_home) {
                    viewPager.setCurrentItem(1, true);
                    return true;
                } else if (menuItem.getItemId() == R.id.nav_settings) {
                    viewPager.setCurrentItem(2, true);
                    return true;
                }

                return false;
            }
        });

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override public void onPageSelected ( int position){
                super.onPageSelected(position);
                switch (position) {
                    case 0:
                        bottomNavigation.setSelectedItemId(R.id.nav_user);
                        break;
                    case 1:
                        bottomNavigation.setSelectedItemId(R.id.nav_home);
                        break;
                    case 2:
                        bottomNavigation.setSelectedItemId(R.id.nav_settings);
                        break;
                }
            }
        });

        // Al abrir la app, poner el fragment central (Users)
        viewPager.setCurrentItem(1,false);
        bottomNavigation.setSelectedItemId(R.id.nav_home);


    }

    private boolean cargarFragment(Fragment fragment) {
        if (fragment != null) {
            getSupportFragmentManager().beginTransaction().replace(R.id.viewPager, fragment).commit();
            return true;
        }
        return false;
    }
}