package Juego;

import CapaDatos.MapeoPosiciones;
import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.FabricaEntidades;
import Fabricas.FabricaSprites;
import Fabricas.Sprite;
import Observers.*;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

public abstract class EntidadJuego {
    protected float posX;
    protected float posY;
    protected List<Sprite> sprites;
    protected Sprite spriteActual;
    protected Rectangle hitbox; 
    protected int alto;
    protected int ancho;
    protected List<ObserverGrafico> observadoresGrafico; 
    protected List<ObserverMovimiento> observadoresMovimiento;
    protected boolean activo;
    protected FabricaSprites fabricasprites;
    protected Direccion direccionActual;
    protected ClaveSkinEntidad claveSkinActual;
    protected MapeoPosiciones mapeoPosiciones;
    protected boolean visible;
    protected boolean enSuelo;

    public EntidadJuego(float[] posiciones) {
        this.posX = posiciones[0];
        this.posY = posiciones[1];
       
        this.claveSkinActual = ClaveSkinEntidad.QUIETO;
        enSuelo = true;
        
        observadoresGrafico = new ArrayList<ObserverGrafico>();
        observadoresMovimiento = new ArrayList<ObserverMovimiento>();
        fabricasprites = FabricaSprites.getfabricasprites();
        visible=true;
        activo=true;
        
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
            actualizarHitbox();
        }

        notificarObserverGrafico();
    }

    public void setEnSuelo(boolean valor) {
        enSuelo = valor;
        System.out.println("enSuelo cambiado (" + enSuelo + ")");
    }

    public boolean isEnSuelo() {
        return enSuelo;
    }

    public ClaveSkinEntidad getEstadoEntidadActual() {
        return claveSkinActual;
    }

    public Direccion getDireccionActual(){
        return direccionActual;
    }
    public void setDireccionActual(Direccion dir){
        direccionActual=dir;
    }

    public abstract void spriteAutomatico(ClaveSkinEntidad estado);
    public FabricaSprites getFabricaSprites(){
        return fabricasprites;
    }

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
        if(hitbox!=null) {
        if(spriteActual!=null) {
            ancho = spriteActual.getWidth();
            alto = spriteActual.getHeight();
        }
        if (hitbox == null) {
            hitbox = new Rectangle((int) getPosX(), (int) getPosY(), ancho, alto);
            } else {
                hitbox.setLocation((int) getPosX(), (int) getPosY());
                hitbox.setSize(ancho, alto);
            }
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
    public boolean isVisible() {
        return visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
        notificarObserverGrafico(); // para que la GUI actualice el sprite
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

    public void agregarObserverMovimiento(ObserverMovimiento o) {
        observadoresMovimiento.add(o);
    }

    
    public void eliminarObserverMovimiento(ObserverMovimiento o) {
        observadoresMovimiento.remove(o);
    }

    
    public void notificarObserverMovimiento() {
        actualizarHitbox();
        for (ObserverMovimiento o : observadoresMovimiento) {
        o.actualizar(this);
        }
    }

    

    

    public void colisionarCon(EntidadJuego e) {
        System.out.println("colisionarcon entidad ejecutado");
        e.colisionarCon(this);
    } // general, por defecto no hace nada

    public abstract void colisionarCon(Enemigo enemigo);

    public abstract void colisionarCon(Proyectil proyectil);

    public abstract void colisionarCon(BolaDeNieve boladenieve);

    public abstract void colisionarCon(PowerUp powerup);

    public abstract void colisionarCon(Plataforma plataforma);

    public abstract void colisionarCon(Pared pared);

    public abstract void colisionarCon(Jugador jugador);

    public abstract void noHayColisiones();
    public void actualizar(){}

    public EntidadJuego getDuenio() {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'getDuenio'");
    }

    public ClaveSkinEntidad getClaveSkinActual() {
        return claveSkinActual;
    }

    public void setClaveSkinActual(ClaveSkinEntidad claveSkinActual) {
        this.claveSkinActual = claveSkinActual;
    }
}
