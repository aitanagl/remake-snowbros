package Interfaces;

import java.awt.Rectangle;
import java.util.List;

import Fabricas.FabricaSprites;
import Fabricas.Sprite;

import Observers.ObserverGrafico;

public interface EntidadLogica{
  public void actualizar();
  //public void agregarObserver(Observer obs);
  //public void notificarObservers();
  public List<Sprite> getSprites();
  public void setSprites(List<Sprite> sprites);
  public Sprite getSpriteActual();
  public void setSpriteActual(Sprite sprite);
  public float getPosX();
  public float getPosY();
  public void setPosX(float x);
  public void setPosY(float y);
  public void agregarObserverGrafico(ObserverGrafico o);
  public void eliminarObserverGrafico(ObserverGrafico o);
  public void notificarObserverGrafico();
  public Rectangle getHitbox();
  public void actualizarHitbox();
  public void colisionarCon(EntidadLogica ent);
  public void noHayColisiones();
}
