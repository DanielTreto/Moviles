package cuatrovientos.com.example.bottomnavigationview;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import cuatrovientos.com.example.bottomnavigationview.fragments.HomeFragment;
import cuatrovientos.com.example.bottomnavigationview.fragments.SettingsFragment;
import cuatrovientos.com.example.bottomnavigationview.fragments.UserFragment;

public class SwipeAdapter extends FragmentStateAdapter {
    public SwipeAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
//Devuelve el fragment que se corresponde con la posición
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new UserFragment();
            case 1:
                return new HomeFragment();
            case 2:
                return new SettingsFragment();
            default:
                return new HomeFragment();
        }
    }
    @Override
    public int getItemCount() {
        return 3; //Numero de fragments
    }


}
