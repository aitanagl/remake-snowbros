package Observers;

import javax.swing.JLabel;
import javax.swing.JPanel;

import Juego.EntidadJuego;

public class ObserverGrafico extends JLabel {
	
	private static final long serialVersionUID = 1L;
	protected EntidadJuego entidadObservada;
	
	public ObserverGrafico(EntidadJuego entidad) {
		super();
		actualizar();
		entidadObservada=entidad;
	}

	public void actualizar() {
		if (entidadObservada == null)
      return;
    setVisible(entidadObservada.isActivo());
	}
	public void removerDelContenedor(JPanel contenedor) {
	}
}