package Juego;

import java.awt.Rectangle;
import java.util.List;

import Fabricas.Sprite;
import Interfaces.EntidadLogica;
import Observers.Observer;

public abstract class EntidadJuego implements EntidadLogica {
    protected float posX;
    protected float posY;
    protected List<Sprite> sprites;
    protected Rectangle hitbox; 
    protected List<Observer> obs; 
    protected boolean activo;
    
    
    public float get_pos_x() {
        return posX;
    }
    public void set_pos_x(float posX) {
        this.posX = posX;
    }

    public float get_pos_y() {
        return posY;
    }
    public void set_pos_y(float posY) {
        this.posY = posY;
    }

    public List<Sprite> get_Sprites() {
        return sprites;
    }
    public void setSprites(List<Sprite> sprites) {
        this.sprites = sprites;
    }

    public Rectangle getHitbox() {
        return hitbox;
    }
    public void setHitbox(Rectangle hitbox) {
        this.hitbox = hitbox;
    }

    public List<Observer> getObs() {
        return obs;
    }
    public void setObs(List<Observer> obs) {
        this.obs = obs;
    }

    public boolean isActivo() {
        return activo;
    }
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    
    //abstractos

    public abstract void notificarObservers();
    public abstract void agregarObserver(Observer obs);

/*  todavia no nos preocupamos por colisiones..

    public abstract void colisionarCon(Jugador j);
    public abstract void colisionarCon(Enemigo e);
    public abstract void colisionarCon(PowerUp p);
    public abstract void colisionarCon(Plataforma p);
    public abstract void colisionarCon(Obstaculo o);
    public abstract void colisionarCon(Proyectil p);
*/
}
