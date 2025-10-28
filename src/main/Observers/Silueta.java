package Observers;

import CapaLogica.AdaptadorPosicionPixel;
import Fabricas.FabricaSprites;
import Interfaces.EntidadLogica;
import Juego.EntidadJuego;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class Silueta extends ObserverGrafico{
	
	private static final long serialVersionUID = 1L;
	protected EntidadLogica entidadObservada;
	protected AdaptadorPosicionPixel adaptador;
	protected FabricaSprites fabricasprites;
	
	public Silueta(EntidadLogica entidadObservada) {
		super();
		this.entidadObservada = entidadObservada;
		actualizar();
	}

    public void actualizar() {
		if(entidadObservada!=null) {
			actualizarImagen();
			actualizarPosicionTamano();
		}
    }
	
	public void actualizar(EntidadJuego ent) {
		if(entidadObservada!=null) {
			actualizarImagen();
			actualizarPosicionTamano();
		}
	}
	
	/*protected void actualizarImagen() {
		String ruta = "ruta nula";
		if(entidadObservada!=null) {
			
			ruta = fabricasprites.crearPathIcon(entidadObservada.getClass().getSimpleName());
			java.net.URL url = getClass().getClassLoader().getResource(ruta);
			if (url != null) {
				setIcon(new ImageIcon(url));
			}

			System.out.println(entidadObservada.getClass().getSimpleName());
			String rutaCompleta = "C:/Users/glait/p-comision-01" + ruta;

			//setIcon(new ImageIcon("C:/Users/glait/p-comision-01Assets/Sprites/TrollAmarillo/troll_amarillo_quieto.png"));
			//setIcon(new ImageIcon(fabricasprites.crearPathIcon(rutaCompleta)));
			
			System.out.println("La ruta icono ahora es: " + ruta);

			System.out.println("Entre al if!! lalala");
	}else {
        System.err.println("No se encontró la imagen: " + ruta);
			}
			
	}*/

	protected void actualizarImagen() {
		if(entidadObservada != null) {
			// ruta relativa al classpath
			//String ruta = FabricaSprites.getfabricasprites().crearPathIcon(entidadObservada.getClass().getSimpleName());
			String ruta = entidadObservada.getSpriteActual().getRuta();

			// carga desde classpath
			java.net.URL url = getClass().getClassLoader().getResource(ruta);

			if(url != null) {
				setIcon(new ImageIcon(url));
				// Opcional: ajustar tamaño del JLabel al icono
				ImageIcon icon = (ImageIcon) getIcon();
				setBounds((int)(entidadObservada.getPosX()),
						(int)(entidadObservada.getPosY()),
						icon.getIconWidth(), icon.getIconHeight());
			} else {
				System.err.println("No se encontró la imagen: " + ruta);
			}
		}
	}

	
	protected void actualizarPosicionTamano() {
    float x = entidadObservada.getPosX();
    float y = entidadObservada.getPosY();

    ImageIcon icon = (ImageIcon) getIcon();
    if (icon == null) {
        System.err.println("⚠️ Icono no cargado para " + entidadObservada.getClass().getSimpleName());
        return;
    }

    int ancho = icon.getIconWidth();
    int alto = icon.getIconHeight();

    setBounds((int)x, (int)y, ancho, alto);
}

}