package EntidadesJuego.Personaje.Enemigo;

import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Strategies.StrategiesEnemigo.ColisionNormal;
import CapaLogica.Strategies.StrategiesEnemigo.MovimientoConSalto;
import Fabricas.Sprite;

public class TrollAmarillo extends Enemigo {
    protected Sprite spriteActual;

    public TrollAmarillo(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearTrollAmarillo();
        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        posX-=ancho/2;
        posY-=alto/2;
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        velocidadMovimiento=2.0f; //se mueve rapido
        comportamientoColision= new ColisionNormal();
        comportamientoMovimiento= new MovimientoConSalto(60, 50f);

    }
    
    @Override
    public Sprite getSpriteActual() {
        return spriteActual;
    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoTrollAmarillo(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }

  
    
}