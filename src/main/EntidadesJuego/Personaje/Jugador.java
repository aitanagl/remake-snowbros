package EntidadesJuego.Personaje;

import CapaLogica.Direccion;
import CapaLogica.Estados.EstadoEntidad;
import CapaLogica.SoundManager;
import CapaLogica.Strategies.*;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.FabricaSprites;
import Fabricas.Sprite;
import Juego.EntidadJuego;
import Juego.Nivel.DisparoListener;
import Observers.*;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

//CLASE INCOMPLETA! TO DO
public class Jugador extends Personaje {
//ATRIBUTOS
    protected int fuerza;
    protected int puntaje;
    protected EstadoEntidad estadoActual;
    protected boolean puedeMoverse;
    protected boolean chocarPared;
    protected boolean invulnerable;
    protected boolean dispare;
    
    protected static Jugador instancia;
    protected CaminarStrategy estrategiaCaminar;
    protected SaltarStrategy estrategiaSaltar;
    protected DispararStrategy estrategiaDisparar;
    protected CaerStrategy estrategiaCaer;
    protected List<ObserverMuerte> observadoresMuerte;
    protected List<ObserverEstadoJugador> observadoresEstado;
    protected DisparoListener disparoListener;

    private Jugador(float[] posiciones) { //privado porque jugador es un singleton
        super(posiciones);
        inicializarAtributos();
    }
    

//METODOS

    private void inicializarAtributos() {
        puedeMoverse = true;
        enSuelo = true;
        chocarPared = false;
        invulnerable = false;
        dispare = false;
        fabricasprites = FabricaSprites.getfabricasprites();
        this.vidas = 3;
        this.fuerza = 10;
        this.puntaje = 0;
        this.direccionActual=Direccion.DERECHA;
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
        observadoresEstado = new ArrayList<>();
        observadoresMuerte = new ArrayList<>();
    }


    public void setDisparoListener(DisparoListener lis){
        disparoListener=lis;
    }
    public Direccion getEstadoActual() {
        return direccionActual;
    }

    public void setEstadoActual(EstadoEntidad nuevoestado) {
        this.estadoActual = nuevoestado;
    }


    public void setEnSuelo(boolean valor) {
        enSuelo = valor;
        System.out.println("enSuelo cambiado (" + enSuelo + ")");
    }

    public boolean isEnSuelo() {
        return enSuelo;
    }

    public boolean isChocandoPared() {
        return chocarPared;
    }

    public boolean puedeMoverse() {
        return puedeMoverse;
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

    public boolean getDispare() {
        return dispare;
    }

    public void setDispare(boolean valor) {
        dispare = valor;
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

    public void agregarObserverEstado(ObserverEstadoJugador obs) {
        if (obs != null && !observadoresEstado.contains(obs)) {
        observadoresEstado.add(obs);
        System.out.println("DEBUG: Observer agregado -> " + obs.getClass().getSimpleName());
    } else {
        System.out.println("DEBUG: NO se agregó observer (ya estaba o era null)");
    }
    }

    public void eliminarObserverEstado(ObserverEstadoJugador obs) {
        observadoresEstado.remove(obs);
    }

    private void notificarCambioPuntaje() {
        for(ObserverEstadoJugador obs : observadoresEstado) {
            obs.actualizarPuntaje(puntaje);
        }
    }

    private void notificarCambioVidas() {
        System.out.println("DEBUG: Notificando cambio de vidas...");
        for(ObserverEstadoJugador obs : observadoresEstado) {
            System.out.println("DEBUG: Notificando a: " + obs.getClass().getSimpleName());
            obs.actualizarVidas(vidas);
        }
    }

//Metodos

    public void quieto() {
        spriteAutomatico(EstadoEntidad.QUIETO);
    }

    public void caminar(Direccion direccion) {
        direccionActual = direccion;
        spriteAutomatico(EstadoEntidad.CAMINANDO);
        notificarObserverMovimiento();
        if(!isChocandoPared()) {estrategiaCaminar.ejecutar(this, direccionActual);}
    }

    public void saltar() {
        spriteAutomatico(EstadoEntidad.SALTANDO);
        estrategiaSaltar.ejecutar(this);
    }

    public void caer() {
        estadoActual = EstadoEntidad.CAYENDO;
        spriteAutomatico(estadoActual);
        estrategiaCaer.ejecutar(this);
            /*while(!isEnSuelo()) {
                notificarObserverMovimiento();
                System.out.println("quiero caer");
                //float posYactual = getPosY();
                this.estadoActual = EstadoEntidad.CAYENDO;
                spriteAutomatico(estadoActual);
                setPosX(getPosY() + 2);
            }*/
       }

    public void disparar() {
        setDispare(true);
        System.out.println("DEBUG: Método disparar() ejecutado");
        System.out.println("DEBUG: disparoListener es null? " + (disparoListener == null));
        
        // Calcular posición inicial del proyectil frente al jugador
        float offsetX = (direccionActual == Direccion.DERECHA) ? ancho : -32; // 32 es el ancho aproximado del proyectil
        float offsetY = alto / 2; // Centrar verticalmente
        
        float[] posProyectil = {this.posX + offsetX, this.posY + offsetY};
        
        System.out.println("DEBUG: Creando proyectil en (" + posProyectil[0] + ", " + posProyectil[1] + ")");
        
        BolaDeNieve proyectil = new BolaDeNieve(posProyectil, direccionActual);
        
        if(disparoListener != null) {
            System.out.println("DEBUG: Notificando creación de proyectil");
            disparoListener.onDisparoCreado(proyectil);
        } else {
            System.err.println("ERROR: DisparoListener no configurado!");
        }
        
        // Asegurar que el jugador vuelve a estado normal después de disparar
        if (estadoActual != EstadoEntidad.SALTANDO && estadoActual != EstadoEntidad.CAYENDO) {
            spriteAutomatico(EstadoEntidad.QUIETO);
        }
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
        if(!invulnerable) {
            System.out.println("DEBUG: ===== PERDIENDO VIDA =====");
            System.out.println("DEBUG: Vidas ANTES: " + vidas);
            puedeMoverse = false;
            invulnerable = true;;
            spriteAutomatico(EstadoEntidad.MURIENDO);
            if(vidas>0) {
                vidas--;
                //spriteAutomatico(EstadoEntidad.MURIENDO) //temporal por un null pointer en sprite muriendo
                if(observadoresEstado != null) {
                    notificarCambioVidas();
                }
            // Activar invulnerabilidad temporal
            System.out.println("antes del timer");
                new javax.swing.Timer(2000, e -> {
                    System.out.println("adentro del timer");
                    invulnerable = false;
                    if (vidas == 0) {
                            morir();
                        }
                        else {
                            respawnear();
                        }
                    System.out.println("DEBUG: Jugador vuelve a ser vulnerable");
                    ((javax.swing.Timer) e.getSource()).stop();
                }).start();

            //new javax.swing.Timer(1000, e -> {
                        
                        //((javax.swing.Timer)e.getSource()).stop();
                        //}).start();
            }
            

            System.out.println("DEBUG: Vidas DESPUÉS: " + vidas);
        }
    }
    public void ganarUnaVida() {
        notificarCambioVidas();  //hasta ahora solo Fruta invoca esto
        vidas++;
    }

    private void morir() {
        System.out.println("MORI!");
        for(ObserverMuerte obsmuerte : observadoresMuerte) {
            obsmuerte.muereJugador(this);
        }
    }

    public void actualizar(float deltaTime) {   
        //System.out.println("Actualizar con deltatime, en clase: " + spriteActual.getRuta());
    }

    /*@Override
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
        //quiza para eso, cada pocion deberia mandar por parametro su tiempoEfecto
    }

    public void colisionarCon(EntidadJuego e) {
        e.colisionarCon(this);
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
        float multiplicadorDireccion = (getDireccionActual() == Direccion.IZQUIERDA) ? -1 : 1;
        setPosX(posX - (multiplicadorDireccion));
    }
    public void colisionarCon(Plataforma p) {
        System.out.println("jugador: colisionarcon plataforma ejecutado");
        setEnSuelo(true);
        p.aplicarEfecto(this);
        
    }
    public void colisionarCon(Proyectil p) {
        aceptarImpacto(p);
    }

    public void noHayColisiones() {
        chocarPared = false;
        System.out.println("estoy cayendoo");
        if(estadoActual == EstadoEntidad.CAYENDO) {
            caer();
        }
    }

    @Override
    public void actualizar() {
       
    }

    
    public int getPuntaje() {
       return puntaje;
    }

    public void spriteAutomatico(EstadoEntidad estado) {
        estadoActual = estado;
        Sprite nuevosprite = fabricasprites.roperoJugador(direccionActual, estadoActual);
        setSpriteActual(nuevosprite);
    }


    public void respawnear() {
        new javax.swing.Timer(2000, e -> {
                    //((javax.swing.Timer)e.getSource()).stop();
                                
                    posX = 70; //posición de respawn predeterminada en X
                    posY = 480; //posición de respawn predeterminada en Y
                    spriteAutomatico(EstadoEntidad.QUIETO);
                    notificarObserverMovimiento();
                    System.out.println("DEBUG: Jugador respawneado a (" + posX + ", " + posY + ")");
                    puedeMoverse = true;
                    }).start();
    }
    

    
}