package EntidadesJuego.PowerUp;

import EntidadesJuego.Personaje.Jugador;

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


    
}
