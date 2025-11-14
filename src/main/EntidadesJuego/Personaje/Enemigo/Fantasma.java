package EntidadesJuego.Personaje.Enemigo;

import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Strategies.StrategiesEnemigo.MovimientoDeambular;
import EntidadesJuego.Estructura.Escalera;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.Sprite;
import Juego.EntidadJuego;
 

public class Fantasma extends Enemigo {
    protected float radioDeambular = 120f;
    protected float xCentroRadio, yCentroRadio;

    public Fantasma(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearFantasma();

        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        posX-=ancho/2;
        posY-=alto/2;

        xCentroRadio = getPosX();
        yCentroRadio = getPosY();
        velocidadMovimiento=0.08f;

        comportamientoMovimiento=new MovimientoDeambular();

        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        resistencia=999;
        velocidadMovimiento=2.0f;
        comportamientoColision=new ColisionAtravesable();
        comportamientoMovimiento=new MovimientoLibre();
         
    }

    public float getRadioDeambular() { return radioDeambular; }

    public float getXCentroRadio() { return xCentroRadio; }

    public float getYCentroRadio() { return yCentroRadio; }
    
    @Override
    public Sprite getSpriteActual() {
        return spriteActual;
    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoFantasma(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }

//Metodos
    @Override
    public void colisionarCon(EntidadJuego e) {}

    @Override
    public void colisionarCon(Enemigo otroEnemigo) {}

    @Override
    public void colisionarCon(BolaDeNieve b) {
        estado.colisionarCon(b);
    }

    @Override
    public void colisionarCon(Proyectil p) {}

    @Override
    public void colisionarCon(PowerUp powerup) {}

    @Override
    public void colisionarCon(Plataforma p) {}

    @Override
    public void colisionarCon(Escalera e) {}
    
    @Override
    public void colisionarCon(Pared p) {}

    @Override
    public void colisionarCon(Jugador j) {
        estado.colisionarCon(j);
    }

    public void colisionarCon(ParedDestructible p) {}

    @Override
    public void noHayColisiones() {}
}