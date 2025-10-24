package EntidadesJuego.PowerUp;

import EntidadesJuego.Personaje.Jugador;
import Juego.EntidadJuego;

public class Fruta extends PowerUp {
    protected int puntos;

    public Fruta(float[] posiciones) {
        super(posiciones);
        //this.puntos = puntos;
        //como lo saque del parametro, no se donde pasar ese atributo
    }

    @Override
    public void visitarJugador(Jugador jugador) {
        jugador.aumentarPuntaje(puntos);    
    }

    @Override
    public void colisionarCon(EntidadJuego j) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }
    
}
