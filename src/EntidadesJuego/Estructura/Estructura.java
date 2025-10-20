package EntidadesJuego.Estructura;

import java.util.ArrayList;
import java.awt.Rectangle;


import Juego.EntidadJuego;
import Observers.Observer;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;

public abstract class Estructura extends EntidadJuego {
    protected boolean solido;
    protected boolean destructible;
    protected float x,y;

    public Estructura(float x, float y){
        this.x = x;
        this.y = y;
        this.activo = true;
        this.solido = true;
        this.destructible = false;
        this.obs = new ArrayList<>();
        this.sprites = new ArrayList<>();
        this.hitbox = new Rectangle((int)x, (int)y);
    }

//Getters y setters
    public float getPosX() {
        return x;
    }

    public float getPosY() {
        return y;
    }

    public void setPosX(float newx) {
        x = newx;
    }

    public void setPosY(float newy) {
        y = newy;
    }

//Metodos

    public void notificarObservers(){
        for(Observer obser: obs)
            obser.actualizar();
    }
    public void agregarObserver(Observer obs){
        this.obs.add(obs);
    }

    public abstract void colisionarCon(Jugador j);
    public abstract void colisionarCon(Enemigo e);
    public abstract void colisionarCon(PowerUp p);
    public abstract void colisionarCon(Plataforma p);
    public abstract void colisionarCon(Obstaculo o);
    public abstract void colisionarCon(Proyectil p);

    public boolean isSolido() {
        return solido;
    }
    
    public void setSolido(boolean solido) {
        this.solido = solido;
    }
    
    public boolean isDestructible() {
        return destructible;
    }
    
    public void setDestructible(boolean destructible) {
        this.destructible = destructible;
    }
}
