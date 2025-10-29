package Interfaces;

import Observers.*;
import EntidadesJuego.Personaje.Jugador;
import Juego.ControladorJuego;
import Juego.EntidadJuego;
import Juego.Nivel.Nivel;

public interface ControladorGrafica {
	public void registrarControladorJuego(ControladorJuego controlador_juego);
    public void mostrarPantallaMenu();
    public void mostrarPantallaRanking();
	public void mostrarPantallaFinJuego();
 	public void mostrarPantallaJugable();
	public ObserverGrafico registrarEntidad(EntidadJuego entidadjuego);
	public ObserverGrafico registrarJugador(EntidadJuego entidadJugador);
	public ObserverGrafico registrarSilueta(EntidadJuego silueta);
	public void registrarHUDJugador(Jugador jugador);
	public void registrarHUDNivel(Nivel nivel);
}