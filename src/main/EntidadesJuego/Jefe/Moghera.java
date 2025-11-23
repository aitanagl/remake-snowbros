package EntidadesJuego.Jefe;

import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Escalera;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Fuego;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.FabricaEntidades;
import Fabricas.Sprite;
import Juego.EntidadJuego;
import Juego.Nivel.DisparoListener;

public class Moghera extends Jefe {
    protected boolean disparando;
    protected DisparoListener disparoListener;
    protected FabricaEntidades fabricaEntidades;
    protected float tiempoDesdeQueDisparo;
    protected static final int resistenciaFija = 30;

    public Moghera(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearMoghera();
        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        posX-=ancho/2;
        posY-=alto/2;
        direccionActual = Direccion.IZQUIERDA;
        setPosY(getPosY() - 30);
        MAX_tiempoEntreAtaques=1.5f;
        MAX_tiempoEntreMovimientos=3;

        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        resistencia = resistenciaFija;
        posicionesParaAtacar.add(getPosY());
        posicionesParaAtacar.add(getPosY() - 46*7);
    }

    @Override
    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoMoghera(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }
    @Override
    public void disparar(){
        if(!disparando){
            spriteAutomatico(ClaveSkinEntidad.DISPARANDO);
            Fuego proyectil = dispararfuego();
            float ajuste = getDireccionActual() == Direccion.DERECHA ? getAncho() : -proyectil.getAncho();
            proyectil.setPosX(getPosX() + ajuste);
            proyectil.setPosY(getPosY() + getAlto()/2);
            if(disparoListener!=null){
                disparoListener.onDisparoCreado(proyectil);
            }
        }
    }
    public Fuego dispararfuego(){
        float[] pos={posX,posY};
        Fuego fuego= new Fuego(pos, direccionActual);
        fuego.setDuenio(this);
        return fuego;
    }
    @Override
    public void colisionarCon(EntidadJuego e) {}

    @Override
    public void colisionarCon(Enemigo enemigo) {}

    @Override
    public void colisionarCon(Proyectil proyectil) {
        estado.colisionarCon(proyectil);
    }

    @Override
    public void colisionarCon(PowerUp powerup) {}

    @Override
    public void colisionarCon(Escalera escalera) {}

    @Override
    public void colisionarCon(Plataforma plataforma) {}

    @Override
    public void colisionarCon(Pared pared) {}

    public void colisionarCon(Jugador jugador) {
        estado.colisionarCon(jugador);
    }

    @Override
    public void noHayColisiones() {}

    @Override
    public void colisionarCon(Jefe j) {}
    
    @Override
    public void setDisparoListener(DisparoListener disparo){
        disparoListener=disparo;
    }
}
