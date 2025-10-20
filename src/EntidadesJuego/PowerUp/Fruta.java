package EntidadesJuego.PowerUp;

import EntidadesJuego.Personaje.Jugador;

public class Fruta extends PowerUp {
    protected int puntos;

    public Fruta(int puntos) {
        this.puntos = puntos;
    }

    @Override
    public void visitarJugador(Jugador jugador) {
        jugador.aumentarPuntaje(puntos);    
    }
    
}
