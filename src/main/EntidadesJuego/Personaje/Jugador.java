package EntidadesJuego.Personaje;

import CapaLogica.Direccion;
import CapaLogica.SoundManager;
import CapaLogica.Strategies.*;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.FabricaSprites;
import Fabricas.Sprite;
import Interfaces.EntidadJugador;
import Juego.EntidadJuego;
import Juego.EstadoJuego;
import CapaLogica.Estados.EstadoEntidad;
import Observers.*;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

//CLASE INCOMPLETA! TO DO
public class Jugador extends Personaje implements EntidadJugador  {
//ATRIBUTOS
    protected float posX;
    protected float posY;
    protected List<Sprite> sprites;
    protected Sprite spriteActual;
    protected Rectangle hitbox; 
    protected int vidas;
    protected int alto;
    protected int ancho;
    protected List<ObserverGrafico> observadoresGrafico; 
    protected boolean activo;
    protected FabricaSprites fabricasprites;
    protected int fuerza;
    protected int puntaje;
    protected Direccion direccionActual;
    protected EstadoEntidad estadoActual;
    
    protected static Jugador instancia;
    protected CaminarStrategy estrategiaCaminar;
    protected SaltarStrategy estrategiaSaltar;
    protected DispararStrategy estrategiaDisparar;
    protected CaerStrategy estrategiaCaer;
    protected List<ObserverMuerte> observadoresMuerte;
    protected boolean enSuelo;


    private Jugador(float[] posiciones) { //privado porque jugador es un singleton
        super(posiciones);

        if(instancia==null){
            inicializarAtributos();
        }
       
    }

//METODOS

    private void inicializarAtributos() {
        enSuelo = true;
        fabricasprites = FabricaSprites.getfabricasprites();
        this.vidas = 3;
        this.fuerza = 10;
        this.puntaje = 0;
        this.direccionActual = Direccion.DERECHA;
        this.estrategiaCaminar = new CaminarNormalStrategy(Direccion.DERECHA);
        this.estrategiaSaltar = new SaltarNormalStrategy();
        this.estrategiaDisparar = new DispararNormalStrategy();
        this.estrategiaCaer = new CaerNormalStrategy();
        estadoActual = EstadoEntidad.QUIETO;
        spriteActual = fabricasprites.crearJugador();
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        observadoresGrafico=new ArrayList<>();
    }

    public void setSpriteActual(Sprite sprite) {
        spriteActual = sprite;

    if (sprite != null && sprite.getIcon() != null) {
        this.ancho = sprite.getIcon().getIconWidth();
        this.alto = sprite.getIcon().getIconHeight();
        this.hitbox.setSize(ancho, alto);
    }
        notificarObserverGrafico();
    }

    public Sprite getSpriteActual() {
        return spriteActual;
    }

    public void spriteAutomatico(EstadoEntidad estado) {
        estadoActual = estado;
        Sprite nuevosprite = fabricasprites.roperoJugador(direccionActual, estadoActual);
        setSpriteActual(nuevosprite);
    }
    
    public Direccion getDireccionActual() {
        return direccionActual;
    }

    public void setDireccionActual(Direccion direccionActual) {
        this.direccionActual = direccionActual;
    }

    public Direccion getEstadoActual() {
        return direccionActual;
    }

    public void setEstadoActual(EstadoEntidad nuevoestado) {
        this.estadoActual = nuevoestado;
    }


    public void toggleEnSuelo() {
        enSuelo = !enSuelo; 
    }

    public boolean isEnSuelo() {
        return enSuelo;
    }

    public int getFuerza() {
        return fuerza;
    }

    public void setFuerza(int fuerza) {
        this.fuerza = fuerza;
    }

    public int getPuntaje() {
        return puntaje;
    }

    public void setPuntaje(int puntaje) {
        this.puntaje = puntaje;
    }

    public float getPosX() {
        return posX;
    }

    public void setPosX(float newPos) {
        posX = newPos;
        notificarObserverGrafico();
    }

    public float getPosY() {
        return posY;
    }

    public void setPosY(float newPos) {
        posY = newPos;
        notificarObserverGrafico();
    }

    public Rectangle getHitbox() {
      return super.getHitbox();
    }

    public static void resetInstancia() {
        Jugador.instancia =null;
    }
    // Método para obtener la instancia (Thread-safe)
    public static synchronized Jugador getInstance(float[] pos) {
        if(instancia == null) {
            instancia = new Jugador(pos);
        }
        return instancia;
    }
    
    // Sobrecarga sin parámetros (usa posición por defecto)
    public static synchronized Jugador getInstance() {
        if(instancia == null) {
            instancia = new Jugador(new float[]{0, 0});
        }
        return instancia;
    }

    public CaminarStrategy getEstrategiaCaminar() {
        return estrategiaCaminar;
    }

    public void setEstrategiaCaminar(CaminarStrategy estrategiaCaminar) {
        this.estrategiaCaminar = estrategiaCaminar;
    }

    public SaltarStrategy getEstrategiaSaltar() {
        return estrategiaSaltar;
    }

    public void setEstrategiaSaltar(SaltarStrategy estrategiaSaltar) {
        this.estrategiaSaltar = estrategiaSaltar;
    }

    public DispararStrategy getEstrategiaDisparar() {
        return estrategiaDisparar;
    }

    public void setEstrategiaDisparar(DispararStrategy estrategiaDisparar) {
        this.estrategiaDisparar = estrategiaDisparar;
    }

    public CaerStrategy getEstrategiaCaer() {
        return estrategiaCaer;
    }

    public void setEstrategiaCaer(CaerStrategy estrategiaCaer) {
        this.estrategiaCaer = estrategiaCaer;
    }

    public void agregarObserverMuerte(ObserverMuerte obsmuerte) {
        observadoresMuerte.add(obsmuerte);
    }

    public void eliminarObserverMuerte(ObserverMuerte obsmuerte) {
        observadoresMuerte.remove(obsmuerte);
    }



//Metodos

    public void quieto() {
        spriteAutomatico(EstadoEntidad.QUIETO);
    }

    public void caminar(Direccion direccion) {
        direccionActual = direccion;
        spriteAutomatico(EstadoEntidad.CAMINANDO);
        estrategiaCaminar.ejecutar(this, direccionActual);
        
    }

    public void saltar() {
        spriteAutomatico(EstadoEntidad.SALTANDO);
        estrategiaSaltar.ejecutar(this);
    }

    public void caer() {
       if(!enSuelo){ //cuando colisionmanager tenga thread, usar while para caer constantemente hasya colisionar
            estrategiaCaer.ejecutar(this);
            notificarObserverGrafico();
       }
        
    }

    public void disparar() {
        estrategiaDisparar.ejecutar(this);
        notificarObserverGrafico();
    }

    public void bailar(String codigo) {
        switch (codigo) {
            case "Emote1": {
                spriteAutomatico(EstadoEntidad.BAILANDO);
                SoundManager.playSound("jetset", "jetSetEmote.wav");
                System.out.println("sprite gif emote");

                new javax.swing.Timer(2000, e -> {
                    spriteAutomatico(EstadoEntidad.QUIETO);
                    ((javax.swing.Timer)e.getSource()).stop();
                    }).start();

                break;
            }

            case "Guiño": {
                spriteAutomatico(EstadoEntidad.GUIÑANDO);
                SoundManager.playSound("wink", "wink.wav");
                System.out.println("sprite gif guiño");

                new javax.swing.Timer(850, e -> {
                    spriteAutomatico(EstadoEntidad.QUIETO);
                    ((javax.swing.Timer)e.getSource()).stop();
                    }).start();
                    
                break;
            }
        
            default:
                break;
        }    
    }

    public void perderUnaVida() {
        vidas--;
        if(vidas==0) morir();
    }

    public void ganarUnaVida() { //hasta ahora solo Fruta invoca esto
        vidas++;
    }

    private void morir() {
        for(ObserverMuerte obsmuerte : observadoresMuerte) {
            obsmuerte.muereJugador(this);
        }
    }

    public void actualizar(float deltaTime) {   
        //System.out.println("Actualizar con deltatime, en clase: " + spriteActual.getRuta());
    }

    @Override
    public void moverJugador(float dx, float dy) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'moverJugador'");
    }

    /*@Override
    public void agregarObserver(Observer o) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'agregarObserver'");
    }

    @Override
    public void eliminarObserver(Observer o) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'eliminarObserver'");
    } */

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

    /*@Override
    public void notificarObserver() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'notificarObserver'");
    }

    @Override
    public void notificarObservers() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'notificarObserver'");
    }*/
    
    @Override
    public void aceptarImpacto(Proyectil proyectil) {
        proyectil.impactarJugador(this);
    }

    public void recogerPowerUp(PowerUp powerup) {
        powerup.visitarJugador(this);
    }

    public void aumentarPuntaje(int aumento) {
        puntaje += aumento;
    }
    
    public void aplicarPocionVerde() {
        //detener enemigos en pantalla ?
    }
    
    public void aplicarPocionRoja(int incrementoFuerza) {
        fuerza += incrementoFuerza;
    }
    
    public void aplicarPocionAzul(float incrementoVelocidad) {
        velocidadMovimiento += incrementoVelocidad;
        //TODO falta modelar que pasado un tiempo, se deshaga el efecto
        //quiza para eso, cada pocion deberia mandar por parametro su tiempoEfecto
    }
    
    @Override
    public void colisionarCon(EntidadJuego e) {
        e.colisionarCon(this);
    }
    
    public void colisionarCon(Enemigo e) {
        perderUnaVida();
    }
    public void colisionarCon(PowerUp p) {
        recogerPowerUp(p);
    }
    public void colisionarCon(Plataforma p) {
        p.aplicarEfecto(this);
        
    }
    
    public void colisionarCon(Proyectil p) {
        aceptarImpacto(p);
    }
    public void colisionarCon(Pared p){
        posX=p.getPosX()-ancho; 
    }
    

    @Override
    public void actualizar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizar'");
    }

    

    
}