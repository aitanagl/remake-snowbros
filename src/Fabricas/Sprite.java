package Fabricas;

public class Sprite {
    protected String ruta;


    public Sprite(String path){
        ruta = path;
    }
    public String getRutaImagenActual(){
        return ruta;
    }
}
