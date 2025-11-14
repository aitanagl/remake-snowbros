package EntidadesJuego.Estructura;

import Juego.EntidadJuego;

public class Pared extends Estructura {

    public Pared(float[] posiciones){
        super(posiciones);
        spriteActual = fabricasprites.crearPared();
        
        destructible=false;
    }    

    public void colisionarCon(EntidadJuego e) {
        e.colisionarCon(this);
    }

    
}
