package Observers;

import CapaLogica.AdaptadorPosicionPixel;
import CapaLogica.Estados.ClaveSkinsEntidad;
import Fabricas.FabricaSprites;
import Fabricas.Sprite;
import Juego.EntidadJuego;
import javax.swing.ImageIcon;

public class Silueta extends ObserverGrafico{
	
	private static final long serialVersionUID = 1L;
	protected EntidadJuego entidadObservada;
	protected AdaptadorPosicionPixel adaptador;
	protected FabricaSprites fabricasprites;
	
	public Silueta(EntidadJuego entidadObservada) {
		super();
		this.entidadObservada = entidadObservada;
		actualizar();
	}

    public void actualizar() {
		/* if(entidadObservada!=null) {
			actualizarImagen();
			actualizarPosicionTamano();
		} */
		if (entidadObservada != null) {
			// Actualizar posición del JLabel
			setBounds(
				(int) entidadObservada.getPosX(),
				(int) entidadObservada.getPosY(),
				(int) entidadObservada.getAncho(),
				(int) entidadObservada.getAlto()
			);
			
			// Actualizar sprite si cambió
			Sprite spriteActual = entidadObservada.getSpriteActual();
			if (spriteActual != null && spriteActual.getIcon() != null) {
				setIcon(spriteActual.getIcon());
			}
			
			// Forzar repaint
			revalidate();
			repaint();
			
			// Debug solo para proyectiles (opcional)
			if (entidadObservada.getClass().getSimpleName().equals("BolaDeNieve")) {
				System.out.println("DEBUG Silueta: Proyectil actualizado a pos (" + 
								(int)entidadObservada.getPosX() + ", " + (int)entidadObservada.getPosY() + ")");
			}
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
			if(entidadObservada.getEstadoEntidadActual() == ClaveSkinsEntidad.INVISIBLE) setVisible(false);
			else setVisible(true);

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