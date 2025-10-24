package EntidadesJuego.Estructura;

import Fabricas.Sprite;
import Observers.ObserverGrafico;

public class PlataformaMovil extends Plataforma {
    protected Sprite spriteActual;

    public PlataformaMovil(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataformaMovil();
         
    }

    @Override
    public Sprite getSpriteActual() {
        return spriteActual;
    }
    
}
