package EntidadesJuego.Jefe;

import Fabricas.FabricaEntidades;
import Fabricas.Sprite;
import Juego.EntidadJuego;
import Juego.Nivel.DisparoListener;

import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import CapaLogica.Estados.Jefes.EstadoJefe;
import CapaLogica.Strategies.StrategiesJefe.AtaqueKamakichi;
import EntidadesJuego.Estructura.Escalera;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Bomba;
import EntidadesJuego.Proyectil.Proyectil;

public class Kamakichi extends Jefe {

    public Kamakichi(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearKamakichi();
        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        posX-=ancho/2;
        posY-=alto/2;
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        resistencia=30;
        comportamientoMovimiento = new AtaqueKamakichi();


        posicionesParaAtacar.add(getPosY());
        posicionesParaAtacar.add(getPosY() - 46*6);
        posicionesParaAtacar.add(getPosY() - 46*6 - 46*4);
    }

    @Override
    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoKamakichi(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }
    
    @Override
    public void colisionarCon(EntidadJuego e) {}

    @Override
    public void colisionarCon(Enemigo enemigo) {}

    @Override
    public void colisionarCon(Proyectil proyectil) {}

    @Override
    public void colisionarCon(PowerUp powerup) {}

    @Override
    public void colisionarCon(Escalera escalera) {}

    @Override
    public void colisionarCon(Plataforma plataforma) {}

    @Override
    public void colisionarCon(Pared pared) {}

    @Override
    public void colisionarCon(Jugador jugador) {}

    @Override
    public void noHayColisiones() {}

    @Override
    public void colisionarCon(Jefe j) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }
}
