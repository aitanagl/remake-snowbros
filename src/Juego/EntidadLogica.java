package src.Juego;

import src.Fabricas.Sprite;
import src.Grafica.Observer;

public interface EntidadLogica{
  public void actualizar();
  public void agregarObserver(Observer obs);
  public void notificarObservers();
  public Sprite get_sprites();
  public float get_pos_x();
  public float get_pos_y();
}
