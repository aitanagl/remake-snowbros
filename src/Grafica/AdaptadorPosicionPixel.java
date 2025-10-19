package src.Grafica;

public class AdaptadorPosicionPixel {
	
	public static float transformar_x(float x) {
		return x;
	}
	
	// Las coordenadas gráficas se miden de arriba hacia abajo
	public static float transformar_y(float y) {
		return ConstantesVistas.PANEL_ALTO - y;
	}
}