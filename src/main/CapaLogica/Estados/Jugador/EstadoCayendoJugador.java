/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package CapaLogica.Estados.Jugador;

import CapaLogica.Direccion;
import CapaLogica.Estados.ClaveSkinsEntidad;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Grafica.ConstantesVistas;
import Juego.Nivel.DisparoListener;
import CapaLogica.Strategies.CaerNormalStrategy;
import CapaLogica.Strategies.CaerStrategy;
import CapaLogica.Strategies.CaminarNormalStrategy;
import CapaLogica.Strategies.CaminarStrategy;
import CapaLogica.Strategies.DispararNormalStrategy;
import CapaLogica.Strategies.DispararStrategy;


public class EstadoCayendoJugador extends EstadoJugador {
    protected CaerStrategy caerStrategy;
    protected DispararStrategy dispararStrategy;
    protected CaminarStrategy caminarStrategy;

    public EstadoCayendoJugador() {
        System.out.println("constructor estadocayendojugador");
    }

    @Override
    public void caminar(Direccion dire) {
        if(caminarStrategy == null) {
            caminarStrategy = new CaminarNormalStrategy(getJugador().getDireccionActual());
        }
        getJugador().setDireccionActual(dire);
        getJugador().spriteAutomatico(ClaveSkinsEntidad.CAMINANDO);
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
    public void salir() {
        jugador.setEnSuelo(true);
    }

    @Override
    public void saltar() {}

    @Override
    public void actualizar() {}

    @Override
    public void recibirDaño() {
            int vidas= jugador.getVidas();
            jugador.spriteAutomatico(ClaveSkinsEntidad.MURIENDO);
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
        System.out.println("Jugador hitbox: " + jugador.getHitbox());
        System.out.println("Plataforma hitbox: " + p.getHitbox());
        System.out.println("jugador: colisionarcon plataforma ejecutado");
        p.aplicarEfecto(jugador);
        jugador.cambiarEstadoJugador(new EstadoNormalJugador());
    }
    
    @Override
    public void colisionarCon(Proyectil p){
        jugador.aceptarImpacto(p);
    }

    @Override
    public void noHayColisiones() {
        System.out.println("entre en nohaycolisiones de estadocayendo");
        getJugador().setEnSuelo(false);
        caerStrategy.ejecutar(jugador);
    }

}
