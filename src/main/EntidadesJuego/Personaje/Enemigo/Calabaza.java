package EntidadesJuego.Personaje.Enemigo;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Estados.Enemigos.EstadoEnemigo;
import CapaLogica.Estados.Enemigos.EstadoEnemigoClave;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.Sprite;
import java.awt.Rectangle;
 

public class Calabaza extends Enemigo {

    public Calabaza(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearCalabaza();
        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        posX-=ancho/2;
        posY-=alto/2;
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
         
    }
    
    
    public void colisionarConEnemigo(Enemigo otroEnemigo) {

    }

    public void colisionarConProyectil(Proyectil proyectil) {

    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoCalabaza(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }

    /*@Override
    public void notificarObservers() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'notificarObservers'");
    }

    @Override
    public void agregarObserver(Observer obs) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'agregarObserver'");
    }
*/
    

    @Override
    public void colisionarCon(Jugador j) {
        j.perderUnaVida();
    }

    public void colisionarCon(BolaDeNieve b) {
        b.impactarEnemigo(this);
        if (this.cantidadNieveActual >= this.umbralEstadoEnemigo) {
            this.estado = EstadoEnemigoClave.CONGELADO;
            convertirEnBola();
            b.desaparecer();
        }
    }

    @Override
    public void convertirEnBola() {
        this.estado = EstadoEnemigoClave.CONGELADO;
        // Cambiar sprite a bola de nieve
    }


    @Override
    public void colisionarCon(Proyectil proyectil) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }


    
}