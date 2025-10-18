package capa_logica.entidades_juego;

import capa_logica.Observer;

public interface EntidadLogica{
  public void actualizar();
  public void agregarObserver(Observer obs);
  public void notificarObservers();
}
