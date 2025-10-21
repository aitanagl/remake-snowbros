package EntidadesJuego.PowerUp;

import EntidadesJuego.Personaje.Jugador;

public class PocionVerde extends Pocion {

    public PocionVerde(float[] posiciones) {
        super(posiciones);
    }

    @Override
    public void visitarJugador(Jugador jugador) {
        jugador.aplicarPocionVerde();    
    }
    
}
