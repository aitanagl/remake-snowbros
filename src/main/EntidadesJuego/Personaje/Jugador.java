package EntidadesJuego.Personaje;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import CapaLogica.Estados.Jugador.EstadoJugador;
import CapaLogica.Estados.Jugador.EstadoNormalJugador;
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
import Observers.Observer;
import Observers.ObserverEstadoJugador;
import Observers.ObserverMuerte;

//CLASE INCOMPLETA! TO DO
public class Jugador extends Personaje {
//ATRIBUTOS
    protected int fuerza;
    protected int puntaje;
    protected ClaveSkinEntidad claveSkinActual;
    protected EstadoJugador estadoJugador;
    protected boolean invulnerable;
    
    protected static Jugador instancia;
    
    protected List<ObserverMuerte> observadoresMuerte;
    protected List<ObserverEstadoJugador> observadoresEstado;
    protected DisparoListener disparoListener;
    protected boolean disparando;


    private Jugador(float[] posiciones) { //privado porque jugador es un singleton
        super(posiciones);
        inicializarAtributos();
        estadoJugador.setJugador(this);
    }
    

//METODOS

    private void inicializarAtributos() {
        estadoJugador=new EstadoNormalJugador();
        fabricasprites = FabricaSprites.getfabricasprites();
        this.vidas = 3;
        this.fuerza = 10;
        this.puntaje = 0;
        this.direccionActual=Direccion.DERECHA;
        this.invulnerable = false;
        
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

    public List<ObserverEstadoJugador> getObserverEstadoJugador(){
        return observadoresEstado;
    }
    public void setDisparoListener(DisparoListener lis){
        disparoListener=lis;
    }
    public ClaveSkinEntidad getClaveSkinActual() {
        return claveSkinActual;
    }

    public void setEstadoActual(ClaveSkinEntidad nuevoestado) {
        this.claveSkinActual = nuevoestado;
    }
    public void cambiarEstadoJugador(EstadoJugador estado){
         if (estadoJugador != null)
            estadoJugador.salir();   // Limpia efectos del estado anterior
        estadoJugador = estado;
        estado.setJugador(this);
        estadoJugador.entrar();      // Activa el nuevo estado
    }
    public EstadoJugador getEstadoJugador(){
        return estadoJugador;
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

    public boolean isDisparando() {
        return disparando;
    }

    public void setDisparando(boolean valor) {
        disparando = valor;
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

    public boolean isInvulnerable(){
        return invulnerable;
    }

    public void setInvulnerable(boolean inv){
        this.invulnerable = inv;
    }
    
    // Sobrecarga sin parámetros (usa posición por defecto)
    public static synchronized Jugador getInstance() {
        if(instancia == null) {
            instancia = new Jugador(new float[]{0, 0});
        }
        return instancia;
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

    public void notificarCambioVidas() {
        for(ObserverEstadoJugador obs : observadoresEstado) {
            obs.actualizarVidas(vidas);
        }
    }
    public void notificarMuerte(){
        for(Observer obs: observadoresMuerte){
            obs.actualizar();
        }
    }

//Metodos
    public void caminar(Direccion direccion) {
        estadoJugador.caminar(direccion);
    }

    public void saltar() {
        estadoJugador.saltar();
    }

    public void disparar() {
        if(!disparando) { //esto es para que no pueda spamear bolas de nieve solo teniendo presionada la tecla
            setDisparando(true);
            estadoJugador.disparar(disparoListener);
        }
    }

    public void bailar(String codigo) {
        estadoJugador.bailar(codigo);
    }

    public void perderUnaVida() {
        estadoJugador.recibirDaño();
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

    
    //visitors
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
    }

    public void recogerPowerUp(int puntosDelPowerUp) {
        this.puntaje += puntosDelPowerUp;
        System.out.println("POWER-UP RECOGIDO! +" + puntosDelPowerUp + " puntos. Total: " + this.puntaje);
        notificarCambioPuntaje(); // ✅ NOTIFICA AL HUD
    }

    public void colisionarCon(EntidadJuego e) {
        e.colisionarCon(this);
    }

    public void colisionarCon(Jugador j) {}
    
    public void colisionarCon(Enemigo e) {
        estadoJugador.colisionarCon(e);
    }
    public void colisionarCon(PowerUp p) {
        estadoJugador.colisionarCon(p);
    }
    public void colisionarCon(Pared p){
        estadoJugador.colisionarCon(p);
    }
    public void colisionarCon(Plataforma p) {
        estadoJugador.colisionarCon(p);
        
    }
    public void colisionarCon(Proyectil p) {
        estadoJugador.colisionarCon(p);
    }

    public void colisionarCon(BolaDeNieve boladenieve) {}

    public void noHayColisiones() {
        estadoJugador.noHayColisiones();
    }

    
    public int getPuntaje() {
       return puntaje;
    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoJugador(getDireccionActual(), claveSkinActual);
        
        setSpriteActual(nuevosprite);
    }
    
}