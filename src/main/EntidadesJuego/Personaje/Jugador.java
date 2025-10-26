package EntidadesJuego.Personaje;

import CapaLogica.Direccion;
import CapaLogica.Strategies.*;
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
    protected float pos[];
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
        this.pos = new float[2];
        fabricasprites = FabricaSprites.getfabricasprites();
        this.vidas = 3;
        this.fuerza = 10;
        this.puntaje = 0;
        this.direccionActual = Direccion.DERECHA;
        this.estrategiaCaminar = new CaminarNormalStrategy(Direccion.DERECHA);
        this.estrategiaSaltar = new SaltarNormalStrategy();
        this.estrategiaDisparar = new DispararNormalStrategy();
        this.estrategiaCaer = new CaerNormalStrategy();
        spriteActual = fabricasprites.crearJugador();
        hitbox = new Rectangle((int)pos[0], (int)pos[1], ancho, alto);
        observadoresGrafico=new ArrayList<>();
    }

    public void setSpriteActual(Sprite s) {
        spriteActual = s;
        notificarObserverGrafico();
    }

    public Sprite getSpriteActual() {
        return spriteActual;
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

    public Direccion getDireccionActual() {
        return direccionActual;
    }

    public void setDireccionActual(Direccion direccionActual) {
        this.direccionActual = direccionActual;
    }

    public float[] getPos() {
        return pos;
    }

    public void setPos(float[] pos) {
        this.pos = pos;
    }

    public float getPosX() {
        return pos[0];
    }

    public void setPosX(float newPos) {
        pos[0] = newPos;
    }

    public float getPosY() {
        return pos[1];
    }
    public void setPosY(float newPos) {
        pos[1] = newPos;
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

    public void caminar(Direccion direccion) {
        estrategiaCaminar.ejecutar(this, direccion);
        
    }

    public void saltar() {
        estrategiaSaltar.ejecutar(this);
    }

    public void caer() {
        estrategiaCaer.ejecutar(this);
    }

    public void disparar() {
        estrategiaDisparar.ejecutar(this);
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
        System.out.println("Actualizar con deltatime, en clase: " + spriteActual.getRuta());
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
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'aceptarImpacto'");
    }

    public void recogerPowerUp(PowerUp powerup) {
        powerup.visitarJugador(this);
    }

    public void aumentarPuntaje(int aumento) {
        puntaje += aumento;
    }
    
    public void aplicarPocionVerde() {}
    
    public void aplicarPocionRoja(int incrementoFuerza) {
        fuerza += incrementoFuerza;
    }
    
    public void aplicarPocionAzul(float incrementoVelocidad) {
        velocidadMovimiento += incrementoVelocidad;
        //TODO falta modelar que pasado un tiempo, se deshaga el efecto
        //quiza para eso, cada pocion deberia mandar por parametro su tiempoEfecto
    }
 


    /*
    todavia colisiones no
    
    @Override
    public void colisionarCon(Jugador j) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }
    @Override
    public void colisionarCon(Enemigo e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }
    public void colisionarCon(PowerUp p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }
    public void colisionarCon(Plataforma p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }
    public void colisionarCon(Obstaculo o) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }
    @Override
    public void colisionarCon(Proyectil p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }
*/

    @Override
    public void actualizar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizar'");
    }

    @Override
    public void colisionarCon(EntidadJuego j) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

}