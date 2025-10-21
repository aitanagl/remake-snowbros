package Observers;

import CapaLogica.AdaptadorPosicionPixel;
import Interfaces.EntidadLogica;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
public class ObserverGrafico extends JLabel implements Observer{
	
	private static final long serialVersionUID = 1L;
	protected EntidadLogica entidadObservada;
	protected AdaptadorPosicionPixel adaptador;
	
	public ObserverGrafico(EntidadLogica entidadObservada) {
		super();
		this.entidadObservada = entidadObservada;
		adaptador=new AdaptadorPosicionPixel();
		actualizar();
	}
	
	public void actualizar() {
		actualizarImagen();
		actualizarPosicionTamano();
	}
	
	protected void actualizarImagen() {
		String ruta = entidadObservada.getSpriteActual().getRuta();
		java.net.URL url = getClass().getClassLoader().getResource(ruta);
    if (url != null) {
        setIcon(new ImageIcon(url));
    } else {
        System.err.println("No se encontró la imagen: " + ruta);
			}
	}
	
	protected void actualizarPosicionTamano() {
		float x =  adaptador.transformar_xAGrafica(entidadObservada.getPosX());
		float y =  adaptador.transformar_yAGrafica(entidadObservada.getPosY());
		 if (getIcon() == null) {
        System.err.println("⚠️ Icono no cargado para " + entidadObservada.getClass().getSimpleName());
        return;
    }
		int ancho = this.getIcon().getIconWidth();
		int alto = this.getIcon().getIconHeight();
		setBounds((int)x,(int) y, ancho, alto);
	}
}