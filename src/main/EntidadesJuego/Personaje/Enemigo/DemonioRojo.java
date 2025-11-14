package EntidadesJuego.Personaje.Enemigo;

import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;
import EntidadesJuego.Proyectil.BolaDeNieve;
import Fabricas.Sprite;
import Juego.EntidadJuego;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Strategies.StrategiesEnemigo.ColisionNormal;
import CapaLogica.Strategies.StrategiesEnemigo.MovimientoNormal;
import Fabricas.Sprite;

public class DemonioRojo extends Enemigo {

    public DemonioRojo(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearDemonioRojo();
        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        posX-=ancho/2;
        posY-=alto/2;
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        resistencia=1;
    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoDemonioRojo(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }
    
    public void dropearPocion() {
        powerUpManager.dropPocion(posX, posY);
    }

    public void colisionarCon(EntidadJuego ent) {
        if(ent!=this)
            ent.colisionarCon(this);
    }

    public void colisionarConEnemigo(Enemigo otroEnemigo) {
        estado.colisionarCon(otroEnemigo);
    }

    public void colisionarConProyectil(BolaDeNieve b) {
        estado.colisionarCon(b);
    }

    public void convertirEnBola() {}
}
