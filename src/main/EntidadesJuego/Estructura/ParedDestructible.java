package EntidadesJuego.Estructura;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;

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
    public void colisionarCon(Jugador j){
        j.colisionarCon(this);
    }
    
}
