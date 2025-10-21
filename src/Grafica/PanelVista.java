package Grafica;

import java.awt.Image;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import Interfaces.ControladorVistas;

public abstract class PanelVista extends JPanel {
	protected ControladorVistas controladorVistas;
	protected JLabel imagenFondo;

	protected PanelVista (ControladorVistas controlador_vistas){
		this.controladorVistas = controlador_vistas;
	}

	protected void agregarImagenFondo(String ruta) {
		imagenFondo = new JLabel();
		ImageIcon icono_imagen = new ImageIcon(ruta);
		Image imagen_escalada = icono_imagen.getImage().getScaledInstance(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO, Image.SCALE_SMOOTH);
		Icon icono_imagen_escalado = new ImageIcon(imagen_escalada);
		imagenFondo.setIcon(icono_imagen_escalado);
		imagenFondo.setBounds(0,0, ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		this.add(imagenFondo);
	}
}