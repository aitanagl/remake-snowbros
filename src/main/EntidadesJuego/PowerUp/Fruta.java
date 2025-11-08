package EntidadesJuego.PowerUp;

import EntidadesJuego.Personaje.Jugador;

public class Fruta extends PowerUp {
    protected int puntos;

    public Fruta(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearFruta();
        ancho=spriteActual.getWidth();  
        alto=spriteActual.getHeight();
        posX-=ancho/2;          
        posY-=alto/2;
        hitbox = new java.awt.Rectangle((int)posX, (int)posY, ancho, alto);
    }

    @Override
    public void visitarJugador(Jugador jugador) {
        jugador.aumentarPuntaje(puntos);    
    }
}
