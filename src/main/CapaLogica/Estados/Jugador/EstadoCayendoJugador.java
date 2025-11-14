/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package CapaLogica.Estados.Jugador;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import CapaLogica.Strategies.StrategiesJugador.CaerStrategy;
import CapaLogica.Strategies.StrategiesJugador.CaminarNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.CaminarStrategy;
import CapaLogica.Strategies.StrategiesJugador.DispararNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.DispararStrategy;
import EntidadesJuego.Estructura.Escalera;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Estructura.Trampa;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Grafica.ConstantesVistas;
import Juego.EntidadJuego;
import Juego.Nivel.DisparoListener;
import EntidadesJuego.Estructura.PlataformaMovil;

public class EstadoCayendoJugador extends EstadoJugador {
    protected CaerStrategy caerStrategy;
    protected DispararStrategy dispararStrategy;
    protected CaminarStrategy caminarStrategy;

    public EstadoCayendoJugador(CaerStrategy caerstrat) {
        caerStrategy = caerstrat;
    }

    @Override
    public void caminar(Direccion dire) {
        if(caminarStrategy == null) {
            caminarStrategy = new CaminarNormalStrategy(getJugador().getDireccionActual());
        }
        getJugador().setDireccionActual(dire);
        if(getJugador().getPosX()<ConstantesVistas.PANEL_ANCHO && getJugador().getPosX()>0){
            caminarStrategy.ejecutar(getJugador(),getJugador().getDireccionActual());
        }
    }

    @Override
    public void disparar(DisparoListener disparoListener) {
        if(dispararStrategy == null) {
            dispararStrategy = new DispararNormalStrategy();
        }
        if(!getJugador().isDisparando()) {
            getJugador().setDisparando(true);
            dispararBolaDeNieve(disparoListener);
        }
    }

    private void dispararBolaDeNieve(DisparoListener disparoListener) {
        // Calcular posición inicial del proyectil frente al jugador usando getters
        float offsetX = (getJugador().getDireccionActual() == Direccion.DERECHA) ? getJugador().getAncho() : -32; // 32 es el ancho aproximado del proyectil
        float offsetY = getJugador().getAlto() / 2; // Centrar verticalmente

        float[] posProyectil = {getJugador().getPosX() + offsetX, getJugador().getPosY() + offsetY};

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

    @Override
    public void entrar() {
        if (getJugador() == null) {
            System.err.println("ERROR: jugador es null en EstadoCayendoJugador.entrar()");
            return;
        }

        getJugador().setEnSuelo(false);
        
        caerStrategy.ejecutar(getJugador());
    }

    @Override
    public void salir() {
        if (getJugador() != null) {
            getJugador().setEnSuelo(true);
        } else {
            System.err.println("ERROR: jugador es null en EstadoCayendoJugador.salir()");
        }
    }
   

    @Override
    public void saltar() {
        if(getJugador().isEnEscalera()) {
            getJugador().cambiarEstadoJugador(new EstadoNormalJugador());
            getJugador().saltar();
        }
    }

    @Override
    public void actualizar() {}

    @Override
    public void jugadorQuieto() {}
    
    @Override
    public void recibirDaño() {
        //System.out.println("recibirDaño() invulnerable=" + getJugador().isInvulnerable() + 
        //           " estado=" + getJugador().getEstadoActual().getClass().getSimpleName());
        if(!getJugador().isInvulnerable()) {
            getJugador().setInvulnerable(true);
            
             int vidas = getJugador().getVidas();
            
            if(vidas > 0) {
                getJugador().setVidas(vidas - 1);
                
                if(getJugador().getObserverEstadoJugador() != null) {
                    getJugador().notificarCambioVidas();
                }

                System.out.println("Jugador recibió daño estado normal. Vidas restantes: " + (vidas - 1));
                getJugador().cambiarEstadoJugador(new EstadoInvulnerableJugador());
            }
        }
    }

    @Override
    public void bailar(String codigo) {}

    @Override
    public void colisionarCon(Enemigo e) {
        e.impactarJugador(jugador);
    }

    @Override
    public void colisionarCon(PowerUp p) {
        jugador.recogerPowerUp(p);
    }

    @Override
    public void colisionarCon(Pared p) {}

    @Override
    public void colisionarCon(Escalera e) {}

    @Override
    public void colisionarCon(Trampa t) {}

    @Override
    public void colisionarCon(Plataforma p) {
        p.aplicarEfecto(getJugador());
        getJugador().cambiarEstadoJugador(new EstadoNormalJugador());

    }

    @Override
    public void colisionarCon(BolaDeNieve b) {}
    
    @Override
    public void colisionarCon(Proyectil p) {
        if(p.getDuenio() != getJugador());
            getJugador().aceptarImpacto(p);
    }
    @Override
    public void colisionarCon(PlataformaMovil p){
        p.aplicarEfecto(getJugador());
        getJugador().spriteAutomatico(ClaveSkinEntidad.QUIETO);
        getJugador().setEnSuelo(true);
    }
    @Override
    public void noHayColisiones() {}

}