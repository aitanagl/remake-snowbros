package EntidadesJuego.PowerUp;

import EntidadesJuego.Personaje.Jugador;

public class Vida extends PowerUp {

    public Vida() {}

    @Override
    public void visitarJugador(Jugador jugador) {
        jugador.ganarUnaVida();
    }
    
}
