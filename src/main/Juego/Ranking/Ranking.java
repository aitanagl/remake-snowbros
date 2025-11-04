package Juego.Ranking;

import java.util.List;

import Juego.ModoDeJuego;

public class Ranking {
  protected List<PuntajeJugador>top5;

  public Ranking(Long puntaje, ModoDeJuego modoDeJuego){
    if(top5.size()<5 || puntaje>top5.getLast().getPuntaje()){
      agregarNuevoPuntaje(new PuntajeJugador(modoDeJuego, puntaje));
    }
  }

  private void agregarNuevoPuntaje(PuntajeJugador nuevoPuntaje){
    top5.add(nuevoPuntaje);
    top5.sort((p1, p2) -> Long.compare(p2.getPuntaje(), p1.getPuntaje()));
    if(top5.size()>5){
      top5.remove(top5.getLast());
    }
    actualizarPosiciones();
  }

  private void actualizarPosiciones() {
    for(int i=0; i<top5.size(); i++){
      top5.get(i).setPosicion(i+1);
    }
  }
}
