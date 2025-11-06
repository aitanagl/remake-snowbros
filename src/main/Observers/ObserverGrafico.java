package Observers;

import javax.swing.JLabel;
import javax.swing.JPanel;

import Juego.EntidadJuego;

public class ObserverGrafico extends JLabel implements Observer{
	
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

        setVisible(entidadObservada.isVisible());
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
	public void removerDelContenedor(JPanel contenedor) {
	}
}