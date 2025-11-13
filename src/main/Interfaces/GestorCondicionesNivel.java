package Interfaces;

import Juego.EntidadJuego;

public interface GestorCondicionesNivel {
  boolean debeAvanzarNivel();
  boolean debeTerminarPartida();
  void onEntidadEliminada(EntidadJuego entidad, int entidadesRestantes);
  void onTiempoActualizado(int segundosRestantes);
  void onPuntajeActualizado(int puntaje);
  void notificarAvanceNivel();
}