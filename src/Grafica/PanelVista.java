package src.Grafica;

import java.awt.Image;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

public abstract class PanelVista extends JPanel {
    protected ControladorVistas controlador_vistas;
    protected JLabel imagen_fondo;

    protected PanelVista (ControladorVistas controlador_vistas){
        this.controlador_vistas = controlador_vistas;
    }

    	protected void agregar_imagen_fondo(String ruta) {
		imagen_fondo = new JLabel();
		ImageIcon icono_imagen = new ImageIcon(this.getClass().getResource("Assets/Sprites/pantalla_inicio.jpg"));
		Image imagen_escalada = icono_imagen.getImage().getScaledInstance(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO, Image.SCALE_SMOOTH);
		Icon icono_imagen_escalado = new ImageIcon(imagen_escalada);
		imagen_fondo.setIcon(icono_imagen_escalado);
		imagen_fondo.setBounds(0,0, ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		this.add(imagen_fondo);
	}
}