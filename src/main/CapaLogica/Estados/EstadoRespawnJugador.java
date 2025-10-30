package CapaLogica.Estados;

import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Juego.Nivel.DisparoListener;



public class EstadoRespawnJugador extends EstadoJugador {
    private int contadorFrames;

    public EstadoRespawnJugador() {
        jugador.spriteAutomatico(ClaveSkinsEntidad.MURIENDO);
        contadorFrames=0;
    }

    @Override
    public void caminar(Direccion dire) {}

    @Override
    public void disparar(DisparoListener disparoListener) {}

    @Override
    public void entrar() {
        
        new javax.swing.Timer(2000, e -> {
                    //((javax.swing.Timer)e.getSource()).stop();
                    jugador.setPosX(70); //posición de respawn predeterminada en X
                    jugador.setPosY(480); //posición de respawn predeterminada en Y
                    jugador.notificarObserverMovimiento();
                    System.out.println("DEBUG: Jugador respawneado a (" + jugador.getPosX() + ", " + jugador.getPosY() + ")");
                    jugador.cambiarEstadoJugador(new EstadoNormalJugador());
                    }).start();
    }

    @Override
    public void salir() {
        jugador.setVisible(true);
    }

    @Override
    public void saltar() {}

    @Override
    public void actualizar() { //hace que parpadee al respawnear
        contadorFrames++;

        // Alternar visibilidad cada 10 frames
        if (contadorFrames % 10 == 0) {
            jugador.setVisible(!jugador.isVisible());
        }
    }
    

    @Override
    public void recibirDaño() {}

    @Override
    public void bailar(String codigo) {}

    @Override
    public void colisionarCon(Enemigo e) {}

    @Override
    public void colisionarCon(Proyectil p) {}

    @Override
    public void colisionarCon(Plataforma p) {}

    @Override
    public void colisionarCon(PowerUp p) {}

    @Override
    public void colisionarCon(Pared p) {}

}
