package EntidadesJuego.Personaje.Enemigo;

import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import CapaLogica.Estados.Enemigos.EstadoPerseguirDisparando;
import EntidadesJuego.Proyectil.Fuego;
import Fabricas.FabricaEntidades;
import Fabricas.Sprite;
import Juego.EntidadJuego;
import Juego.Nivel.DisparoListener;


public class RanaDeFuego extends Enemigo {
    protected boolean disparando;
    protected DisparoListener disparoListener;
    protected FabricaEntidades fabricaEntidades;
    protected static final float coolDownDisparo=3;
    protected float tiempoDesdeQueDisparo;

    public RanaDeFuego(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearRanaDeFuego();
        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        posX-=ancho/2;
        posY-=alto/2;
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        resistencia=1;
        disparando=false;
        tiempoDesdeQueDisparo=0;
        velocidadMovimiento=25;
        this.relevanteEnPasajeDeNivel=true;
    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoRanaDeFuego(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }
    
    public void dropearPocion() {
        powerUpManager.dropPocion(posX, posY);
    }

    @Override
    public void actualizar(float deltaTime){
        estado.actualizar(deltaTime);
      
        if(disparando){
            tiempoDesdeQueDisparo+=deltaTime;
        }
        if(tiempoDesdeQueDisparo>=coolDownDisparo){
            tiempoDesdeQueDisparo=0;
            disparando=false;
            spriteAutomatico(ClaveSkinEntidad.QUIETO);
        }
    }

    @Override
    public void colisionarCon(EntidadJuego ent) {
        if(ent!=this)
            ent.colisionarCon(this);
    }

    @Override
    public void cambiarAEstadoPerseguir(){
        cambiarEstado(new EstadoPerseguirDisparando());
    }

    @Override
    public void disparar(){
        if(!disparando){
            spriteAutomatico(ClaveSkinEntidad.DISPARANDO);
            Fuego proyectil = dispararFuego();
            float ajuste = getDireccionActual() == Direccion.DERECHA ? getAncho() : -proyectil.getAncho();
            proyectil.setPosX(getPosX() + ajuste);
            proyectil.setPosY(getPosY() + getAlto()/2);
            if(disparoListener!=null){
                disparoListener.onDisparoCreado(proyectil);
            }
        }
    }

    private Fuego dispararFuego(){
        disparando=true;
        float[] pos= {posX,posY};
        Fuego fuego=new Fuego(pos, direccionActual);
        fuego.setDuenio(this);
        return fuego;
    }

    public DisparoListener getDisparoListener() {
        return disparoListener;
    }

    @Override
    public void setDisparoListener(DisparoListener d){
        disparoListener=d;
    }

    @Override
    public boolean disparando() {
        return disparando;
    }

    @Override
    public void setDisparando(boolean disparando) {
        this.disparando = disparando;
    }

    @Override
    public float getCoolDownDisparo() {
        return coolDownDisparo;
    }

    @Override
    public float getTiempoDesdeQueDisparo() {
        return tiempoDesdeQueDisparo;
    }

    @Override
    public void setTiempoDesdeQueDisparo(float tiempoDesdeQueDisparo) {
        this.tiempoDesdeQueDisparo = tiempoDesdeQueDisparo;
    }

}