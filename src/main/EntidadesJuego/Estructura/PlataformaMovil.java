package EntidadesJuego.Estructura;

import EntidadesJuego.Personaje.Jugador;
import Fabricas.Sprite;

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
    public void aplicarEfecto(Jugador j){
        j.setPosX(posX-j.getAncho());
        j.setPosY(posY-j.getAlto());
        //estado caida falso
    }
    
}
