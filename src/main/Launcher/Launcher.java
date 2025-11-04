package Launcher;

import java.awt.EventQueue;

import Grafica.GUI;
import Interfaces.ControladorGrafica;
import Juego.Juego;

public class Launcher {
	public static void main(String [] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ControladorGrafica controladorGrafica = new GUI();
					Juego juego = new Juego(controladorGrafica);
					controladorGrafica.registrarControladorJuego(juego);
					juego.configurar();
					
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
}