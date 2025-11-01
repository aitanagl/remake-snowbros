package CapaLogica.Estados.Enemigos;


import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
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
        miEnemigo.setClave(EnemigoClave.CAMINANDO);    
    }

    @Override
    public void salir() {
        
    }

    @Override
    public void saltar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'saltar'");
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
        miEnemigo.setCantidadNieveActual(miEnemigo.getCantidadNieveActual()+fuerza);
        if(miEnemigo.getCantidadNieveActual()>=miEnemigo.getUmbralEstadoEnemigo()){
            miEnemigo.cambiarEstado(new EstadoCongeladoEnemigo());
        }
    }

    @Override
    public void actualizar() {
        perseguir();
    }
    @Override
    public void colisionarCon(EntidadJuego e) {
       e.colisionarCon(this);
    }

    @Override
    public void colisionarCon(Enemigo otroEnemigo) {
        if(otroEnemigo.getClave()==EnemigoClave.CONGELADO){
            miEnemigo.morir();
        }    
    }

    @Override
    public void colisionarCon(BolaDeNieve b) {
        aceptarImpacto(b);    
    }

    @Override
    public void colisionarCon(PowerUp powerup) {
        
    }

    @Override
    public void colisionarCon(Plataforma p) {
        miEnemigo.setPosY(p.getPosY() - miEnemigo.getAlto());
    }

    @Override
    public void colisionarCon(Pared p) {
        float ajuste = (miEnemigo.getDireccionActual() == Direccion.DERECHA) ? -5 : 5;
        miEnemigo.setPosX(miEnemigo.getPosX() + ajuste);
    }

    @Override
    public void colisionarCon(Jugador j) {
        impactarJugador(j);    
    }

    @Override
    public void colisionarCon(ParedDestructible p) {
        float ajuste = (miEnemigo.getDireccionActual() == Direccion.DERECHA) ? -5 : 5;
        miEnemigo.setPosX(miEnemigo.getPosX() + ajuste);
    }

    @Override
    public void noHayColisiones() {
         miEnemigo.setPosY(miEnemigo.getPosY() + 2);
        miEnemigo.notificarObserverMovimiento();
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
