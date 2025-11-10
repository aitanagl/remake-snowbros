package EntidadesJuego.Estructura;

import java.awt.Rectangle;

import CapaLogica.Estados.Jugador.EstadoCayendoJugador;
import CapaLogica.Strategies.StrategiesJugador.CaerNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.CaerStrategy;
import EntidadesJuego.Personaje.Jugador;

public class PlataformaQuebradiza extends Plataforma {
    protected int tiempoTranscurrido;
    protected static final int TIEMPO_MAX = 500;
    protected static final int puntos = 300;

    public PlataformaQuebradiza(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataformaQuebradiza();
        tiempoTranscurrido = 0;

        ancho = spriteActual.getWidth();
        alto = spriteActual.getHeight();
        
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        solido = true;
    }

    public void actualizar(){
        tiempoTranscurrido++;
    }

    public void desaparecer(){
        solido=false;
        setActivo(false);
    }
    @Override
    public void aplicarEfecto(Jugador j){
        if(!(tiempoTranscurrido >= TIEMPO_MAX)){
            j.setPosY(posY-j.getAlto());
            j.actualizarHitbox();  //Actualizar hitbox después de cambiar posición
            j.notificarObserverGrafico();
            soportaEntidades = true;
        }
        else{
            j.aumentarPuntaje(puntos);
            desaparecer();
            CaerStrategy caerStrategy = new CaerNormalStrategy();
            j.cambiarEstadoJugador(new EstadoCayendoJugador(caerStrategy));
        }
    }
}
