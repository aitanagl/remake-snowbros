package EntidadesJuego.PowerUp;

import EntidadesJuego.Personaje.Jugador;

public class PocionRoja extends Pocion {
    protected int incrementoFuerza;

    public PocionRoja(float x, float y, int incrementoFuerza) {
        this.incrementoFuerza = incrementoFuerza;
    }

    @Override
    public void visitarJugador(Jugador jugador) {
        jugador.aplicarPocionRoja(incrementoFuerza);    
    }
    
}
