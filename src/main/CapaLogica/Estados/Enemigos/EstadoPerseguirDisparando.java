package CapaLogica.Estados.Enemigos;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Personaje.Jugador;

public class EstadoPerseguirDisparando extends EstadoPersiguiendoEnemigo {
    protected static final float rangoDisparo=200;
    private Jugador jugador;
    private boolean enRango;
    
    @Override
    public void entrar(){
        jugador=Jugador.getInstance();
        enRango=false;
        getEnemigo().setDisparando(true); //para que no me dispare ni bien me detecta 
    }

    @Override
    public void perseguir(float deltaTime) {
        getEnemigo().spriteAutomatico(ClaveSkinEntidad.CAMINANDO);
        if (!getEnemigo().isEnSuelo()) return;

        float velocidad = getEnemigo().getVelocidadMovimiento();
        float jugadorX = jugador.getPosX();
        float enemigoX = getEnemigo().getPosX();

        if (jugadorX > enemigoX) {
            getEnemigo().setPosX((enemigoX + velocidad*deltaTime));
            getEnemigo().setDireccionActual(Direccion.DERECHA);
        } else {
            getEnemigo().setPosX((enemigoX - velocidad*deltaTime));
            getEnemigo().setDireccionActual(Direccion.IZQUIERDA);
        }
    }

    @Override
    public void actualizar(float deltaTime) {
        float distanciaX = Math.abs(getEnemigo().getPosX() - jugador.getPosX());
        float distanciaY = Math.abs(getEnemigo().getPosY() - jugador.getPosY());

        if (distanciaX > RANGO_ABANDONO_X || distanciaY > RANGO_ABANDONO_Y) {
            getEnemigo().cambiarEstado(new EstadoPatrullandoEnemigo());
            return;
        }

        if (jugador.getPosX() > getEnemigo().getPosX())
            getEnemigo().setDireccionActual(Direccion.DERECHA);
        else
            getEnemigo().setDireccionActual(Direccion.IZQUIERDA);

        if (distanciaX <= rangoDisparo) {
            enRango = true;
        } else {
            enRango = false;
        }

        if (enRango) {
            detenerMovimiento();
            getEnemigo().disparar();
        } else {
            perseguir(getEnemigo().getDeltaLimitado(deltaTime));
        }

        getEnemigo().notificarObserverGrafico();
        getEnemigo().notificarObserverMovimiento();
    }

    private void detenerMovimiento(){
        VELOCIDAD_PERSECUCION=0;
    }

    @Override
    public void colisionarCon(Pared p) {
        float ajuste = (getEnemigo().getDireccionActual() == Direccion.DERECHA) ? -5 : 5;
        getEnemigo().setPosX(getEnemigo().getPosX() + ajuste);
    }

}
