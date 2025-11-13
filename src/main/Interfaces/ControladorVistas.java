package Interfaces;

import EntidadesJuego.Personaje.Jugador;

public interface ControladorVistas {
	public void accionarInicioJuego();
	public void accionarPantallaPuntajes();
	public void accionarPantallaModoJuego();
	public void cambiarModoJuego(int modo);
	public void accionarPantallaMenu();
	public void accionarPanelClasico();
	public void accionarPanelSupervivencia();
	public void accionarPanelContraReloj();
    public void limpiarPanelJugable();
}