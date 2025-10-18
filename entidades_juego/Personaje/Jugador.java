package entidades_juego.Personaje;
import Grafica.Observer;
import Juego.EntidadJugador;
import Juego.PuntajeJugador;
import capa_logica.Direccion;
import capa_logica.strategies.*;
import entidades_juego.Estructura.Obstaculo;
import entidades_juego.Estructura.Plataforma;
import entidades_juego.Personaje.Enemigo.Enemigo;
import entidades_juego.PowerUp.PowerUp;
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

//METODOS
    public void caminar(Direccion direccion) {

    }
    public void saltar() {

    }
    public void caer() {

    }
    public void disparar() {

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
    public void recibirOrdenPorTeclado(EntradaTeclado e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'recibirOrdenPorTeclado'");
    }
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
    @Override
    public void recogerItem(Juego.PowerUp p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'recogerItem'");
    }
    @Override
    public void colisionarCon(Juego.PowerUp p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }
    @Override
    public void colisionarCon(Juego.Plataforma p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }
    @Override
    public void colisionarCon(Juego.Obstaculo o) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }
    public static Jugador getInstancia() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getInstancia'");
    }
}