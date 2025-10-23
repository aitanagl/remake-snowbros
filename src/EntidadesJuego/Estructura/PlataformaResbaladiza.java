package EntidadesJuego.Estructura;

import Fabricas.Sprite;
import Observers.ObserverGrafico;

public class PlataformaResbaladiza extends Plataforma {

    protected Sprite spriteActual;
    
    public PlataformaResbaladiza(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataformaResbaladiza();
         
    }
    
    @Override
    public Sprite getSpriteActual() {
        // TODO Auto-generated method stub
        return spriteActual;
    }
}
