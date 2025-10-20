package EntidadesJuego.PowerUp;

import EntidadesJuego.Personaje.Jugador;

public class PocionAzul extends Pocion {
    protected float incrementoVelocidad;

    public PocionAzul(float x, float y, float incrementoVelocidad) {
        this.incrementoVelocidad = incrementoVelocidad;
    }

    @Override
    public void visitarJugador(Jugador jugador) {
        jugador.aplicarPocionAzul(incrementoVelocidad);    
    }
    
}
