package Interfaces;

import Juego.ControladorJuego;
import Observers.Observer;

public interface ControladorGrafica {
	public void registrarControladorJuego(ControladorJuego controlador_juego);
  public void mostrarPantallaMenu();
  public void mostrarPantallaRanking();
	public void mostrarPantallaFinJuego();
  public void mostrarPantallaJugable();
	public Observer registrarEntidad(EntidadLogica entidad_logica);
	public Observer registrarJugador(EntidadJugador entidad_jugador);
	public Observer registrarSilueta(EntidadLogica silueta);
}