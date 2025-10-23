package Interfaces;

import Observers.*;
import Juego.ControladorJuego;

public interface ControladorGrafica {
	public void registrarControladorJuego(ControladorJuego controlador_juego);
  public void mostrarPantallaMenu();
  public void mostrarPantallaRanking();
	public void mostrarPantallaFinJuego();
  public void mostrarPantallaJugable();
	public ObserverGrafico registrarEntidad(EntidadLogica entidad_logica);
	public ObserverGrafico registrarJugador(EntidadJugador entidad_jugador);
	public ObserverGrafico registrarSilueta(EntidadLogica silueta);
}