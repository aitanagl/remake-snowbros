package EntidadesJuego.Personaje.Enemigo;

import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Strategies.StrategiesEnemigo.ColisionAtravesable;
import CapaLogica.Strategies.StrategiesEnemigo.MovimientoLibre;
import Fabricas.Sprite;
 

public class Fantasma extends Enemigo {
    protected Sprite spriteActual;

    public Fantasma(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearFantasma();
        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        posX-=ancho/2;
        posY-=alto/2;
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        resistencia=999;
        velocidadMovimiento=2.0f;
        comportamientoColision=new ColisionAtravesable();
        comportamientoMovimiento=new MovimientoLibre();
         
    }
    @Override
    public void aumentarNieve(int fuerza){}
    @Override
    public Sprite getSpriteActual() {
        // TODO Auto-generated method stub
        return spriteActual;
    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoFantasma(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }
    @Override
    public void detectoJugador(){} //mantiene estado patrullando pq movimiento libre lo persigue default

   
    
}