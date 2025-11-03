package EntidadesJuego.PowerUp;

import EntidadesJuego.Personaje.Jugador;

public class PocionRoja extends Pocion {
    protected int incrementoFuerza;

    public PocionRoja(float[] posiciones) {
        super(posiciones);
        //this.incrementoFuerza = incrementoFuerza;
        //como lo saque del parametro, no se donde pasar ese atributo
    }

    @Override
    public void visitarJugador(Jugador jugador) {
        jugador.aplicarPocionRoja(incrementoFuerza);    
    }

   
    
}
