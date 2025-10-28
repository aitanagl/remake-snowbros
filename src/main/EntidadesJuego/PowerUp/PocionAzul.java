package EntidadesJuego.PowerUp;

import EntidadesJuego.Personaje.Jugador;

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

   
    
}
