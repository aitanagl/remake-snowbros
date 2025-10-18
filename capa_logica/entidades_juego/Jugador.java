package capa_logica.entidades_juego;
import capa_logica.strategies.*;
import capa_logica.Direccion;

//CLASE INCOMPLETA! TO DO
public class Jugador {
//ATRIBUTOS
    protected int vidas;
    protected int fuerza;
    protected int puntaje;
    protected Direccion direccionActual;
    protected float pos[];
    protected Jugador instancia;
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
}