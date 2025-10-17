import java.util.List;
import java.util.Observer;
import java.awt.Rectangle;
public abstract class EntidadJuego implements EntidadLogica {
    protected float posX;
    protected float posY;
    protected List<Sprites> sprites;
    protected Rectangle hitbox; 
    protected List<Observer> obs; 
    protected boolean activo;
    
    
    public float getPosX() {
        return posX;
    }
    public void setPosX(float posX) {
        this.posX = posX;
    }

    public float getPosY() {
        return posY;
    }
    public void setPosY(float posY) {
        this.posY = posY;
    }

    public List<Sprites> getSprites() {
        return sprites;
    }
    public void setSprites(List<Sprites> sprites) {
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

    public abstract void colisionarCon(Jugador j);
    public abstract void colisionarCon(Enemigo e);
    public abstract void colisionarCon(PowerUp p);
    public abstract void colisionarCon(Plataforma p);
    public abstract void colisionarCon(Obstaculo o);
    public abstract void colisionarCon(Proyectil p);
}
