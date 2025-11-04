package EntidadesJuego.Personaje.Enemigo;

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
        resistencia=999;
        velocidadMovimiento=0.5f;
        comportamientoColision=new ColisionNormal();
        comportamientoMovimiento= new MovimientoNormal();
         
    }


    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoCalabaza(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }

    @Override
    public void aumentarNieve(int fuerza){
        // Se aturde temporalmente pero no muere
        if (tiempoInvulnerable <= 0) {
            tiempoInvulnerable = DURACION_INVULNERABLE;
            cambiarEstado(new EstadoCongeladoEnemigo());
        }
    }
    @Override
    public void actualizar() {
        super.actualizar();
        
        if (tiempoInvulnerable > 0) {
            tiempoInvulnerable--;
            if (tiempoInvulnerable == 0 && estado instanceof EstadoCongeladoEnemigo) {
                cambiarEstado(new EstadoEnemigoPatrullando());
            }
        }
    }
    //falta generar fantasmas despues de un tiempo 
}