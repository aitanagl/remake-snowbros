package EntidadesJuego.Estructura;

import Fabricas.Sprite;
import Observers.ObserverGrafico;

public class PlataformaQuebradiza extends Plataforma {
    protected Sprite spriteActual;

    public PlataformaQuebradiza(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataformaQuebradiza();
         
    }
    
    @Override
    public Sprite getSpriteActual() {
        // TODO Auto-generated method stub
        return spriteActual;
    }
}
