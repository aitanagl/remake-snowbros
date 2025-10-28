package Interfaces;

import Observers.*;
import Juego.ControladorJuego;
import Juego.EntidadJuego;

public interface ControladorGrafica {
	public void registrarControladorJuego(ControladorJuego controlador_juego);
  public void mostrarPantallaMenu();
  public void mostrarPantallaRanking();
	public void mostrarPantallaFinJuego();
  public void mostrarPantallaJugable();
	public ObserverGrafico registrarEntidad(EntidadJuego entidadjuego);
	public ObserverGrafico registrarJugador(EntidadJugador entidadJugador);
	public ObserverGrafico registrarSilueta(EntidadLogica silueta);
}