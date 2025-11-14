package EntidadesJuego.Personaje.Enemigo;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Estados.Enemigos.EstadoInmovilizadoEnemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.Sprite;
import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Estados.Enemigos.EstadoCongeladoEnemigo;
import CapaLogica.Estados.Enemigos.EstadoEnemigoPatrullando;
import CapaLogica.Strategies.StrategiesEnemigo.ColisionNormal;
import CapaLogica.Strategies.StrategiesEnemigo.MovimientoNormal;
import Fabricas.Sprite;
 

public class Calabaza extends Enemigo {
    private int tiempoInvulnerable = 0;
    private static final int DURACION_INVULNERABLE = 180;

    public Calabaza(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearCalabaza();
        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        posX-=ancho/2;
        posY-=alto/2;
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        resistencia = 999; //esta mal creo yo, simplemente tengo que hacer que se deje de mover y se ponga celeste
        //como si estuviera congelado cunado le pega una bola de nieve idk
    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoCalabaza(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }

    @Override
    public void colisionarCon(Enemigo otro){}
    
    @Override
    public void colisionarCon(Jugador j) {
        j.perderUnaVida();
    }

    @Override
    public void colisionarCon(BolaDeNieve b) {
        this.cambiarEstado(new EstadoInmovilizadoEnemigo());
    }

    @Override
    public void colisionarCon(Proyectil proyectil) {
        this.cambiarEstado(new EstadoInmovilizadoEnemigo());
    }
    
}