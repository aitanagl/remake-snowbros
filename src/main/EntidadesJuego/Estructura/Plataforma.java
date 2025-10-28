package EntidadesJuego.Estructura;

import EntidadesJuego.Personaje.Jugador;
import java.awt.Rectangle;

public class Plataforma extends Estructura{
    public Plataforma(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataforma();
        
        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        solido=true;
        
    }

   
    
    public void actualizar(){

    }

    
    public void aplicarEfecto(Jugador j) {
        j.setPosY(posY-j.getAlto()/2);
        //j.cambiarEstadoDeCaida
        soportaEntidades=true;
    }
    
}
