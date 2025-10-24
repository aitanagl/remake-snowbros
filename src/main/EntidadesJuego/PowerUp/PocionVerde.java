package EntidadesJuego.PowerUp;

import EntidadesJuego.Personaje.Jugador;
import Juego.EntidadJuego;

public class PocionVerde extends Pocion {

    public PocionVerde(float[] posiciones) {
        super(posiciones);
    }

    @Override
    public void visitarJugador(Jugador jugador) {
        jugador.aplicarPocionVerde();    
    }

    @Override
    public void colisionarCon(EntidadJuego j) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }
    
}
