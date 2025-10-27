package EntidadesJuego.Estructura;

import EntidadesJuego.Personaje.Jugador;
import Fabricas.Sprite;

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

    public void aplicarEfecto(Jugador j) {
        j.setPosY(posY-j.getAlto());
        j.perderUnaVida();
    }
    
}
