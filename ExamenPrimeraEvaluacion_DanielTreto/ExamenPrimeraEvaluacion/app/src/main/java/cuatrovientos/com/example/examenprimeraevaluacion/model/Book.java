package cuatrovientos.com.example.examenprimeraevaluacion.model;

import cuatrovientos.com.example.examenprimeraevaluacion.app.MyApp;
import io.realm.RealmObject;
import io.realm.annotations.PrimaryKey;
public class Book extends RealmObject {
    @PrimaryKey
    private int id;
    private String nombre;
    private String autor;
    private String estado;
    private Integer rating;
    private int imagen;
    private boolean favorito;


    public Book() {
    }

    public Book(String nombre, String autor, String estado, Integer rating, int imagen, boolean favorito) {
        this.id = MyApp.bookId.incrementAndGet();
        this.nombre = nombre;
        this.autor = autor;
        this.estado = estado;
        this.rating = rating;
        this.imagen = imagen;
        this.favorito = favorito;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getAutor() {
        return autor;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Integer getRating() {
        return rating;
    }

    public int getImagen() {
        return imagen;
    }

    public boolean isFavorito() {
        return favorito;
    }

    public void setFavorito() {
        this.favorito = !favorito;
    }
}
