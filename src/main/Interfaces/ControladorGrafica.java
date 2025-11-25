package Interfaces;

import EntidadesJuego.Personaje.Jugador;
import Helpers.TimerManager;
import Juego.ControladorJuego;
import Juego.EntidadJuego;
import Juego.Nivel.Nivel;
import Observers.ObserverGrafico;

public interface ControladorGrafica {
	public void registrarControladorJuego(ControladorJuego controlador_juego);
	public void mostrarPantallaMenu();
	public void mostrarPantallaRanking();
	public void mostrarPantallaFinJuego();
 	public void mostrarPantallaJugable();
	public ObserverGrafico registrarEntidad(EntidadJuego entidadjuego);
	public ObserverGrafico registrarJugador(Jugador entidadJugador);
	public ObserverGrafico registrarSilueta(EntidadJuego silueta);
	public void registrarHUDJugador(Jugador jugador);
	public void registrarHUDNivel(Nivel nivel);
	public void juegoTerminado(Jugador jugador);
	public void repintar();
	public void eliminarEntidad(EntidadJuego entidad);
	public void mostrarTransicion(Runnable cambioDeNivel);
	public void registrarHUDTimer(TimerManager timerManager);
	public void limpiarPanelJugable();
}