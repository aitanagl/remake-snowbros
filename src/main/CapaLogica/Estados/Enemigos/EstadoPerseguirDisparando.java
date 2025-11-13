package CapaLogica.Estados.Enemigos;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Jugador;

public class EstadoPerseguirDisparando extends EstadoPersiguiendoEnemigo {
    protected static final float rangoDisparo=100;
    private Jugador jugador;
    private boolean enRango;
    @Override
    public void entrar(){
        System.out.println("estado persiguiendo disparando");
        jugador=jugador.getInstance();
        enRango=false;
    }
    @Override
    public void perseguir(){
        getEnemigo().spriteAutomatico(ClaveSkinEntidad.CAMINANDO);
        VELOCIDAD_PERSECUCION=0.5f;
        if(!getEnemigo().isEnSuelo()) return;
        float velocidad=getEnemigo().getVelocidadMovimiento()*VELOCIDAD_PERSECUCION;
        float jugadorX= jugador.getPosX();
        float enemigoX= getEnemigo().getPosX();
        if(jugadorX>enemigoX){
            getEnemigo().setPosX(enemigoX+velocidad);
            getEnemigo().setDireccionActual(Direccion.DERECHA);
        }else{
            getEnemigo().setPosX(enemigoX-velocidad);
            getEnemigo().setDireccionActual(Direccion.IZQUIERDA);
        }
            
            
        
    }
    @Override
    public void actualizar(){

        float distancia=calcularDistaciaConJugador();
        if(distancia>RANGO_ABANDONO){
            getEnemigo().cambiarEstado(new EstadoPatrullandoEnemigo());
            return;
        }
        if (jugador.getPosX() > getEnemigo().getPosX())
            getEnemigo().setDireccionActual(Direccion.DERECHA);
        else
            getEnemigo().setDireccionActual(Direccion.IZQUIERDA);

        // Determinar si está en rango
        if (distancia <= rangoDisparo) {
            enRango = true;
        } else {
            enRango = false;
        }

        if(enRango){
            detenerMovimiento();
            getEnemigo().disparar();     
        }else{
            perseguir();
        }
        getEnemigo().notificarObserverGrafico();
        getEnemigo().notificarObserverMovimiento();
    }
    private float calcularDistaciaConJugador(){
        float distanciaX=Math.abs(getEnemigo().getPosX()-jugador.getPosX());
        return distanciaX;
    }
    private void detenerMovimiento(){
        VELOCIDAD_PERSECUCION=0;
        
    }
}
