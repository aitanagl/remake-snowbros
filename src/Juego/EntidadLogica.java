package src.Juego;

import src.Grafica.Observer;

public interface EntidadLogica{
  public void actualizar();
  public void agregarObserver(Observer obs);
  public void notificarObservers();
  public Object get_sprites();
  public float get_pos_x();
  public float get_pos_y();
}
