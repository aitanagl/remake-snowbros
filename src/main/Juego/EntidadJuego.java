package Juego;

import CapaLogica.Direccion;
import CapaLogica.Estados.EstadoEntidad;
import EntidadesJuego.Estructura.*;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.FabricaSprites;
import Fabricas.Sprite;
import Interfaces.EntidadLogica;
import Observers.ObserverGrafico;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

import CapaDatos.MapeoPosiciones;

public abstract class EntidadJuego implements EntidadLogica {
    protected float posX;
    protected float posY;
    protected List<Sprite> sprites;
    protected Sprite spriteActual;
    protected Rectangle hitbox; 
    protected int alto;
    protected int ancho;
    protected List<ObserverGrafico> observadoresGrafico; 
    protected boolean activo;
    protected FabricaSprites fabricasprites;
    protected Direccion direccionActual;
    protected EstadoEntidad estadoActual;
    protected MapeoPosiciones mapeoPosiciones;

    public EntidadJuego(float[] posiciones) {
        this.posX = posiciones[0];
        this.posY = posiciones[1];
        this.direccionActual = Direccion.DERECHA;
        this.estadoActual = EstadoEntidad.QUIETO;
        
        observadoresGrafico = new ArrayList<ObserverGrafico>();
        fabricasprites = FabricaSprites.getfabricasprites();
        
    }
    
    public float getPosX() {
        return posX;
    }
    public void setPosX(float posX) {
    this.posX = posX;
    if (hitbox != null) 
        hitbox.setLocation((int) posX, (int) posY);
    }


    public float getPosY() {
        return posY;
    }
    public void setPosY(float posY) {
    this.posY = posY;
    if (hitbox != null) 
        hitbox.setLocation((int) posX, (int) posY);
    }


    public List<Sprite> getSprites() {
        return sprites;
    }
    public void setSprites(List<Sprite> sprites) {
        this.sprites = sprites;
    }

    public Sprite getSpriteActual() {
        return spriteActual;
    }
    public void setSpriteActual(Sprite sprite) {
         this.spriteActual = sprite;

        if (sprite != null && sprite.getIcon() != null) {
            this.ancho = sprite.getWidth();
            this.alto = sprite.getHeight();
            this.hitbox.setSize(ancho, alto);
        }

        notificarObserverGrafico();
    }

    public abstract void spriteAutomatico(EstadoEntidad estado);

    public Rectangle getBounds() {
    return new Rectangle((int) posX, (int) posY, ancho, alto);
    }

    public Rectangle getHitbox() {
        return hitbox;
    }
    public void setHitbox(Rectangle hitbox) {
        this.hitbox = hitbox;
    }
    public void actualizarHitbox() {
    if (hitbox == null) {
        hitbox = new Rectangle((int) posX, (int) posY, ancho, alto);
        } else {
            hitbox.setLocation((int) posX, (int) posY);
            hitbox.setSize(ancho, alto);
        }
    }

    public void setMapeoPosiciones(MapeoPosiciones mapeo) {
        mapeoPosiciones = mapeo;
    }

    public List<ObserverGrafico> getObs() {
        return observadoresGrafico;
    }
    public void setObs(List<ObserverGrafico> obs) {
        this.observadoresGrafico = obs;
    }

    public boolean isActivo() {
        return activo;
    }
    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public float getAncho(){
        return ancho;
    }

    public float getAlto(){
        return alto;
    }
    
    //abstractos

    /*public abstract void notificarObservers();
    public abstract void agregarObserver(Observer obs);
    */
    
    public void agregarObserverGrafico(ObserverGrafico o) {
        observadoresGrafico.add(o);
    }

    
    public void eliminarObserverGrafico(ObserverGrafico o) {
        observadoresGrafico.remove(o);
    }

    
    public void notificarObserverGrafico() {
        for (ObserverGrafico o : observadoresGrafico) {
        o.actualizar();
        }
    }

    public void checkColision() {
        actualizarHitbox();
        List<EntidadJuego> entidadesCercanas = mapeoPosiciones.obtenerEntidadesEnArea(posX, posY+1, spriteActual.getWidth(), spriteActual.getHeight()+1);
        
        if(!entidadesCercanas.isEmpty()) {
            for(EntidadJuego ent : entidadesCercanas) {
                if(ent!=this) {
                    if(hitbox.intersects(ent.getHitbox())) {
                        System.out.println("colisione!");
                        ent.colisionarCon(this);
                    }
                }
            }
        }
        else {
            noHayColisiones();
        }
    }

    public abstract void noHayColisiones();

    public void colisionarCon(EntidadJuego e) {} // general, por defecto no hace nada
    public abstract void colisionarCon(Jugador j);
    public abstract void colisionarCon(Plataforma p);
    public abstract void colisionarCon(Pared p);
    public abstract void colisionarCon(Enemigo e);
    public abstract void colisionarCon(PowerUp e);
    public abstract void colisionarCon(Proyectil e);

   
}
