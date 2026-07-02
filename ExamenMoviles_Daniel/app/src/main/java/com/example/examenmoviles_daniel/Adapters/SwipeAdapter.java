package com.example.examenmoviles_daniel.Adapters;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.examenmoviles_daniel.Fragments.ListaFragment;
import com.example.examenmoviles_daniel.Fragments.ResumenFragment;
import com.example.examenmoviles_daniel.Fragments.TiendasFragment;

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
                return new TiendasFragment();
            case 1:
                return new ListaFragment();
            case 2:
                return new ResumenFragment();
            default:
                return new TiendasFragment();
        }
    }
    @Override
    public int getItemCount() {
        return 3; //Numero de fragments
    }


}
