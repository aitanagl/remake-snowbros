package Observers;

import CapaLogica.AdaptadorPosicionPixel;
import Interfaces.EntidadLogica;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
public class ObserverGrafico extends JLabel implements Observer{
	
	private static final long serialVersionUID = 1L;
	protected EntidadLogica entidad_observada;
	protected AdaptadorPosicionPixel adaptador;
	
	public ObserverGrafico(EntidadLogica entidad_observada) {
		super();
		this.entidad_observada = entidad_observada;
		adaptador=new AdaptadorPosicionPixel();
		actualizar();
	}
	
	public void actualizar() {
		actualizar_imagen();
		actualizar_posicion_tamano();
	}
	
	protected void actualizar_imagen() {
		String ruta_imagen = entidad_observada.getSpriteActual().get_ruta_imagen_actual();
		ImageIcon icono = new ImageIcon(ruta_imagen);
		setIcon(icono);
	}
	
	protected void actualizar_posicion_tamano() {
		float x =  adaptador.transformar_xAGrafica(entidad_observada.getPosX());
		float y =  adaptador.transformar_yAGrafica(entidad_observada.getPosY());
		int ancho = this.getIcon().getIconWidth();
		int alto = this.getIcon().getIconHeight();
		setBounds((int)x,(int) y, ancho, alto);
	}
}