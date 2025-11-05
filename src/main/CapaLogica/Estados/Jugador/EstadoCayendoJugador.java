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
        getJugador().spriteAutomatico(ClaveSkinEntidad.CAMINANDO);
        getJugador().notificarObserverMovimiento();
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
        if(caerStrategy == null) {
            caerStrategy = new CaerNormalStrategy(getJugador());
        }
        caerStrategy.ejecutar(jugador);
    }

    @Override
    public void salir() {}

    @Override
    public void saltar() {}

    @Override
    public void actualizar() {}

    @Override
    public void recibirDaño() {
            int vidas= jugador.getVidas();
            jugador.spriteAutomatico(ClaveSkinEntidad.MURIENDO);
            if(vidas>0) {
                jugador.setVidas(vidas-1);
                
                if(jugador.getObserverEstadoJugador() != null) {
                    jugador.notificarCambioVidas();
                }
            // Activar invulnerabilidad temporal
            System.out.println("antes del thread");
            Thread threadInvulnerabilidad= new Thread(()->{
                try {
                    Thread.sleep(2000);
                    javax.swing.SwingUtilities.invokeLater(()->{
                    if(vidas==0){
                        jugador.notificarMuerte();
                    }else{
                        jugador.cambiarEstadoJugador(new EstadoRespawnJugador());
                    }
                });
                } catch (InterruptedException e) {
                    System.out.println("Thread invulnerabilidad interrumpidp");
                }
                
            });  
            threadInvulnerabilidad.setName("Thread-Invulnerabilidad");
            threadInvulnerabilidad.start(); 
            
            }
            System.out.println("DEBUG: Vidas DESPUÉS: " + vidas);
        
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
    public void colisionarCon(Plataforma p) {
        // Verificar que el jugador viene desde arriba
        float posYAnterior = getJugador().getPosY() - 2; // Compensar por último movimiento
        
        if (posYAnterior <= p.getPosY()) { // Viene desde arriba
            getJugador().setEnSuelo(true);
            p.aplicarEfecto(getJugador());
            getJugador().cambiarEstadoJugador(new EstadoNormalJugador());
        }
        // Si viene desde el lado, no hace nada (permite atravesar desde los lados)
    }
    
    @Override
    public void colisionarCon(Proyectil p){
        jugador.aceptarImpacto(p);
    }

}
