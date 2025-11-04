package EntidadesJuego.Estructura;

import EntidadesJuego.Personaje.Jugador;

public class PlataformaTrampa extends Plataforma {

    public PlataformaTrampa(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataformaTrampa();
         
    }


    public void aplicarEfecto(Jugador j) {
        j.setPosY(posY-j.getAlto());
        j.perderUnaVida();
    }
    
}
