package CapaLogica.Estados.Enemigos;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Juego.EntidadJuego;

public class EstadoEnemigoPatrullando extends EstadoEnemigo{
    private float distanciaRecorrida;
    private static final float DISTANCIA_MAX_PATRULLA = 100f;
    private static final float RANGO_DETECCION = 200f;

    public EstadoEnemigoPatrullando(){
        super();
    }
    @Override
    public void entrar() {
        miEnemigo.setClave(ClaveSkinEntidad.CAMINANDO);
        distanciaRecorrida=0;
    }


    @Override
    public void salir() {
    }


    @Override
    public void aceptarImpacto(Proyectil p) {
        p.impactarEnemigo(miEnemigo);
    }

    @Override
    public void impactarJugador(Jugador j) {
        //no ataca mientras patrulla    
    }

    @Override
    public void aumentarNieve(int fuerza) {
        miEnemigo.setCantidadNieveActual(fuerza/miEnemigo.getResistencia());
        if(miEnemigo.getCantidadNieveActual()==1){
            miEnemigo.cambiarEstado(new EstadoCongeladoEnemigo());
        }
       
    }


    @Override
    public void actualizar() {
        verificarJugadorCercano();
        patrullar();
    }

    @Override
    public void colisionarCon(EntidadJuego e) {
        e.colisionarCon(miEnemigo);    
    }

    @Override
    public void colisionarCon(Enemigo otroEnemigo) {
        if(otroEnemigo.getClave()==ClaveSkinEntidad.RODANDO){
            miEnemigo.morir();
        }else{
            cambiarDireccion();
        }    
    }

    @Override
    public void colisionarCon(BolaDeNieve b) {
        aceptarImpacto(b);
    }


    @Override
    public void colisionarCon(Plataforma p) {
        miEnemigo.getComportamientoColision().manejarColisionPlataforma(miEnemigo, p);
        enPiso=true;
    }

    @Override
    public void colisionarCon(Pared p) {
        cambiarDireccion();   
        // Ajustar posición
        miEnemigo.getComportamientoColision().manejarColisionPared(miEnemigo, p);
        
    }

    @Override
    public void colisionarCon(Jugador j) {
        impactarJugador(j);
    }

    @Override
    public void colisionarCon(ParedDestructible p) {
        cambiarDireccion();
        miEnemigo.getComportamientoColision().manejarColisionParedDestructible(miEnemigo,p);

    }

    @Override
    public void noHayColisiones() {
        // Aplicar gravedad si no está sobre plataforma
        miEnemigo.getComportamientoColision().manejarNoColisiones(miEnemigo);
        enPiso=false;
    }
    @Override
    public void patrullar() {
        float dx=0;
        if(enPiso){
            miEnemigo.getComportamientoMovimiento().ejecutar(miEnemigo);
            dx=Math.abs(miEnemigo.getVelocidadMovimiento());
        }
        distanciaRecorrida+=Math.abs(dx);
        if(distanciaRecorrida>=DISTANCIA_MAX_PATRULLA){
            cambiarDireccion();
            distanciaRecorrida=0;
        }

        miEnemigo.notificarObserverMovimiento();
    }
    @Override
    public void perseguir() {
        miEnemigo.cambiarEstado(new EstadoPersiguiendoEnemigo());    
    }

    private void verificarJugadorCercano() {
        Jugador jugador= Jugador.getInstance();
        if(jugador!=null){
            float distanciaX= Math.abs(jugador.getPosX()-miEnemigo.getPosX());
            float distanciaY=Math.abs(jugador.getPosY()-miEnemigo.getPosY());
            if(distanciaX<RANGO_DETECCION && distanciaY<100){
                miEnemigo.detectoJugador();
            }
        }
    }

    private void cambiarDireccion(){
        Direccion nuevaDireccion=(miEnemigo.getDireccionActual()==Direccion.DERECHA) ? Direccion.IZQUIERDA:Direccion.DERECHA;
        miEnemigo.setDireccionActual(nuevaDireccion);
    }
}
