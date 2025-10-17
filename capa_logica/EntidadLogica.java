package capa_logica;

public interface EntidadLogica{
  public void actualizar();
  public void agregarObserver(Observer obs);
  public void notificarObservers();
}
