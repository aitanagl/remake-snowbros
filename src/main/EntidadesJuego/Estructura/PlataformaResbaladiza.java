package EntidadesJuego.Estructura;

import java.awt.Rectangle;

import EntidadesJuego.Personaje.Jugador;

public class PlataformaResbaladiza extends Plataforma {

    
    public PlataformaResbaladiza(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataformaResbaladiza();

        ancho = spriteActual.getWidth();
        alto = spriteActual.getHeight();
        
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        solido = true;
    }
    @Override
    public void aplicarEfecto(Jugador j){
        float velocidad= j.getVelocidadMovimiento();
        j.setVelocidadMovimiento(velocidad-5);
    }

}
