package src.capa_vista;

public interface ControladorGrafico {
  public void mostrarEntidad(/*e:EntidadJuego*/);
  public void ocultarEntidad(/*e:EntidadJuego*/);
  public void actualizarPosicion(/*e:EntidadJuego*/);
  public void inicializar();
  public void dibujarFrame();
  public void limpiarPantalla();
  public void mostrarNivel(/*n:Nivel*/);

    public void mostrar_pantalla_inicial();

    public void mostrar_pantalla_nivel();
}
