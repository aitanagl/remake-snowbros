package CapaLogica.Estados;

import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Juego.Nivel.DisparoListener;

public class EstadoMuerteJugador extends EstadoJugador {

    public EstadoMuerteJugador() {
    }

    @Override
    public void caminar(Direccion dire) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'caminar'");
    }

    @Override
    public void disparar(DisparoListener disparoListener) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'disparar'");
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
    public void actualizar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizar'");
    }

    @Override
    public void recibirDaño() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'recibirDaño'");
    }

    @Override
    public void bailar(String codigo) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'bailar'");
    }

    @Override
    public void colisionarCon(Enemigo e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

    @Override
    public void colisionarCon(Proyectil p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

    @Override
    public void colisionarCon(Plataforma p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

    @Override
    public void colisionarCon(PowerUp p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

    @Override
    public void colisionarCon(Pared p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

}
