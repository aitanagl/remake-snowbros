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
		if(entidadObservada!=null) {
			actualizarImagen();
			actualizarPosicionTamano();
		}
	}
	
	protected void actualizarImagen() {
		String ruta = "ruta nula";
		String rutaCompleta = "C:/Users/glait/p-comision-01" + ruta;
		if(entidadObservada!=null) {
			ruta = entidadObservada.getSpriteActual().getRuta();
			/*java.net.URL url = getClass().getClassLoader().getResource(ruta);
			if (url != null) {
				setIcon(new ImageIcon(url));
			}*/
			setIcon(new ImageIcon(rutaCompleta));
			System.out.println("Entre al if!! lalala");

			System.out.println("La ruta icono ahora es: " + rutaCompleta);
	}else {
        System.err.println("No se encontró la imagen: " + rutaCompleta);
			}
			
	}
	
	protected void actualizarPosicionTamano() {
		float x =  adaptador.transformar_xAGrafica(entidadObservada.getPosX());
		float y =  adaptador.transformar_yAGrafica(entidadObservada.getPosY());
		 if (entidadObservada.getSpriteActual().getIcon() == null) {
        System.err.println("⚠️ Icono no cargado para " + entidadObservada.getClass().getSimpleName());
        return;
    }
		ImageIcon icon = (ImageIcon) getIcon();
		int ancho = icon.getIconWidth();
		int alto = icon.getIconHeight();
		
		if (icon != null) {
			setBounds((int)x, (int)y, ancho, alto);
		}

	}
}