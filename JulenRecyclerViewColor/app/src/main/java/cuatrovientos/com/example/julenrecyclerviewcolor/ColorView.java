package cuatrovientos.com.example.julenrecyclerviewcolor;



public class ColorView {
    private String nombre;
    private String color;
    ColorView(String nombre, String color){
        this.color = color;
        this.nombre = nombre;
    }
    public String getNombre(){
        return nombre;
    }
    public String getColor(){
        return color;
    }
}
