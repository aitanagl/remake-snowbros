package src.Fabricas;

public class Sprite {
    protected String ruta;


    public Sprite(String path){
        ruta = path;
    }
    public String get_ruta_imagen_actual(){
        return ruta;
    }
}
