package EntidadesJuego.Estructura;

import java.util.ArrayList;
import java.util.List;
import java.awt.Rectangle;


import Juego.EntidadJuego;
import Observers.Observer;
import Observers.ObserverGrafico;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;

public abstract class Estructura extends EntidadJuego {
    protected boolean solido;
    protected boolean destructible;
    protected float x,y;
    
    protected List<ObserverGrafico> observadoresGrafico;

    public Estructura(float[] posiciones) {
        super(posiciones);
        inicializarAtributos();
    }

//Getters y setters

    private void inicializarAtributos() {
        this.activo = true;
        this.solido = true;
        this.destructible = false;
        this.obs = new ArrayList<>();
        this.sprites = new ArrayList<>();
        this.hitbox = new Rectangle((int)x, (int)y);
        
        observadoresGrafico = new ArrayList<>();
        observadoresGrafico.add(new ObserverGrafico(this));
    }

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

    @Override
    public void agregarObserverGrafico(ObserverGrafico o) {
        observadoresGrafico.add(o);
    }

    @Override
    public void eliminarObserverGrafico(ObserverGrafico o) {
        observadoresGrafico.remove(o);
    }

    @Override
    public void notificarObserverGrafico() {
        for (ObserverGrafico o : observadoresGrafico) {
        o.actualizar();
        }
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
