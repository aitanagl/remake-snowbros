package EntidadesJuego.PowerUp;

import CapaLogica.Estados.EstadoEntidad;
import EntidadesJuego.Personaje.Jugador;
import Fabricas.Sprite;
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
    public void colisionarCon(EntidadLogica j) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }
    
}
