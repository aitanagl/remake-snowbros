package EntidadesJuego.Estructura;

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;

public class ParedDestructible extends Pared {

    protected static final int puntos = 150;

    public ParedDestructible(float[] posiciones) {
        super(posiciones);
    }
    public void desaparecer(){
        //animacion destruccion 
       //spriteAutomatico(claveSkinActual.PAREDDESTRUIDA); 
       setActivo(false);
       notificarObserverGrafico();
       Jugador jugador = Jugador.getInstance();
       jugador.aumentarPuntaje(puntos);
    }
    public void colisionarCon(Enemigo e){
        e.colisionarCon(this);
    }
    
}
