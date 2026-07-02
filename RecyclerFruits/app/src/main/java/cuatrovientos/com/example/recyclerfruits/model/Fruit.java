package cuatrovientos.com.example.recyclerfruits.model;

import cuatrovientos.com.example.recyclerfruits.app.MiApp;
import io.realm.RealmObject;
import io.realm.annotations.PrimaryKey;

public class Fruit extends RealmObject {
    @PrimaryKey
    private int id;
    private String nombre;
    private int imagen;
    public Fruit(){

    }

    public Fruit(String nombre, int imagen){
        this.id= MiApp.fruitsId.incrementAndGet();
        this.nombre = nombre;
        this.imagen = imagen;
    }
    public String getNombre(){
        return nombre;
    }
    public int getImagen(){
        return imagen;
    }
}
