package EntidadesJuego.PowerUp;

import EntidadesJuego.Personaje.Jugador;
import Juego.EntidadJuego;

public class Vida extends PowerUp {
    
    public Vida(float[] posiciones) {
        super(posiciones);
        //TODO Auto-generated constructor stub
    }

    @Override
    public void visitarJugador(Jugador jugador) {
        jugador.ganarUnaVida();
    }

    @Override
    public void colisionarCon(EntidadJuego j) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }
    
}
