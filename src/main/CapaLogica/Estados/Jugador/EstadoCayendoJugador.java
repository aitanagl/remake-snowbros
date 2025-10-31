/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package CapaLogica.Estados.Jugador;

import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Juego.Nivel.DisparoListener;


public class EstadoCayendoJugador extends EstadoJugador {

    public EstadoCayendoJugador() {
    }

    @Override
    public void caminar(Direccion dire) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void disparar(DisparoListener disparoListener) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void entrar() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void salir() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void saltar() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void actualizar() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void recibirDaño() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void bailar(String codigo) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void colisionarCon(Enemigo e) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void colisionarCon(Proyectil p) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void colisionarCon(Plataforma p) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void colisionarCon(PowerUp p) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void colisionarCon(Pared p) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

}
