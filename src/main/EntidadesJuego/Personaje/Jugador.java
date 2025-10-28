package EntidadesJuego.Personaje;

import CapaLogica.Direccion;
import CapaLogica.Estados.EstadoEntidad;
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
import Observers.*;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

import CapaDatos.MapeoPosiciones;

//CLASE INCOMPLETA! TO DO
public class Jugador extends Personaje implements EntidadJugador  {
//ATRIBUTOS
    protected int fuerza;
    protected int puntaje;
    protected Direccion direccionActual;
    protected EstadoEntidad estadoActual;
    protected boolean chocarPared;
    
    protected static Jugador instancia;
    protected CaminarStrategy estrategiaCaminar;
    protected SaltarStrategy estrategiaSaltar;
    protected DispararStrategy estrategiaDisparar;
    protected CaerStrategy estrategiaCaer;
    protected List<ObserverMuerte> observadoresMuerte;
    

    private Jugador(float[] posiciones) { //privado porque jugador es un singleton
        super(posiciones);

        if(instancia==null){
            inicializarAtributos();
        }
       
    }

//METODOS

    private void inicializarAtributos() {
        enSuelo = true;
        chocarPared = false;
        fabricasprites = FabricaSprites.getfabricasprites();
        this.vidas = 3;
        this.fuerza = 10;
        this.puntaje = 0;
        this.estrategiaCaminar = new CaminarNormalStrategy(Direccion.DERECHA);
        this.estrategiaSaltar = new SaltarNormalStrategy();
        this.estrategiaDisparar = new DispararNormalStrategy();
        this.estrategiaCaer = new CaerNormalStrategy();
        spriteActual = fabricasprites.crearJugador();
        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        posX-=ancho/2;
        posY-=alto/2;
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        observadoresGrafico=new ArrayList<>();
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


    public void setEnSuelo(boolean valor) {
        enSuelo = valor; 
    }

    public boolean isEnSuelo() {
        return enSuelo;
    }

    public boolean isChocandoPared() {
        return chocarPared;
    }

    public void setChocandoPared(boolean valor) {
        chocarPared = valor; 
    }

    public int getFuerza() {
        return fuerza;
    }

    public void setFuerza(int fuerza) {
        this.fuerza = fuerza;
    }

    public void setPuntaje(int puntaje) {
        this.puntaje = puntaje;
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
        actualizarHitbox();
        checkColision();
        if(!isChocandoPared()) {estrategiaCaminar.ejecutar(this, direccionActual);}
    }

    public void saltar() {
        spriteAutomatico(EstadoEntidad.SALTANDO);
        actualizarHitbox();
        checkColision();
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
                System.out.println("wink wink");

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
    public void moverJugador(float dx, float dy, MapeoPosiciones mapa) {
    float nuevaX = posX + dx;
    float nuevaY = posY + dy;

    if (!mapa.hayColision(this, nuevaX, nuevaY)) {
        // actualizar grilla
        mapa.eliminarEntidad(this);
        posX = nuevaX;
        posY = nuevaY;
        actualizarHitbox();
        mapa.agregarEntidad(this);
    } else {
        // detener o reaccionar
        System.out.println("Colisión detectada con otra entidad");
    }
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

    public void colisionarCon(Jugador j) {}
    
    public void colisionarCon(Enemigo e) {
        e.impactarJugador(this);
    }
    public void colisionarCon(PowerUp p) {
        recogerPowerUp(p);
    }
    public void colisionarCon(Pared p){
        setChocandoPared(true);
    }
    public void colisionarCon(Plataforma p) {
        setEnSuelo(true);
        p.aplicarEfecto(this);
        
    }
    public void colisionarCon(Proyectil p) {
        aceptarImpacto(p);
    }

    public void noHayColisiones() {
        enSuelo = false;
        chocarPared = false;
        caer();
    }

    @Override
    public void actualizar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizar'");
    }

    @Override
    public int getPuntaje() {
       return puntaje;
    }

    public void spriteAutomatico(EstadoEntidad estado) {
        estadoActual = estado;
        Sprite nuevosprite = fabricasprites.roperoJugador(direccionActual, estadoActual);
        setSpriteActual(nuevosprite);
    }
    

    
}