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
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Bomba;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.Sprite;
import Helpers.SoundManager;
import Juego.EntidadJuego;
import Juego.Nivel.DisparoListener;

public class Kamakichi extends Jefe {
    protected boolean disparando; 
    protected DisparoListener disparoListener;
    protected float tiempoDesdeQueDisparo;
    protected static final int resistenciaFija = 30;
   
    public Kamakichi(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearKamakichi();
        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        posX-=ancho/2;
        posY-=alto/2;
        MAX_tiempoEntreAtaques=0.5f;
        MAX_tiempoEntreMovimientos=4;
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        resistencia = resistenciaFija;
        tiempoDesdeQueDisparo=0;
        direccionActual=Direccion.DERECHA;
        posicionesParaAtacar.add(getPosY());
        posicionesParaAtacar.add(getPosY() - 46*6);
        posicionesParaAtacar.add(getPosY() - 46*6 - 46*4);
        MAX_tiempoEntreAtaques=2;
    }

    @Override
    public void actualizar(float deltaTime){
        super.actualizar(deltaTime);

        if(disparando){
            tiempoDesdeQueDisparo+=deltaTime;
        }
        if(tiempoDesdeQueDisparo>=MAX_tiempoEntreAtaques){
            tiempoDesdeQueDisparo=0;
            disparando=false;
        }
    }

    @Override
    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoKamakichi(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }

    public void disparar(){
        if(!disparando){
            Bomba proyectil=dispararBomba();
            SoundManager.playSound(proyectil.toString(), "dispararbomba.wav");
            float ajuste=getDireccionActual()==Direccion.DERECHA? getAncho(): -proyectil.getAncho();
            proyectil.setPosX(getPosX()+ajuste);
            proyectil.setPosY(getPosY()+getAlto()/2);
            if(disparoListener!=null){
                disparoListener.onDisparoCreado(proyectil);
            }
        }
    }

    private Bomba dispararBomba(){
        disparando=true;
        float [] pos={posX,posY};
        Bomba bomba= new Bomba(pos, direccionActual);
        bomba.setDuenio(this);
        direccionActual=(direccionActual==Direccion.DERECHA)? Direccion.IZQUIERDA:Direccion.DERECHA;
        return bomba;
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
    public void colisionarCon(BolaDeNieve bolaDeNieve) {
        estado.colisionarCon(bolaDeNieve);
    }

    @Override
    public void colisionarCon(Escalera escalera) {}

    @Override
    public void colisionarCon(Plataforma plataforma) {}

    @Override
    public void colisionarCon(Pared pared) {}

    @Override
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
