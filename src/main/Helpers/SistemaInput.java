package Helpers;

import CapaLogica.Commands.Command;
import EntidadesJuego.Personaje.Jugador;
import java.awt.event.KeyEvent;
import java.util.Collections;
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
    private final Set<Integer> teclasPresionadas = Collections.synchronizedSet(new HashSet<>());
    private Jugador jugador;

    public SistemaInput() {
    System.out.println("SistemaInput creado: " + this);
    this.mapeoPresionadas = new HashMap<>();
    this.mapeoTypeadas = new HashMap<>();
    this.mapeoSoltadas = new HashMap<>();
    
    setMiJugador();
}

public synchronized void actualizar() {
    if (jugador == null) setMiJugador();

    //System.out.println("actualizar | this=" + this + " | tamaño=" + teclasPresionadas.size());

    for (int key : teclasPresionadas) {
        Command cmd = mapeoPresionadas.get(key);
        if (cmd != null) {
            cmd.execute(jugador);
            //System.out.println("ejecutar comando " + cmd);
        }
    }
}

public synchronized void teclaPresionada(int keycode) {
    //System.out.println("tecla presionada: " + keycode + " | this=" + this);
    if (jugador == null) setMiJugador();
    if (mapeoPresionadas.containsKey(keycode)) {
        teclasPresionadas.add(keycode);
            //System.err.println("PRESIONADA agregue key: " + keycode);
    }
}

public synchronized void teclaSoltada(int keycode) {
    //System.out.println("tecla soltada: " + keycode);
    if (jugador == null) setMiJugador();

    // Ejecutar comando de "soltar"
    Command comando = mapeoSoltadas.get(keycode);
    if (comando != null) {
        comando.execute(jugador);
    }

    // Quitar tecla de la lista
    if (teclasPresionadas.remove(keycode)) {
        //System.err.println("removi tecla: " + keycode);
    }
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

    public void teclaTypeada(int keycode) {
        Command comando = mapeoTypeadas.get(keycode);
        if(jugador==null) {setMiJugador();}

        if(comando!=null) {
            comando.execute(jugador);
        }
    }

    public void setMiJugador() { 
        jugador = Jugador.getInstance();
    }
}