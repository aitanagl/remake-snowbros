package EntidadesJuego.Estructura;

import java.awt.Rectangle;

import EntidadesJuego.Personaje.Jugador;
import Helpers.SoundManager;

public class PlataformaQuebradiza extends Plataforma {
    protected float tiempoTranscurrido;
    protected static final float TIEMPO_MAX = 1;
    protected static final int puntos = 300;
    protected boolean empezoContadorTiempo;
    private boolean primeraVez;

    public PlataformaQuebradiza(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataformaQuebradiza();
        tiempoTranscurrido = 0;
        empezoContadorTiempo = false;
        primeraVez = true;

        ancho = spriteActual.getWidth();
        alto = spriteActual.getHeight();
        
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
    }

    public void actualizar(float deltaTime) {
        tiempoTranscurrido += deltaTime;
    }

    public void desaparecer() {
        SoundManager.playSound(this.toString(), "lego-breaking.wav");
        setActivo(false);
        notificarObserverGrafico();
    }

    @Override
    public void aplicarEfecto(Jugador j) {
        if(!empezoContadorTiempo) {
            tiempoTranscurrido = 0;
            empezoContadorTiempo = true;
        }

        if(!(tiempoTranscurrido >= TIEMPO_MAX)){
            j.setPosY(posY-j.getAlto());
            soportaEntidades = true;
        }

        else{
            if(primeraVez){
                System.out.println("sume 300 ptos");
                j.aumentarPuntaje(puntos);
                primeraVez = false;
            }
            soportaEntidades = false;
            j.setEnSuelo(false);
            desaparecer();
        }
        j.actualizarHitbox();
        j.notificarObserverGrafico();
    }
}
