package EntidadesJuego.Estructura;

import java.util.ArrayList;
import java.util.List;
import java.awt.Rectangle;

import CapaLogica.SoundManager;
import CapaLogica.Strategies.StrategiesJugador.CaerNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.CaerStrategy;
import EntidadesJuego.Personaje.Jugador;
import Juego.EntidadJuego;

public class PlataformaQuebradiza extends Plataforma {
    protected float tiempoTranscurrido;
    protected static final float TIEMPO_MAX = 1;
    protected static final int puntos = 300;
    protected boolean empezoContadorTiempo;

    public PlataformaQuebradiza(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataformaQuebradiza();
        tiempoTranscurrido = 0;
        empezoContadorTiempo = false;

        ancho = spriteActual.getWidth();
        alto = spriteActual.getHeight();
        
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
    }

    public void actualizar() {
        tiempoTranscurrido += 0.016f;
    }

    public void desaparecer() {
        SoundManager.playSound(this.toString(), "lego-breaking.wav");
        setActivo(false);
        notificarObserverGrafico();
    }

    private void reestablecerPlataformasCompletasAMisLados() {
        List<EntidadJuego> listaIzquierda = new ArrayList<>();
        List<EntidadJuego> listaDerecha = new ArrayList<>();
        List<EntidadJuego> listaEntera = getPlataformaEntera();

        boolean antesDeMi = true;

        for(EntidadJuego ent : listaEntera) {
            if(ent==this)
                antesDeMi = false;
            else {
                if(antesDeMi) {
                    listaIzquierda.add(ent);
                }
                else {
                    listaDerecha.add(ent);
                }
            }
        }

        antesDeMi = true;

        for(EntidadJuego ent : listaEntera) {
            if(ent==this)
                antesDeMi = false;
            else {
                Plataforma p = (Plataforma) ent;
                if(antesDeMi) {
                    p.setPlataformaEntera(listaIzquierda);
                }
                else {
                    p.setPlataformaEntera(listaDerecha);
                }
            }
        }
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
            System.out.println("sume 300 ptos");
            j.aumentarPuntaje(puntos);
            soportaEntidades = false;
            j.setEnSuelo(false);
            reestablecerPlataformasCompletasAMisLados();
            desaparecer();
        }
        j.actualizarHitbox();
        j.notificarObserverGrafico();
    }
}
