package EntidadesJuego.Estructura;

import Fabricas.Sprite;
import Observers.ObserverGrafico;

public class PlataformaTrampa extends Plataforma {
    protected Sprite spriteActual;

    public PlataformaTrampa(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataformaTrampa();
         
    }

    @Override
    public Sprite getSpriteActual() {
        // TODO Auto-generated method stub
        return spriteActual;
    }
    
}
