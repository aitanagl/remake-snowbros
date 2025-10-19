package src.entidades_juego.Personaje;
import src.Fabricas.Sprite;
import src.Grafica.Observer;
import src.Juego.EntidadJugador;
import src.Juego.PuntajeJugador;
import src.capa_logica.Direccion;
import src.capa_logica.strategies.*;
import src.entidades_juego.Estructura.Obstaculo;
import src.entidades_juego.Estructura.Plataforma;
import src.entidades_juego.Personaje.Enemigo.Enemigo;
import src.entidades_juego.PowerUp.PowerUp;
//CLASE INCOMPLETA! TO DO
public class Jugador extends Personaje implements EntidadJugador  {
//ATRIBUTOS
    protected int vidas;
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
        this.estrategiaCaminar = new CaminarNormalStrategy();
        this.estrategiaSaltar = new SaltarNormalStrategy();
        this.estrategiaDisparar = new DispararNormalStrategy();
        this.estrategiaCaer = new CaerNormalStrategy();
    }

//METODOS
    public void caminar(Direccion direccion) {
        if (estrategiaCaminar != null) {
            direccionActual = direccion;
            estrategiaCaminar.caminar(this, direccion);
        }
    }
    public void saltar() {
        if (estrategiaSaltar != null) {
            estrategiaSaltar.saltar(this);
        }
    }
    public void caer() {
        if (estrategiaCaer != null) {
            estrategiaCaer.caer(this);
        }
    }
    public void disparar() {
        if (estrategiaDisparar != null) {
            estrategiaDisparar.disparar(this);
        }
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
    public PuntajeJugador getPuntaje() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPuntaje'");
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
   /*public void recibirOrdenPorTeclado(EntradaTeclado e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'recibirOrdenPorTeclado'");
    }*/
    public void recogerItem(PowerUp p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'recogerItem'");
    }
    @Override
    public void aceptarImpacto(Proyectil p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'aceptarImpacto'");
    }
    @Override
    public void notificarObservers() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'notificarObservers'");
    }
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
}