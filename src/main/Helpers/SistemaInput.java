package Helpers;

import CapaLogica.Commands.Command;
import EntidadesJuego.Personaje.Jugador;
import java.awt.event.KeyEvent;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import Juego.EstadoJuego;
import CapaLogica.Commands.CommandCaminar;
import CapaLogica.Direccion;

public class SistemaInput {
    private Map<Integer, Command> mapeoPresionadas;
    private Map<Integer, Command> mapeoTypeadas;
    private Map<Integer, Command> mapeoSoltadas;
    protected EstadoJuego estado;
    private Set<Integer> teclasPresionadas;
    private Thread threadMovimiento;
    private Jugador jugador;

    public SistemaInput() {
        this.mapeoPresionadas = new HashMap<>();
        this.mapeoTypeadas = new HashMap<>();
        this.mapeoSoltadas = new HashMap<>();
        this.teclasPresionadas = new HashSet<>();
        setMiJugador();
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
    
    // NUEVO: Procesar teclas que deben ejecutarse continuamente
    public void procesarMovimientoContinuo() {
        synchronized (teclasPresionadas) {
            // Procesar movimiento horizontal
            if (teclasPresionadas.contains(KeyEvent.VK_A)) {
                new CommandCaminar(Direccion.IZQUIERDA).execute(jugador);
            } else if (teclasPresionadas.contains(KeyEvent.VK_D)) {
                new CommandCaminar(Direccion.DERECHA).execute(jugador);
            }
        }
    }

    public void teclaPresionada(int keycode) {
        if(jugador == null) {
            setMiJugador();
        }
        
        // Agregar al set de teclas presionadas (thread-safe)
        synchronized (teclasPresionadas) {
            teclasPresionadas.add(keycode);
        }
        
        // Ejecutar comando inmediato (solo una vez al presionar)
        Command comando = mapeoPresionadas.get(keycode);
        if(comando != null) {
            comando.execute(jugador);
        }
    }

    public void teclaTypeada(int keycode) {
        Command comando = mapeoTypeadas.get(keycode);
        if(jugador==null) {setMiJugador();}

        if(comando!=null) {
            comando.execute(jugador);
        }
    }

    public void teclaSoltada(int keycode) {
        // Remover del set de teclas presionadas (thread-safe)
        synchronized (teclasPresionadas) {
            teclasPresionadas.remove(keycode);
        }
        
        if(jugador == null) {
            setMiJugador();
        }
        
        Command comando = mapeoSoltadas.get(keycode);
        if(comando != null) {
            comando.execute(jugador);
        }
    }

    public void setMiJugador() { 
        jugador = Jugador.getInstance();
    }
}
