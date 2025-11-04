/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package CapaLogica.Estados.Jugador;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import CapaLogica.Strategies.StrategiesJugador.CaerNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.CaerStrategy;
import CapaLogica.Strategies.StrategiesJugador.CaminarNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.CaminarStrategy;
import CapaLogica.Strategies.StrategiesJugador.DispararNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.DispararStrategy;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Grafica.ConstantesVistas;
import Juego.Nivel.DisparoListener;


public class EstadoCayendoJugador extends EstadoJugador {
    protected CaerStrategy caerStrategy;
    protected DispararStrategy dispararStrategy;
    protected CaminarStrategy caminarStrategy;

    public EstadoCayendoJugador() {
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
    }

    @Override
    public void entrar() {
        if (jugador == null) {
            System.err.println("ERROR: jugador es null en EstadoCayendoJugador.entrar()");
            return;
        }
        
        if (caerStrategy == null) {
            caerStrategy = new CaerNormalStrategy(jugador);
        }
        caerStrategy.ejecutar(jugador);
    }

    @Override
    public void salir() {
        if (jugador != null) {
            jugador.setEnSuelo(true);
        } else {
            System.err.println("ERROR: jugador es null en EstadoCayendoJugador.salir()");
        }
    }
   

    @Override
    public void saltar() {}

    @Override
    public void actualizar() {}
    
    public void recibirDaño() {
    // ✅ VERIFICAR INVULNERABILIDAD ANTES DE HACER NADA
        if (jugador.isInvulnerable()) {
            System.out.println("DEBUG: Jugador invulnerable - daño ignorado en Cayendo");
            return;
        }
        
        int vidas = jugador.getVidas();
        jugador.spriteAutomatico(ClaveSkinEntidad.MURIENDO);
        
        if(vidas > 0) {
            jugador.setVidas(vidas - 1);
            
            if(jugador.getObserverEstadoJugador() != null) {
                jugador.notificarCambioVidas();
            }
            
            System.out.println("Jugador recibió daño. Vidas restantes: " + (vidas - 1));
            
            // ✅ ACTIVAR INVULNERABILIDAD INMEDIATAMENTE
            jugador.setInvulnerable(true);
            
            Thread threadInvulnerabilidad = new Thread(() -> {
                try {
                    Thread.sleep(600);
                    javax.swing.SwingUtilities.invokeLater(() -> {
                        if(vidas - 1 == 0) {
                            jugador.notificarMuerte();
                        } else {
                            jugador.cambiarEstadoJugador(new EstadoRespawnJugador());
                        }
                    });
                } catch (InterruptedException e) {
                    System.out.println("Thread invulnerabilidad interrumpido");
                }
            });
            threadInvulnerabilidad.setName("Thread-Invulnerabilidad");
            threadInvulnerabilidad.start();
        }
    }

    @Override
    public void bailar(String codigo) {
    }

    @Override
    public void colisionarCon(Enemigo e){
         e.impactarJugador(jugador);
    }

    @Override
    public void colisionarCon(PowerUp p){
        jugador.recogerPowerUp(p);
    }

    @Override
    public void colisionarCon(Pared p){
    }

    @Override
    public void colisionarCon(Plataforma p){
        p.aplicarEfecto(getJugador());
        if(getJugador().getEstadoJugador().getClass().getSimpleName().equals("EstadoCayendoJugador")) {
            getJugador().cambiarEstadoJugador(new EstadoNormalJugador());
        }
    }
    
    @Override
    public void colisionarCon(Proyectil p){
        getJugador().aceptarImpacto(p);
    }

    @Override
    public void noHayColisiones() {
        getJugador().setEnSuelo(false);
        caerStrategy.ejecutar(getJugador());
    }

}
