package CapaLogica.Estados.Enemigos;

import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Juego.EntidadJuego;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


public class EstadoCongeladoEnemigo extends EstadoEnemigo {

    public EstadoCongeladoEnemigo() {
    }

    @Override
    public void entrar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'entrar'");
    }

    @Override
    public void salir() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'salir'");
    }

    @Override
    public void saltar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'saltar'");
    }

    @Override
    public void aceptarImpacto(Proyectil p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'aceptarImpacto'");
    }

    @Override
    public void impactarJugador(Jugador j) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'impactarJugador'");
    }

    @Override
    public void aumentarNieve(int fuerza) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'aumentarNieve'");
    }

    @Override
    public void actualizar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizar'");
    }

    @Override
    public void colisionarCon(EntidadJuego e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

    @Override
    public void colisionarCon(Enemigo otroEnemigo) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

    @Override
    public void colisionarCon(BolaDeNieve b) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

    @Override
    public void colisionarCon(PowerUp powerup) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

    @Override
    public void colisionarCon(Plataforma p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

    @Override
    public void colisionarCon(Pared p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

    @Override
    public void colisionarCon(Jugador j) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

    @Override
    public void colisionarCon(ParedDestructible p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

    @Override
    public void noHayColisiones() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'noHayColisiones'");
    }

    @Override
    public void patrullar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'patrullar'");
    }

    @Override
    public void perseguir() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'perseguir'");
    }

}
