package EntidadesJuego.Estructura;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;

public class ParedDestructible extends Pared {

    protected static final int puntos = 150;

    public ParedDestructible(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearParedDestructible();
    }

    public int getPuntos() {
      return puntos;
    }

    public void desaparecer(){
        //animacion destruccion 
       //spriteAutomatico(claveSkinActual.PAREDDESTRUIDA); 
       setActivo(false);
       notificarObserverGrafico();
    }

    public void colisionarCon(Enemigo e){
        e.colisionarCon(this);
    }
    public void colisionarCon(Jugador j){
        j.colisionarCon(this);
    }
    
}
