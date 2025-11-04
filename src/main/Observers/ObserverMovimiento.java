package Observers;

import javax.swing.JLabel;

import Juego.EntidadJuego;

public class ObserverMovimiento extends JLabel implements Observer{
	
	private static final long serialVersionUID = 1L;
	
	public ObserverMovimiento() {
		super();
		actualizar();
	}

	public void actualizar() {}

  public void actualizar(EntidadJuego e) {}
}