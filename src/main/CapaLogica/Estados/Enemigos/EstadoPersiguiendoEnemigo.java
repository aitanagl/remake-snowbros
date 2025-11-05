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


public class EstadoPersiguiendoEnemigo extends EstadoEnemigo {
    private static final float RANGO_ATAQUE = 50f;
    private static final float RANGO_ABANDONO = 300f;
    private static final float VELOCIDAD_PERSECUCION = 1.5f;
    public EstadoPersiguiendoEnemigo() {
        super();
    }

    @Override
    public void entrar() {
        miEnemigo.setClave(ClaveSkinEntidad.CAMINANDO);    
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
        j.perderUnaVida();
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
        perseguir();
    }
    @Override
    public void colisionarCon(EntidadJuego e) {
       e.colisionarCon(miEnemigo);
    }

    @Override
    public void colisionarCon(Enemigo otroEnemigo) {
        if(otroEnemigo.getClave()==ClaveSkinEntidad.RODANDO){
            miEnemigo.morir();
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
        miEnemigo.getComportamientoColision().manejarColisionPared(miEnemigo, p);
    }

    @Override
    public void colisionarCon(Jugador j) {
        j.colisionarCon(getEnemigo());
        //System.out.println("Jugador colisionó con enemigo, pero el daño se maneja del lado del enemigo.");    
    }

    @Override
    public void colisionarCon(ParedDestructible p) {
        miEnemigo.getComportamientoColision().manejarColisionParedDestructible(miEnemigo, p);
    }

    @Override
    public void noHayColisiones() {
         miEnemigo.getComportamientoColision().manejarNoColisiones(miEnemigo);
         enPiso=false;
 
    }

    @Override
    public void patrullar() {
       miEnemigo.cambiarEstado(new EstadoEnemigoPatrullando());
    }

    @Override
    public void perseguir() {
       Jugador jugador= Jugador.getInstance();
       if(jugador== null){
            miEnemigo.cambiarEstado(new EstadoEnemigoPatrullando());
            return;
       }
       float jugadorX= jugador.getPosX();
       float enemigoX= miEnemigo.getPosX();
       float distancia= Math.abs(jugadorX-enemigoX);

       if(distancia>RANGO_ABANDONO){
            miEnemigo.cambiarEstado(new EstadoEnemigoPatrullando());
            return;
       }
       if(distancia<RANGO_ATAQUE){
            impactarJugador(jugador);
            return;
       }
       float velocidad= miEnemigo.getVelocidadMovimiento()*VELOCIDAD_PERSECUCION;
       if(enPiso){
            if(jugadorX>enemigoX){
                miEnemigo.setPosX(enemigoX+velocidad);
                miEnemigo.setDireccionActual(Direccion.DERECHA);
            } else{
                miEnemigo.setPosX(enemigoX-velocidad);
                miEnemigo.setDireccionActual(Direccion.IZQUIERDA);
            }
            miEnemigo.notificarObserverMovimiento();
       }

      
    }

}
