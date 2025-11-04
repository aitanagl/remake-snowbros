package EntidadesJuego.PowerUp;

import EntidadesJuego.Personaje.Jugador;

public class Vida extends PowerUp {
    
    public Vida(float[] posiciones) {
        super(posiciones);
        //TODO Auto-generated constructor stub
    }

    @Override
    public void visitarJugador(Jugador jugador) {
        jugador.ganarUnaVida();
        jugador.recogerPowerUp(150);
    }   
}
