package Helpers;

import CapaLogica.Commands.Command;
import EntidadesJuego.Personaje.Jugador;
import java.awt.event.KeyEvent;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class SistemaInput {
    private Map<Integer, Command> mapeoPresionadas;
    private Map<Integer, Command> mapeoTypeadas;
    private Map<Integer, Command> mapeoSoltadas;
    private Set<Integer> teclasPresionadas;
    private Thread threadMovimiento;
    private volatile boolean ejecutando;

    public SistemaInput() {
        this.mapeoPresionadas = new HashMap<>();
        this.mapeoTypeadas = new HashMap<>();
        this.mapeoSoltadas = new HashMap<>();
        this.teclasPresionadas = new HashSet<>();
        iniciarThreadMovimiento();
    }

    public void inicializarMapeos(
        Map<Integer, Command> presionadas,
        Map<Integer, Command> typeadas,
        Map<Integer, Command> soltadas
    ) {
        this.mapeoPresionadas = presionadas;
        this.mapeoTypeadas = typeadas;
        this.mapeoSoltadas = soltadas;
    }

    private void iniciarThreadMovimiento() {
        ejecutando = true;
        threadMovimiento = new Thread(() -> {
            while (ejecutando) {
                try {
                    Thread.sleep(16); // ~60 FPS
                } catch (InterruptedException e) {
                    break;
                }
            }
        });
        threadMovimiento.setName("Thread-Input");
        threadMovimiento.setDaemon(true);
        threadMovimiento.start();
    }

    public void teclaPresionada(int keycode, Jugador jugador) {
        synchronized (teclasPresionadas) {
            teclasPresionadas.add(keycode);
        }
        Command cmd = mapeoPresionadas.get(keycode);
        if (cmd != null && jugador != null) {
            cmd.execute(jugador);
        }
    }

    public void teclaTypeada(int keycode, Jugador jugador) {
        Command cmd = mapeoTypeadas.get(keycode);
        if (cmd != null && jugador != null) {
            cmd.execute(jugador);
        }
    }

    public void teclaSoltada(int keycode, Jugador jugador) {
        synchronized (teclasPresionadas) {
            teclasPresionadas.remove(keycode);
        }
        Command cmd = mapeoSoltadas.get(keycode);
        if (cmd != null && jugador != null) {
            cmd.execute(jugador);
        }
    }

    public void detener() {
        ejecutando = false;
        if (threadMovimiento != null) {
            threadMovimiento.interrupt();
        }
    }
}