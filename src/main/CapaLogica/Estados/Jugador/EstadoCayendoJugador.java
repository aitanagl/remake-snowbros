/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package CapaLogica.Estados.Jugador;

import CapaLogica.Direccion;
import CapaLogica.Estados.ClaveSkinsEntidad;
import CapaLogica.Strategies.CaminarNormalStrategy;
import CapaLogica.Strategies.CaminarStrategy;
import CapaLogica.Strategies.DispararNormalStrategy;
import CapaLogica.Strategies.DispararStrategy;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Juego.Nivel.DisparoListener;

public class EstadoCayendoJugador extends EstadoJugador {
    protected CaminarStrategy caminarStrategy;
    protected DispararStrategy dispararStrategy;
    protected Thread threadCaida;

    public EstadoCayendoJugador(){
        dispararStrategy=new DispararNormalStrategy();
        caminarStrategy=new CaminarNormalStrategy(jugador.getDireccionActual());
    iniciarCaida();
}

private void iniciarCaida() {

    threadCaida = new Thread(() -> {
        try {
            while (!jugador.isEnSuelo()) {
                // Movimiento hacia abajo: por ejemplo, 1 píxel cada 2 ms
                Thread.sleep(10);
                javax.swing.SwingUtilities.invokeLater(() -> {
                    jugador.setPosY(jugador.getPosY() + 1); // cae 1 píxel
                });
            }
        } catch (InterruptedException e) {
            System.out.println("Thread de caída interrumpido");
        }
    });

    threadCaida.setName("Thread-CaidaJugador");
    threadCaida.start();
}

    @Override
    public void caminar(Direccion dire) {
    }

    @Override
    public void disparar(DisparoListener disparoListener) {
        dispararStrategy.ejecutar(jugador);
    }

    @Override
    public void entrar() {
        jugador.spriteAutomatico(ClaveSkinsEntidad.CAYENDO);
    }

    @Override
    public void salir() {
    }

    @Override
    public void saltar() {
    }

    @Override
    public void actualizar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizar'");
    }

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
        float multiplicadorDireccion = (jugador.getDireccionActual() == Direccion.IZQUIERDA) ? -1 : 1;
        jugador.setPosX(jugador.getPosX() - (multiplicadorDireccion));
    }
    @Override
    public void colisionarCon(Plataforma p){
        System.out.println("jugador: colisionarcon plataforma ejecutado");
        jugador.setEnSuelo(true);
        p.aplicarEfecto(jugador);
    }
    @Override
    public void colisionarCon(Proyectil p){
        jugador.aceptarImpacto(p);
    }
}
