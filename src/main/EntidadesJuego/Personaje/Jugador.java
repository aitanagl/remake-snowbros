package EntidadesJuego.Personaje;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

import CapaLogica.Direccion;
import CapaLogica.Estados.ClaveSkinsEntidad;
import CapaLogica.Estados.Jugador.EstadoJugador;
import CapaLogica.Estados.Jugador.EstadoNormalJugador;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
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
    protected ClaveSkinsEntidad claveActual;
    protected EstadoJugador estadoActual;
    
    protected static Jugador instancia;
    
    protected List<ObserverMuerte> observadoresMuerte;
    protected List<ObserverEstadoJugador> observadoresEstado;
    protected DisparoListener disparoListener;


    private Jugador(float[] posiciones) { //privado porque jugador es un singleton
        super(posiciones);
        inicializarAtributos();
    }
    

//METODOS

    private void inicializarAtributos() {
        enSuelo = true;
        estadoActual=new EstadoNormalJugador();
        fabricasprites = FabricaSprites.getfabricasprites();
        this.vidas = 3;
        this.fuerza = 10;
        this.puntaje = 0;
        this.direccionActual=Direccion.DERECHA;
        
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
    public EstadoJugador getEstadoActual() {
        return estadoActual;
    }

    public void setEstadoActual(EstadoJugador nuevoestado) {
        if(estadoActual!=null){
            estadoActual.salir();
        }
        this.estadoActual = nuevoestado;
        estadoActual.entrar();
    }
    public void cambiarClaveJugador(ClaveSkinsEntidad estado){
         claveActual=estado;
    }
    public ClaveSkinsEntidad getClaveJugador(){
        return claveActual;
    }

    public void setEnSuelo(boolean valor) {
        enSuelo = valor;
        System.out.println("enSuelo cambiado (" + enSuelo + ")");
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
        System.out.println("DEBUG: Notificando cambio de vidas...");
        for(ObserverEstadoJugador obs : observadoresEstado) {
            System.out.println("DEBUG: Notificando a: " + obs.getClass().getSimpleName());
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
        System.out.println("estado actual: " + estadoActual.getClass().getSimpleName());
        estadoActual.caminar(direccion);
    }

    public void saltar() {
        estadoActual.saltar();
    }

    public void disparar() {
        estadoActual.disparar(disparoListener);
    }

    public void bailar(String codigo) {
        estadoActual.bailar(codigo);
    }

    public void perderUnaVida() {
        estadoActual.recibirDaño();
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
        //quiza para eso, cada pocion deberia mandar por parametro su tiempoEfecto
    }

    public void colisionarCon(EntidadJuego e) {
        e.colisionarCon(this);
    }

    public void colisionarCon(Jugador j) {}
    
    public void colisionarCon(Enemigo e) {
        estadoActual.colisionarCon(e);
    }
    public void colisionarCon(PowerUp p) {
        estadoActual.colisionarCon(p);
    }
    public void colisionarCon(Pared p){

        estadoActual.colisionarCon(p);
    }
    public void colisionarCon(Plataforma p) {
        estadoActual.colisionarCon(p);
        
    }
    public void colisionarCon(Proyectil p) {
        estadoActual.colisionarCon(p);
    }

    /* public void noHayColisiones() {
        System.out.println("estoy cayendoo");
        if(estadoActual == EstadoEntidad.CAYENDO) {
            caer();
        }
    } */

    
    public int getPuntaje() {
       return puntaje;
    }

    public void spriteAutomatico(ClaveSkinsEntidad estado) {
        claveActual = estado;
        Sprite nuevosprite = fabricasprites.roperoJugador(getDireccionActual(), claveActual);
        System.out.println("Sprite elegido: " + nuevosprite.getRuta() 
                        + " para direccion=" + direccionActual 
                        + " estado=" + claveActual);

        System.out.println("direccion actual con getter: " + getDireccionActual());
        
        setSpriteActual(nuevosprite);
    }

    
    

    
}