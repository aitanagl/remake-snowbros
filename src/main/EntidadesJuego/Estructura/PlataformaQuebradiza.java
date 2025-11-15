package EntidadesJuego.Estructura;

import java.util.ArrayList;
import java.util.List;
import java.awt.Rectangle;

import CapaLogica.Strategies.StrategiesJugador.CaerNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.CaerStrategy;
import EntidadesJuego.Personaje.Jugador;
import Juego.EntidadJuego;

public class PlataformaQuebradiza extends Plataforma {
    protected int tiempoTranscurrido;
    protected static final float TIEMPO_MAX = 300;
    protected static final int puntos = 300;

    public PlataformaQuebradiza(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataformaQuebradiza();
        tiempoTranscurrido = 0;

        ancho = spriteActual.getWidth();
        alto = spriteActual.getHeight();
        
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
    }

    public void actualizar(){
        tiempoTranscurrido += 0.016f;
    }

    public void desaparecer() {
        reestablecerPlataformasCompletasAMisLados();
        setActivo(false);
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
    public void aplicarEfecto(Jugador j){
        if(!(tiempoTranscurrido >= TIEMPO_MAX)){
            j.setPosY(posY-j.getAlto());
            soportaEntidades = true;
        }
        else{
            System.out.println("sume 300 ptos");
            j.aumentarPuntaje(puntos);
            soportaEntidades = false;
            desaparecer();
            j.setEnSuelo(false);
        }
        j.actualizarHitbox();  //por las dudas hago estas dos cosas
        j.notificarObserverGrafico();
    }
}
