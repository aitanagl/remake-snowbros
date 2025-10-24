package EntidadesJuego.Estructura;

import Fabricas.Sprite;
import Juego.EntidadJuego;

public class Obstaculo extends Estructura {
    protected Sprite spriteActual;

    public Obstaculo(float[] posiciones, String ruta) {
        super(posiciones);
        this.destructible = true;
    }

    @Override
    public Sprite getSpriteActual() {
        return spriteActual;
    }

    @Override
    public void actualizar() {
        
    }


    @Override
    public void colisionarCon(EntidadJuego j) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }
}

