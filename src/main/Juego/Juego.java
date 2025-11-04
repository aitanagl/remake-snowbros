package Juego;

import CapaLogica.AdaptadorPosicionPixel;
import CapaLogica.Commands.*;
import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.PowerUp;
import Helpers.SistemaFisica;
import Helpers.SistemaInput;
import Helpers.SistemaPowerUp;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import Interfaces.ControladorGrafica;
import Juego.Nivel.Nivel;
import Observers.ObserverNuevasEntidades;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controlador principal del juego
 * Responsabilidad: ORQUESTAR los sistemas
 */
public class Juego implements ControladorJuego, ObserverNuevasEntidades {

    private SistemaFisica sistemaFisica;
    private SistemaInput sistemaInput;
    private SistemaPowerUp sistemaPowerUp;
    
    private ControladorGrafica controladorGrafica;
    private ModoDeJuego modoJuego;
    private EstadoJuego estado;
    private Nivel nivelActual;
    private Jugador jugador;
    private Thread threadMovimiento;
    private volatile boolean ejecutando;
    
    private AdaptadorPosicionPixel adaptador;
    
    public Juego(ControladorGrafica contgrafica) {
        this.controladorGrafica = contgrafica;
        this.estado = EstadoJuego.MENU_INICIAL;
        this.modoJuego = new ModoClasico();
        this.adaptador = new AdaptadorPosicionPixel();
        iniciarThreadMovimiento();
        
        // Inicializar sistemas
        this.sistemaInput = new SistemaInput();
        this.sistemaInput.inicializarMapeos(
            crearMapeoPresionadas(),
            crearMapeoTypeadas(),
            crearMapeoSoltadas()
        );
        this.sistemaPowerUp = new SistemaPowerUp(0.4f);
    }

    // ==================== MÉTODOS PRINCIPALES ====================

    public void configurar() {
        System.out.println("=== CONFIGURAR JUEGO ===");
        controladorGrafica.mostrarPantallaMenu();
        estado = EstadoJuego.MENU_INICIAL;
    }

    @Override
    public void iniciarPartida() {
        System.out.println("=== INICIANDO PARTIDA ===");
        cargarNivel(1);
        controladorGrafica.mostrarPantallaJugable();
        controladorGrafica.registrarHUDJugador(jugador);
        controladorGrafica.registrarHUDNivel(nivelActual);
        estado = EstadoJuego.EN_CURSO;
        System.out.println("Estado: EN_CURSO");
    }

    @Override
    public void actualizar(float deltaTime) {
        if (estado != EstadoJuego.EN_CURSO) return;
        
        if (sistemaFisica != null) {
            sistemaFisica.actualizar();
        }

        if (jugador != null && jugador.getEstadoJugador() != null) {
        jugador.getEstadoJugador().actualizar();
        }

        if (sistemaPowerUp != null) {
            sistemaPowerUp.actualizar();
            sistemaPowerUp.verificarColisiones(jugador);
        }
        
    }

    @Override
    public void pausar() {
        if (estado == EstadoJuego.EN_CURSO) {
            estado = EstadoJuego.PAUSADO;
            System.out.println("Juego pausado");
        }
    }

    @Override
    public void reanudar() {
        if (estado == EstadoJuego.PAUSADO) {
            estado = EstadoJuego.EN_CURSO;
            System.out.println("Juego reanudado");
        }
    }

    @Override
    public void finalizarPartida() {
        System.out.println("=== FINALIZANDO PARTIDA ===");
        detenerThreadMovimiento();
        estado = EstadoJuego.MENU_INICIAL;
        nivelActual = null;
        jugador = null;
        sistemaFisica = null;
    }

    @Override
    public void cargarNivel(int numero) {
        System.out.println("=== CARGAR NIVEL " + numero + " ===");
        System.out.println("Modo de juego: " + modoJuego.getClass().getSimpleName());

        try {
            nivelActual = modoJuego.cargarNivel(numero);
            
            if (nivelActual == null) {
                System.err.println("ERROR: nivelActual es NULL");
                return;
            }
            
            System.out.println("Nivel cargado exitosamente");
            
            // Agregar observer de nuevas entidades
            nivelActual.agregarObserverNuevasEntidades(this);
            
            // Obtener o crear jugador
            if (jugador == null) {
                jugador = Jugador.getInstance();
            }
            
            // Conectar jugador con nivel
            jugador.setDisparoListener(nivelActual);
            
            // ✅ INICIALIZAR SISTEMA DE FÍSICA CON EL NUEVO NIVEL
            sistemaFisica = new SistemaFisica(nivelActual);
            
            // Cargar entidades en la GUI
            cargarEntidadesDelModo();
            
        } catch (Exception e) {
            System.err.println("ERROR al cargar nivel: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void cargarEntidadesDelModo() {
        System.out.println("==== CARGANDO ENTIDADES DEL MODO ====");
        
        if (nivelActual == null || nivelActual.obtenerMapeo() == null) {
            System.err.println("ERROR: Nivel o mapeo nulo");
            return;
        }

        List<EntidadJuego> entidades = nivelActual.obtenerMapeo().obtenerTodasLasEntidades();
        int total = 0;
        
        for (EntidadJuego entidad : entidades) {
            if (entidad != null) {
                float x = entidad.getPosX();
                float y = entidad.getPosY();
                System.out.println("Registrando: " + entidad.getClass().getSimpleName() + " en (" + x + ", " + y + ")");
                
                controladorGrafica.registrarEntidad(entidad);
                controladorGrafica.registrarSilueta(entidad);
                entidad.setMapeoPosiciones(nivelActual.obtenerMapeo());
                total++;
            }
        }
        
        System.out.println("Total de entidades registradas: " + total);
    }

    // ==================== MÉTODOS DE INPUT ====================

    @Override
    public void teclaPresionada(int keycode) {
        if (jugador == null) {
            jugador = Jugador.getInstance();
        }
        sistemaInput.teclaPresionada(keycode);
    }

    @Override
    public void teclaTypeada(int keycode) {
        if (jugador == null) {
            jugador = Jugador.getInstance();
        }
        sistemaInput.teclaTypeada(keycode);
    }

    @Override
    public void teclaSoltada(int keycode) {
        if (jugador == null) {
            jugador = Jugador.getInstance();
        }
        sistemaInput.teclaSoltada(keycode);
    }

    // ==================== MÉTODOS DE CONVERSIÓN ====================

    @Override
    public float convertirXLogicaAGrafica(float posLogica) {
        return adaptador.transformar_xAGrafica(posLogica);
    }

    @Override
    public float convertirYLogicaAGrafica(float posLogica) {
        return adaptador.transformar_yAGrafica(posLogica);
    }

    @Override
    public float convertirXGraficaALogica(float posGrafica) {
        return adaptador.transformar_xALogica(posGrafica);
    }

    @Override
    public float convertirYGraficaALogica(float posGrafica) {
        return adaptador.transformar_yALogica(posGrafica);
    }

    // ==================== MÉTODOS DE OBTENCIÓN DE DATOS ====================

    @Override
    public EstadoJuego obtenerEstadoJuego() {
        return estado;
    }

    @Override
    public float[] obtenerPosicionJugador() {
        if (jugador == null) {
            return new float[]{0, 0};
        }
        return new float[]{jugador.getPosX(), jugador.getPosY()};
    }

    @Override
    public List<Enemigo> obtenerEnemigos() {
        if (modoJuego == null) {
            return new ArrayList<>();
        }
        return modoJuego.obtenerEnemigosNivelActual();
    }

    @Override
    public List<PowerUp> obtenerPowerUps() {
        if (sistemaPowerUp == null) {
            return new ArrayList<>();
        }
        return sistemaPowerUp.obtenerPowerUps();
    }

    @Override
    public int obtenerVidasJugador() {
        if (jugador == null) {
            return 0;
        }
        return jugador.getVidas();
    }

    @Override
    public int obtenerPuntuacion() {
        if (jugador == null) {
            return 0;
        }
        return jugador.getPuntaje();
    }

    @Override
    public int obtenerNivelActual() {
        if (modoJuego == null) {
            return 0;
        }
        return modoJuego.getNumeroNivelActual();
    }

    // ==================== MODO DE JUEGO ====================

    @Override
    public void seleccionarModo(ModoDeJuego modo) {
        if (modo != null) {
            this.modoJuego = modo;
            System.out.println("Modo seleccionado: " + modo.getClass().getSimpleName());
        }
    }

    // ==================== OBSERVER NUEVAS ENT ====================

    @Override
    public void agregarEntidadNueva(EntidadJuego e) {
        if (e != null) {
            System.out.println("DEBUG: agregarEntidadNueva - " + e.getClass().getSimpleName());
            controladorGrafica.registrarEntidad(e);
            controladorGrafica.registrarSilueta(e);
            e.setMapeoPosiciones(nivelActual.obtenerMapeo());
        }
    }

    // ==================== MAPEOS DE COMANDOS ====================

    private Map<Integer, Command> crearMapeoPresionadas() {
        Map<Integer, Command> mapeo = new HashMap<>();
        mapeo.put(KeyEvent.VK_A, new CommandCaminar(Direccion.IZQUIERDA));
        mapeo.put(KeyEvent.VK_D, new CommandCaminar(Direccion.DERECHA));
        mapeo.put(KeyEvent.VK_W, new CommandSaltar());
        mapeo.put(KeyEvent.VK_SPACE, new CommandDisparar());
        mapeo.put(KeyEvent.VK_2, new CommandWink());
        return mapeo;
    }

    private Map<Integer, Command> crearMapeoTypeadas() {
        return new HashMap<>();
    }

    private Map<Integer, Command> crearMapeoSoltadas() {
        Map<Integer, Command> mapeo = new HashMap<>();
        mapeo.put(KeyEvent.VK_A, new CommandRelease());
        mapeo.put(KeyEvent.VK_D, new CommandRelease());
        mapeo.put(KeyEvent.VK_SPACE, new CommandDispararRelease());
        return mapeo;
    }

    private void iniciarThreadMovimiento() {
        ejecutando = true;
        
        threadMovimiento = new Thread(() -> {
            while (ejecutando) {
                try {
                    Thread.sleep(16); // ~60 FPS (16ms entre frames)
                    
                    if (estado == EstadoJuego.EN_CURSO && jugador != null) {
                        javax.swing.SwingUtilities.invokeLater(() -> {
                            sistemaInput.procesarMovimientoContinuo();
                        });
                    }
                    
                } catch (InterruptedException e) {
                    System.out.println("Thread de movimiento interrumpido");
                    break;
                }
            }
        });
        
        threadMovimiento.setName("Thread-MovimientoContinuo");
        threadMovimiento.start();
    }

    public void detenerThreadMovimiento() {
        ejecutando = false;
        if (threadMovimiento != null && threadMovimiento.isAlive()) {
            threadMovimiento.interrupt();
        }
    }

    // ==================== GETTERS ADICIONALES ====================

    public Jugador getJugador() {
        return jugador;
    }

    public Nivel getNivelActual() {
        return nivelActual;
    }

    public ModoDeJuego getModoJuego() {
        return modoJuego;
    }

    public SistemaFisica getSistemaFisica() {
        return sistemaFisica;
    }

    public SistemaPowerUp getSistemaPowerUp() {
        return sistemaPowerUp;
    }
}