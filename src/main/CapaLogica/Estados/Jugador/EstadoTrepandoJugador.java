package CapaLogica.Estados.Jugador;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import CapaLogica.Strategies.StrategiesJugador.BajarEscaleraStrategy;
import CapaLogica.Strategies.StrategiesJugador.CaerNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.CaminarNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.CaminarStrategy;
import CapaLogica.Strategies.StrategiesJugador.DispararNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.DispararStrategy;
import CapaLogica.Strategies.StrategiesJugador.SaltarNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.SaltarStrategy;
import CapaLogica.Strategies.StrategiesJugador.TreparEscaleraStrategy;
import EntidadesJuego.Estructura.Escalera;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Grafica.ConstantesVistas;
import Juego.EntidadJuego;
import Juego.Nivel.DisparoListener;

public class EstadoTrepandoJugador extends EstadoJugador {
    protected CaminarStrategy caminarStrategy;
    protected SaltarStrategy saltarStrategy;
    protected DispararStrategy dispararStrategy;

    public EstadoTrepandoJugador() {
    }

    @Override
    public void caminar(Direccion dire) {
        if(caminarStrategy == null) {
            caminarStrategy = new CaminarNormalStrategy(getJugador().getDireccionActual());
        }

        if(getJugador().isEmpujandoBola()) {
            float xJugador = getJugador().getPosX();
            float anchoBola = getJugador().getEnemigoQueEmpujo().getSpriteActual().getWidth();
            int multiplicadorDireccion = (getJugador().getDireccionActual() == Direccion.IZQUIERDA) ? -1 : 1;

            anchoBola = anchoBola*multiplicadorDireccion;

            float resultado = (xJugador + anchoBola);

            if(resultado < ConstantesVistas.PANEL_ANCHO && resultado > 0) {
                getJugador().setDireccionActual(dire);
                caminarStrategy.ejecutar(getJugador(),getJugador().getDireccionActual());
                getJugador().notificarObserverMovimiento();
            }
        }
        else {
            getJugador().setDireccionActual(dire);
            caminarStrategy.ejecutar(getJugador(),getJugador().getDireccionActual());
            getJugador().notificarObserverMovimiento();
        }
    }

    @Override
    public void disparar(DisparoListener disparoListener) {
        if(dispararStrategy == null) {
            dispararStrategy = new DispararNormalStrategy();
        }
        if(!jugador.isDisparando()) {
            if(!getJugador().isEmpujandoBola()){
                getJugador().setDisparando(true);
                dispararBolaDeNieve(disparoListener);
            }
            else {
                getJugador().setDisparando(true);
            }
        }
    }

    private void dispararBolaDeNieve(DisparoListener disparoListener) {
        // Calcular posición inicial del proyectil frente al jugador usando getters
        float offsetX = (getJugador().getDireccionActual() == Direccion.DERECHA) ? getJugador().getAncho() : -32; // 32 es el ancho aproximado del proyectil
        float offsetY = getJugador().getAlto() / 2; // Centrar verticalmente

        float[] posProyectil = {getJugador().getPosX() + offsetX, getJugador().getPosY() + offsetY};

        //BolaDeNieve proyectil = new BolaDeNieve(posProyectil, getJugador().getDireccionActual());
        EntidadJuego proyectil= dispararStrategy.ejecutar(getJugador());
        if(disparoListener != null) {
            disparoListener.onDisparoCreado(proyectil);
        } else {
            System.err.println("ERROR: DisparoListener no configurado!");
        }

        // Asegurar que el jugador vuelve a estado normal después de disparar
        if (getJugador().getClaveSkinActual() != ClaveSkinEntidad.SALTANDO && getJugador().getClaveSkinActual() != ClaveSkinEntidad.CAYENDO) {
            getJugador().spriteAutomatico(ClaveSkinEntidad.QUIETO);
        }
    }

    public void quieto() {
        System.out.println("estadotrepando quieto");
        getJugador().cambiarEstadoJugador(new EstadoCayendoJugador(new BajarEscaleraStrategy()));
    }

    @Override
    public void entrar() {
        caminarStrategy=new CaminarNormalStrategy(getJugador().getDireccionActual());
        saltarStrategy= new TreparEscaleraStrategy();
        dispararStrategy=new DispararNormalStrategy();
        
        getJugador().spriteAutomatico(ClaveSkinEntidad.QUIETO);
    }

    @Override
    public void salir() {}

    @Override
    public void saltar() {
        if(saltarStrategy == null) {
            saltarStrategy = new TreparEscaleraStrategy();
        }
        getJugador().spriteAutomatico(ClaveSkinEntidad.TREPANDO);
        saltarStrategy.ejecutar(getJugador());
    }

    @Override
    public void actualizar() {
        if(!getJugador().isSaltando() && !getJugador().isEnSuelo()) {
            getJugador().cambiarEstadoJugador(new EstadoCayendoJugador(new CaerNormalStrategy()));
        }
    }

    @Override
    public void recibirDaño() {
        /*if (jugador.isInvulnerable()) {
            System.out.println("DEBUG: Jugador invulnerable - daño ignorado en Cayendo");
            return;
        }*/
        if(!getJugador().isInvulnerable()) {
            getJugador().setInvulnerable(true);
            int vidas = getJugador().getVidas();
            
            if(vidas > 0) {
                getJugador().setVidas(vidas - 1);
                
                if(getJugador().getObserverEstadoJugador() != null) {
                    getJugador().notificarCambioVidas();
                }

                System.out.println("Jugador recibió daño. Vidas restantes: " + (vidas - 1));
                getJugador().cambiarEstadoJugador(new EstadoInvulnerableJugador());
            }
        }
    }

    @Override
    public void jugadorQuieto() {}

    @Override
    public void bailar(String codigo) {}

    @Override
    public void colisionarCon(Enemigo e) {}

    @Override
    public void colisionarCon(Proyectil p) {}

    @Override
    public void colisionarCon(Plataforma p) {
    }

    @Override
    public void colisionarCon(Escalera p) {}

    @Override
    public void colisionarCon(PowerUp p) {}

    @Override
    public void colisionarCon(Pared p) {}

    @Override
    public void noHayColisiones() {
        getJugador().setEmpujandoBola(false);
        getJugador().setEnemigoQueEmpujo(null);
        getJugador().cambiarEstadoJugador(new EstadoCayendoJugador(new CaerNormalStrategy()));
    }
}
