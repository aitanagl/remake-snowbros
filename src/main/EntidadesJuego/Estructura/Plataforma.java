package EntidadesJuego.Estructura;

import Fabricas.Sprite;
import Juego.EntidadJuego;
import Observers.ObserverGrafico;

public class Plataforma extends Estructura{
    protected Sprite spriteActual;
    public Plataforma(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataforma();
         
        
        solido=true;
        
    }

    @Override
    public Sprite getSpriteActual() {
        return spriteActual;
    }
    
    public void actualizar(){

    }

    @Override
    public void colisionarCon(EntidadJuego j) {
        j.colisionarCon(this);
    }
}
