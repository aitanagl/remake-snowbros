package Grafica.Paneles;

import java.awt.Image;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import Grafica.ConstantesVistas;
import Interfaces.ControladorVistas;

public abstract class PanelVista extends JPanel {
	protected ControladorVistas controladorVistas;
	protected JLabel imagenFondo;

	protected PanelVista (ControladorVistas controladorVistas){
		this.controladorVistas = controladorVistas;
	}

	protected void agregarImagenFondo(String ruta) {
		imagenFondo = new JLabel();
		ImageIcon iconoImagen = new ImageIcon(ruta);
		Image imagenEscalada = iconoImagen.getImage().getScaledInstance(
			ConstantesVistas.PANEL_ANCHO, 
			ConstantesVistas.PANEL_ALTO, 
			Image.SCALE_SMOOTH);
		Icon inconoImagenEscalado = new ImageIcon(imagenEscalada);
		imagenFondo.setIcon(inconoImagenEscalado);
		imagenFondo.setBounds(0,0, ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		this.add(imagenFondo);
		this.setComponentZOrder(imagenFondo, 0);
	}
}