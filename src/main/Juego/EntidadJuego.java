package Juego;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

import CapaDatos.MapeoPosiciones;
import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Escalera;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Jefe.Jefe;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.FabricaEntidades;
import Fabricas.FabricaSprites;
import Fabricas.FabricaSpritesManager;
import Fabricas.Sprite;
import Juego.Nivel.DisparoListener;
import Observers.ObserverGrafico;
import Observers.ObserverMovimiento;

public abstract class EntidadJuego {
    protected float posX;
    protected float posY;
    protected List<Sprite> sprites;
    protected Sprite spriteActual;
    protected float opacidadSilueta;
    protected Rectangle hitbox; 
    protected int alto;
    protected int ancho;
    protected List<ObserverGrafico> observadoresGrafico; 
    protected List<ObserverMovimiento> observadoresMovimiento;
    protected boolean activo;
    protected boolean saltando;
    protected FabricaSprites fabricasprites;
    protected Direccion direccionActual;
    protected ClaveSkinEntidad claveSkinActual;
    protected MapeoPosiciones mapeoPosiciones;
    protected Direccion chocandoConPlataforma;
    protected boolean enSuelo;
    protected boolean relevanteEnPasajeDeNivel;
    protected boolean entidadEnemigo;
    protected boolean esPlataforma;

    public EntidadJuego(float[] posiciones) {
        this.posX = posiciones[0];
        this.posY = posiciones[1];
        
        saltando = false;
        chocandoConPlataforma = null;
       
        this.claveSkinActual = ClaveSkinEntidad.QUIETO;
        
        observadoresGrafico = new ArrayList<ObserverGrafico>();
        observadoresMovimiento = new ArrayList<ObserverMovimiento>();
        activo=true;
        entidadEnemigo = false;
        setOpacidadSilueta(1f);
        setActivo(true);
        relevanteEnPasajeDeNivel=false; //false por defecto
        fabricasprites = FabricaSpritesManager.getfabricasprites();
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

    public ClaveSkinEntidad getEstadoEntidadActual() {
        return claveSkinActual;
    }

    public float getOpacidadSilueta(){
        return opacidadSilueta;
    }
    public void setOpacidadSilueta(float opacidad){
        opacidadSilueta = opacidad;
        notificarObserverGrafico();
    }

    public Direccion getDireccionActual(){
        return direccionActual;
    }
    public void setDireccionActual(Direccion dir){
        direccionActual=dir;
    }

    public boolean isEnSuelo() {
        return enSuelo;
    }

    public void setEnSuelo(boolean valor) {
        enSuelo = valor;
    }

    public boolean isSaltando() {
        return saltando;
    }

    public void setSaltando(boolean valor) {
        saltando = valor;
    }

    public Direccion isChocandoConPlataforma() {
        return chocandoConPlataforma;
    }

    public void setChocandoConPlataforma(Direccion valor) {
        chocandoConPlataforma = valor;
    }

    public boolean isEntidadEnemigo() {
        return entidadEnemigo;
    }

    public boolean isPlataforma() {
        return esPlataforma;
    }
    
    public void setEntidadEnemigo(boolean valor) {
        entidadEnemigo = valor;
    }

    public abstract void spriteAutomatico(ClaveSkinEntidad estado);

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

    public float getAncho(){
        return ancho;
    }

    public float getAlto(){
        return alto;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean visible) {
        this.activo = visible;
        notificarObserverGrafico(); // para que la GUI actualice el sprite
    }
    
    //abstractos

    /*public abstract void notificarObservers();
    public abstract void agregarObserver(Observer obs);
    */
    
    public void agregarObserverGrafico(ObserverGrafico o) {
        observadoresGrafico.add(o);
    }

    
   public void eliminarObserverGrafico(ObserverGrafico observador) {
        if (observadoresGrafico != null) {
            synchronized (observadoresGrafico) {
                observadoresGrafico.remove(observador);
            }
        }
    }

    public List<ObserverGrafico> getObservadoresGrafico() {
        if (observadoresGrafico == null) {
            return null;
        }
        synchronized (observadoresGrafico) {
            // Devolver una copia para evitar modificación concurrente
            return new ArrayList<>(observadoresGrafico);
        }
    }
    
    public void notificarObserverGrafico() {
        for (ObserverGrafico o : new ArrayList<>(observadoresGrafico)) {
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
        for (ObserverMovimiento o : observadoresMovimiento) {
            o.actualizar(this);
        }
    }

    public abstract void colisionarCon(EntidadJuego e);

    public abstract void colisionarCon(Enemigo enemigo);

    public abstract void colisionarCon(Jefe j);

    public abstract void colisionarCon(Proyectil proyectil);

    public abstract void colisionarCon(BolaDeNieve boladenieve);

    public abstract void colisionarCon(PowerUp powerup);

    public abstract void colisionarCon(Escalera escalera);

    public abstract void colisionarCon(Plataforma plataforma);

    public abstract void colisionarCon(Pared pared);

    public abstract void colisionarCon(Jugador jugador);

    public abstract void noHayColisiones();
    
    public void actualizar() {}
    

    public void setObservadoresGrafico(List<ObserverGrafico> observadoresGrafico) {
        this.observadoresGrafico = observadoresGrafico;
    }

    public boolean isRelevanteEnPasajeDeNivel() {
        return relevanteEnPasajeDeNivel;
    }

    public void setRelevanteEnPasajeDeNivel(boolean relevanteEnPasajeDeNivel) {
        this.relevanteEnPasajeDeNivel = relevanteEnPasajeDeNivel;
    }
    public void setDisparoListener(DisparoListener d){} //lo definen los enemigos que disparan
    public boolean isSolido(){
        return false;
    }
    

    
    public void chequearEnSuelo(Plataforma p) {
        float jugadorX = getPosX();
        float jugadorY = getPosY();
        float jugadorAncho = getAncho();
        float jugadorAlto = getAlto();

        float plataformaX = p.getPosX();
        float plataformaY = p.getPosY();
        float plataformaAncho = p.getAncho();

        float tolerancia = 5f; // margen para aterrizar

        boolean sobreHorizontal = (jugadorX + jugadorAncho > plataformaX) && (jugadorX < plataformaX + plataformaAncho);
        boolean sobreVertical = (jugadorY + jugadorAlto >= plataformaY - tolerancia) && (jugadorY + jugadorAlto <= plataformaY + tolerancia);

        setEnSuelo(sobreHorizontal && sobreVertical);

        // Solo ajustar la posición si NO está saltando ni trepando
        if(isEnSuelo() && !isSaltando()) {
            setPosY(plataformaY - jugadorAlto);
        }
    }

    public void chequearChocandoConPlataforma(Plataforma p) {
        float jugadorX = getPosX();
        float jugadorY = getPosY();
        float jugadorAncho = getAncho();
        float jugadorAlto = getAlto();

        float limiteIzqPlataforma = p.getLimiteRealIzquierda();
        float limiteDerPlataforma = p.getLimiteRealDerecha();
        float plataformaY = p.getPosY();
        float plataformaAlto = p.getAlto();

        // Comprobamos que estén más o menos a la misma altura (solapamiento vertical)
        boolean intersectanVerticalmente =
            (jugadorY < plataformaY + plataformaAlto) &&
            (jugadorY + jugadorAlto > plataformaY);

        if (intersectanVerticalmente) {
            float margen = 6f;

            // Choca lado izquierdo de plataforma → bloquea derecha
            if (jugadorX + jugadorAncho >= limiteIzqPlataforma &&
                jugadorX + jugadorAncho <= limiteIzqPlataforma + margen)
            {
                setChocandoConPlataforma(Direccion.DERECHA);
            }

            // Choca lado derecho de plataforma → bloquea izquierda
            else if (jugadorX <= limiteDerPlataforma &&
                    jugadorX >= limiteDerPlataforma - margen)
            {
                setChocandoConPlataforma(Direccion.IZQUIERDA);
            }

            else setChocandoConPlataforma(null);

        } else {
            setChocandoConPlataforma(null);
        }

    }
}
