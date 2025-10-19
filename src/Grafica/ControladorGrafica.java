package src.Grafica;

import src.Juego.ControladorJuego;
import src.Juego.EntidadJugador;
import src.Juego.EntidadLogica;

public interface ControladorGrafica {
	public void registrar_controlador_juego(ControladorJuego controlador_juego);
  public void mostrar_pantalla_menu();
  public void mostrar_pantalla_ranking();
	public void mostrar_pantalla_fin_juego();
  public void mostrar_pantalla_jugable();
	public Observer registrar_entidad(EntidadLogica entidad_logica);
	public Observer registrar_jugador(EntidadJugador entidad_jugador);
	public Observer registrar_silueta(EntidadLogica silueta);
}
/*public interface ControladorGrafico
  public void mostrarEntidad(e:EntidadJuego);
  public void ocultarEntidad(e:EntidadJuego);
  public void actualizarPosicion(e:EntidadJuego);
  public void inicializar();
  public void dibujarFrame();
  public void limpiarPantalla();
  public void mostrarNivel(n:Nivel);*/