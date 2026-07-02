package cuatrovientos.com.example.pruebabasededatos.model;

import cuatrovientos.com.example.pruebabasededatos.app.MyApplication;
import io.realm.RealmObject;
import io.realm.annotations.PrimaryKey;

public class Sports extends RealmObject{
    @PrimaryKey
    private int id;
    private String name;
    private int image;
    public Sports(String name, int image) {
        this.id = MyApplication.sportsId.incrementAndGet();
        this.name = name;
        this.image = image;
    }
    public Sports(){

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }

}
