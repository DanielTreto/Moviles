package cuatrovientos.com.example.julenexamenev1.models;

import cuatrovientos.com.example.julenexamenev1.app.MiApp;
import io.realm.RealmObject;
import io.realm.annotations.PrimaryKey;
public class Book extends RealmObject {
    private int id;
    private String titulo;
    private String autor;
    private Integer genero;
    private String estado;
    private Integer estrellas;
    private boolean esFavorito;

    public Book() {
    }

    public Book(String titulo, String autor, String estado, Integer estrellas, Integer genero, boolean esFavorito) {
        this.id= MiApp.bookId.incrementAndGet();
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.estado = estado;
        this.estrellas = estrellas;
        this.esFavorito = esFavorito;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public Integer getGenero() {
        return genero;
    }
    public String getEstado() {
        return estado;
    }

    public Integer getEstrellas() {
        return estrellas;
    }

    public boolean isEsFavorito() {
        return esFavorito;
    }
    public void setEsFavorito(boolean esFavorito){
        this.esFavorito = esFavorito;
    }
    public void setEstado(String estado){
        this.estado = estado;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setEstrellas(Integer estrellas) {
        this.estrellas = estrellas;
    }

    public void setGenero(Integer genero) {
        this.genero = genero;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getId() {
        return this.id;
    }
}