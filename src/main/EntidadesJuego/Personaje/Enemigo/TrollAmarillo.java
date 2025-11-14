package EntidadesJuego.Personaje.Enemigo;

import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Strategies.StrategiesEnemigo.MovimientoConSalto;
import Fabricas.Sprite;

public class TrollAmarillo extends Enemigo {
    protected static final int puntosAlCongelar = 300;
    protected static final int puntosAlEmpujar = 500;
    protected Sprite spriteActual;

    public TrollAmarillo(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearTrollAmarillo();
        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        resistencia = 1;
        posX-=ancho/2;
        posY-=alto/2;
        enSuelo=true;
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        comportamientoMovimiento=new MovimientoConSalto();
        velocidadMovimiento=20f;
    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoTrollAmarillo(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }
    
    public void dropearPocion() {
        powerUpManager.dropPocion(posX, posY);
    }

//Metodos

    public void convertirEnBola() {}
}