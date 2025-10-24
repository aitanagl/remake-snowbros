package EntidadesJuego.PowerUp;

import EntidadesJuego.Personaje.Jugador;
import Juego.EntidadJuego;

public class PocionAzul extends Pocion {
    protected float incrementoVelocidad;

    public PocionAzul(float[] posiciones) {
        super(posiciones);
        //this.incrementoVelocidad = incrementoVelocidad;
        //como lo saque del parametro, no se donde pasar ese atributo incrementovelocidad..
    }

    @Override
    public void visitarJugador(Jugador jugador) {
        jugador.aplicarPocionAzul(incrementoVelocidad);    
    }

    @Override
    public void colisionarCon(EntidadJuego j) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }
    
}
