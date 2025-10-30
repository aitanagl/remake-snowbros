package CapaLogica.Estados;

import CapaLogica.Direccion;
import CapaLogica.Strategies.CaminarNormalStrategy;
import CapaLogica.Strategies.CaminarStrategy;
import CapaLogica.Strategies.DispararNormalStrategy;
import CapaLogica.Strategies.DispararStrategy;
import CapaLogica.Strategies.SaltarNormalStrategy;
import CapaLogica.Strategies.SaltarStrategy;
import EntidadesJuego.Proyectil.BolaDeNieve;
import Grafica.ConstantesVistas;
import Juego.Nivel.DisparoListener;

public class EstadoNormalJugador extends EstadoJugador {
    protected CaminarStrategy caminarStrategy;
    protected SaltarStrategy saltarStrategy;
    protected DispararStrategy dispararStrategy;
    public EstadoNormalJugador(){
        caminarStrategy=new CaminarNormalStrategy(jugador.getDireccionActual());
        saltarStrategy= new SaltarNormalStrategy();
        dispararStrategy=new DispararNormalStrategy();
        jugador.spriteAutomatico(EstadoEntidad.QUIETO);
    }
    @Override
    public void caminar(Direccion dire) {
        jugador.setDireccionActual(dire);
        jugador.spriteAutomatico(EstadoEntidad.CAMINANDO);
        jugador.notificarObserverMovimiento();
        if(jugador.getPosX()<ConstantesVistas.PANEL_ANCHO && jugador.getPosX()>0) {caminarStrategy.ejecutar(jugador,jugador.getDireccionActual());}
    }

    @Override
    public void disparar(DisparoListener disparoListener) {
        System.out.println("DEBUG: Método disparar() ejecutado");
    System.out.println("DEBUG: disparoListener es null? " + (disparoListener == null));

    // Calcular posición inicial del proyectil frente al jugador usando getters
    float offsetX = (jugador.getDireccionActual() == Direccion.DERECHA) ? jugador.getAncho() : -32; // 32 es el ancho aproximado del proyectil
    float offsetY = jugador.getAlto() / 2; // Centrar verticalmente

    float[] posProyectil = {jugador.getPosX() + offsetX, jugador.getPosY() + offsetY};

    System.out.println("DEBUG: Creando proyectil en (" + posProyectil[0] + ", " + posProyectil[1] + ")");

    BolaDeNieve proyectil = new BolaDeNieve(posProyectil, jugador.getDireccionActual());

    if(disparoListener != null) {
        System.out.println("DEBUG: Notificando creación de proyectil");
        disparoListener.onDisparoCreado(proyectil);
    } else {
        System.err.println("ERROR: DisparoListener no configurado!");
    }

    // Asegurar que el jugador vuelve a estado normal después de disparar
    if (jugador.getEstadoActual() != EstadoEntidad.SALTANDO && jugador.getEstadoActual() != EstadoEntidad.CAYENDO) {
        jugador.spriteAutomatico(EstadoEntidad.QUIETO);
    }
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
    public void bailar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'bailar'");
    }
    
}
