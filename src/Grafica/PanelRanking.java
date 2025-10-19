package Grafica;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JPanel;

import Interfaces.ControladorVistas;

public class PanelRanking  extends PanelVista{
    protected JPanel panelRanking;
    protected JButton botonInicio;

    public PanelRanking(ControladorVistas controlador_vistas){
        super(controlador_vistas);
        setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		setLayout(null);
		agregar_imagen_fondo("Assets/Sprites/pantalla_inicio.jpg");
		agregar_boton_iniciar();
    }

    protected void agregar_boton_iniciar(){
        botonInicio =  new JButton();
		decorar_boton_iniciar();
		registrar_oyente_boton_iniciar();
		this.add(botonInicio);
    }


        protected void decorar_boton_iniciar() {
		transparentar_boton(botonInicio);
		botonInicio.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 100 ,ConstantesVistas.PANEL_ALTO - 150, 200 , 50);
	}

    	protected void registrar_oyente_boton_iniciar() {
		botonInicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controlador_vistas.accionar_inicio_juego();
			}
		});
	}

    protected void transparentar_boton(JButton boton) {
		boton.setOpaque(false);
		boton.setContentAreaFilled(false);
		boton.setBorderPainted(false);
	}
}
