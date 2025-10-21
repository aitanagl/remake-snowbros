package CapaLogica;

public class AdaptadorPosicionPixel {
    // ===== CONSTANTES DE CONVERSIÓN =====
    public static final float ANCHO_LOGICO = 320.0f;
    public static final float ALTO_LOGICO = 240.0f;
    public static final float ANCHO_GRAFICO = 960.0f;
    public static final float ALTO_GRAFICO = 720.0f;
    
    private static final float ESCALA_X = ANCHO_GRAFICO / ANCHO_LOGICO;  // 3.0
    private static final float ESCALA_Y = ALTO_GRAFICO / ALTO_LOGICO;    // 3.0

    public float transformar_xAGrafica(float x){
        return x/ESCALA_X;
    }
    public float transformar_yAGrafica(float y){
        return y/ESCALA_Y;
    }
    public float transformar_xALogica(float x){
        return x*ESCALA_X;
    }
    public float transformar_yALogica(float y){
        return y*ESCALA_Y;
    }
}
