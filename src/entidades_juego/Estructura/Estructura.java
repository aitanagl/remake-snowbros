package src.entidades_juego.Estructura;

import java.util.ArrayList;
import java.awt.Rectangle;

import src.Grafica.Observer;
import src.Juego.EntidadJuego;
import src.entidades_juego.Personaje.Jugador;
import src.entidades_juego.Personaje.Proyectil;
import src.entidades_juego.Personaje.Enemigo.Enemigo;
import src.entidades_juego.PowerUp.PowerUp;

public abstract class Estructura extends EntidadJuego{
    protected boolean solido;
    protected boolean destructible;

    public Estructura(float x, float y){
        this.posX = x;
        this.posY = y;
        this.activo = true;
        this.solido = true;
        this.destructible = false;
        this.obs = new ArrayList<>();
        this.sprites = new ArrayList<>();
        this.hitbox = new Rectangle((int)x, (int)y);
    }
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
