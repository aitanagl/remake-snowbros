package EntidadesJuego.Personaje;

import Fabricas.Sprite;
import Grafica.Observer;
import Juego.EntidadJugador;
import Juego.PuntajeJugador;
import CapaLogica.Direccion;
import CapaLogica.Strategies.*;
import EntidadesJuego.Estructura.Obstaculo;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;

//CLASE INCOMPLETA! TO DO
public class Jugador extends Personaje implements EntidadJugador  {
//ATRIBUTOS
    protected int fuerza;
    protected int puntaje;
    protected Direccion direccionActual;
    protected float pos[];
    protected static Jugador instancia;
    protected CaminarStrategy estrategiaCaminar;
    protected SaltarStrategy estrategiaSaltar;
    protected DispararStrategy estrategiaDisparar;
    protected CaerStrategy estrategiaCaer;

    public Jugador() { //privado porque jugador es un singleton
        this.vidas = 3;
        this.fuerza = 10;
        this.puntaje = 0;
        this.pos = new float[2];
        this.direccionActual = Direccion.DERECHA;
        this.estrategiaCaminar = new CaminarNormalStrategy(Direccion.DERECHA);
        this.estrategiaSaltar = new SaltarNormalStrategy();
        this.estrategiaDisparar = new DispararNormalStrategy();
        this.estrategiaCaer = new CaerNormalStrategy();
    }

//METODOS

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

    public static void setInstancia(Jugador instancia) {
        Jugador.instancia = instancia;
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

    private void morir() {
        //TODO
    }

    public void actualizar(float deltaTime) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizar'");
    }

    @Override
    public void moverJugador(float dx, float dy) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'moverJugador'");
    }

    @Override
    public void agregarObserver(Observer o) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'agregarObserver'");
    }

    @Override
    public void eliminarObserver(Observer o) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'eliminarObserver'");
    }

    @Override
    public void notificarObserver() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'notificarObserver'");
    }

    @Override
    public void notificarObservers() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'notificarObserver'");
    }
    public void recogerItem(PowerUp p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'recogerItem'");
    }
    
    @Override
    public void aceptarImpacto(Proyectil proyectil) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'aceptarImpacto'");
    }

    @Override
    public Object get_sprites() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'notificarObserver'");
    }

    public static Jugador getInstancia() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getInstancia'");
    }

    @Override
    public float get_pos_x() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'get_pos_x'");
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

<<<<<<< HEAD:src/EntidadesJuego/Personaje/Jugador.java
*/

=======
    public static Jugador getInstancia() {
        if (instancia == null) {
            instancia = new Jugador();
        }
        return instancia;
    }
    @Override
    public void actualizar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizar'");
    }
    @Override
    public Sprite get_sprites() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'get_sprites'");
    }
    @Override
    public float get_pos_x() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'get_pos_x'");
    }
>>>>>>> 3615a02a1eb5005d7eea72cfd596956d539b406d:src/entidades_juego/Personaje/Jugador.java
}