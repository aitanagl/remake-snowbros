package Juego;

import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import CapaLogica.AdaptadorPosicionPixel;
import CapaLogica.Commands.Command;
import CapaLogica.Commands.CommandCaminar;
import CapaLogica.Commands.CommandCaminarRelease;
import CapaLogica.Commands.CommandDisparar;
import CapaLogica.Commands.CommandDispararRelease;
import CapaLogica.Commands.CommandSaltar;
import CapaLogica.Commands.CommandSaltarRelease;
import CapaLogica.Commands.CommandWink;
import CapaLogica.Direccion;
import CapaLogica.Estados.Jugador.EstadoInvulnerableJugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import Helpers.SistemaFisica;
import Helpers.SistemaInput;
import Helpers.SistemaPowerUp;
import Helpers.TimerManager;
import Hilos.GameLoopThread;
import Interfaces.ControladorGrafica;
import Juego.Nivel.Nivel;
import Observers.ObserverHUD;
import Observers.ObserverNivel;
import Observers.ObserverNuevasEntidades;

public class Juego implements ControladorJuego, ObserverNuevasEntidades, ObserverNivel {

    private SistemaFisica sistemaFisica;
    private SistemaInput sistemaInput;
    private SistemaPowerUp sistemaPowerUp;
    
    private ControladorGrafica controladorGrafica;
    private ModoDeJuego modoJuego;
    private EstadoJuego estado;
    private Nivel nivelActual;
    private Jugador jugador;

    private float tiempoAcumulado = 0f;
    private int segundosTranscurridos = 0;
    private int tiempoLimiteNivel = 180; // 3 minutos por defecto
    private ObserverHUD observerHUD;
    private TimerManager timerManager;
    
    private AdaptadorPosicionPixel adaptador;
    
    private GameLoopThread gameLoop;
    
    private final Object lockActualizacion = new Object();
    
    public Juego(ControladorGrafica contgrafica) {
        System.out.println("Juego creado: " + this);
        this.controladorGrafica = contgrafica;
        this.estado = EstadoJuego.MENU_INICIAL;
        this.modoJuego = new ModoClasico();
        this.adaptador = new AdaptadorPosicionPixel();
     
        
        this.sistemaInput = new SistemaInput();
        this.sistemaInput.inicializarMapeos(
            crearMapeoPresionadas(),
            crearMapeoTypeadas(),
            crearMapeoSoltadas()
        );
        this.sistemaPowerUp = new SistemaPowerUp(0.4f, 0.9f, 45f, this);
    }

    public void configurar() {
        System.out.println("=== CONFIGURAR JUEGO ===");
        controladorGrafica.mostrarPantallaMenu();
        estado = EstadoJuego.MENU_INICIAL;
    }

    @Override
    public void iniciarPartida(String modo) {
        System.out.println("=== INICIANDO PARTIDA ===");
        if (nivelActual != null) {
            nivelActual.limpiarEntidades(); 
        }
        cargarNivel(1);
        controladorGrafica.mostrarPantallaJugable();
        controladorGrafica.registrarHUDJugador(jugador);
        controladorGrafica.registrarHUDNivel(nivelActual);
        
        estado = EstadoJuego.EN_CURSO;
        
        // === Inicializar y registrar timer ===
        timerManager = TimerManager.getInstance();
        controladorGrafica.registrarHUDTimer(timerManager);

        if(modo.equals("Contrarreloj")) {
            modoJuego = new ModoContrarreloj();
            timerManager.iniciarTimerCountdown(tiempoLimiteNivel);

            if (observerHUD != null) {
                observerHUD.setMostrarEfectosTimer(true);
            }
        } else {
            timerManager.iniciarTimerIncremental();
            
            if (observerHUD != null) {
                observerHUD.setMostrarEfectosTimer(false);
            }
            if(modo.equals("Supervivencia")) {
                modoJuego = new ModoSupervivencia();
            } else {
                modoJuego = new ModoClasico();
            }
        }
        
        if (gameLoop == null || !gameLoop.isEjecutando()) {
            gameLoop = new GameLoopThread(this);
            gameLoop.start();
        }
        
        System.out.println("Estado: EN_CURSO");
    }

   @Override
    public void actualizar(float deltaTime) {
        if (estado != EstadoJuego.EN_CURSO) return;
        
        // Actualizar temporizador
        actualizarTemporizador(deltaTime);
        
        // Lista de entidades a eliminar
        Set<EntidadJuego> entidadesAEliminar = new HashSet<>();
        
        synchronized (lockActualizacion) {
            if (jugador != null && jugador.getEstadoJugador() != null) {
                jugador.getEstadoJugador().actualizar();
            }
            
            if (nivelActual != null && nivelActual.obtenerMapeo() != null) {
                List<EntidadJuego> entidades = new ArrayList<>(
                    nivelActual.obtenerMapeo().obtenerTodasLasEntidades()
                );
                
                if(sistemaInput != null) {
                    sistemaInput.actualizar();
                }
                
                for (EntidadJuego entidad : entidades) {
                    if (entidad != null) {
                        if (!entidad.isActivo()) {
                            // Marcar para eliminación
                            entidadesAEliminar.add(entidad);
                        } else {
                            entidad.actualizar();
                        }
                    }
                }
            }
            
            if (sistemaFisica != null) {
                sistemaFisica.actualizar();
            }
            
            if (sistemaPowerUp != null) {
                sistemaPowerUp.actualizar(deltaTime);
            }
        }
        
        // Eliminar entidades inactivas
        for (EntidadJuego entidad : entidadesAEliminar) {
            nivelActual.eliminarEntidad(entidad);
            controladorGrafica.eliminarEntidad(entidad);
        }
    }
    
    // ==================== TEMPORIZADOR ====================
    
    private void actualizarTemporizador(float deltaTime) {
        tiempoAcumulado += deltaTime;
        
        // Cada vez que pasa un segundo
        if (tiempoAcumulado >= 1.0f) {
            tiempoAcumulado -= 1.0f;
            segundosTranscurridos++;
            
            // Calcular tiempo restante
            int tiempoRestante = tiempoLimiteNivel - segundosTranscurridos;
            
            // Notificar al HUD
            if (observerHUD != null) {
                observerHUD.actualizarTiempo(tiempoRestante);
            }
            
            // Verificar si se acabó el tiempo
            if (tiempoRestante <= 0) {
                manejarTiempoAgotado();
            }
        }
    }
    
    private void manejarTiempoAgotado() {
        System.out.println("¡Tiempo agotado!");
        // Quitar una vida al jugador
        if (jugador != null) {
            jugador.perderUnaVida();
            
            // Si todavía tiene vidas, reiniciar el nivel
            if (jugador.getVidas() > 0) {
                reiniciarNivelActual();
            } else {
                // Game Over
                finalizarPartida();
            }
        }
    }
    
    public void setTiempoLimite(int segundos) {
        this.tiempoLimiteNivel = segundos;
    }
    
    public void reiniciarTiempo() {
        this.segundosTranscurridos = 0;
        this.tiempoAcumulado = 0f;
        
        // Actualizar el HUD con el tiempo inicial
        if (observerHUD != null) {
            observerHUD.actualizarTiempo(tiempoLimiteNivel);
        }
    }
    
    public void agregarTiempo(int segundos) {
        // Para power-ups que dan tiempo extra
        segundosTranscurridos -= segundos;
        if (segundosTranscurridos < 0) {
            segundosTranscurridos = 0;
        }
        
        int tiempoRestante = tiempoLimiteNivel - segundosTranscurridos;
        if (observerHUD != null) {
            observerHUD.actualizarTiempo(tiempoRestante);
        }
    }
    
    public void setObserverHUD(ObserverHUD hud) {
        this.observerHUD = hud;
        // Inicializar con el tiempo límite
        if (hud != null) {
            hud.actualizarTiempo(tiempoLimiteNivel);
        }
    }
    
    private void reiniciarNivelActual() {
        System.out.println("=== REINICIANDO NIVEL ACTUAL ===");
        
        // Reiniciar tiempo
        reiniciarTiempo();
        
        // Reiniciar posición del jugador
        if (jugador != null) {
            jugador.cambiarEstadoJugador(new EstadoInvulnerableJugador());
        }
        
        // Recargar el nivel actual
        int numeroNivelActual = nivelActual.getNumeroNivel();
        desactivarEntidadesNivelActual();
        cargarNivel(numeroNivelActual);
        
        // Actualizar HUD
        controladorGrafica.registrarHUDJugador(jugador);
        controladorGrafica.registrarHUDNivel(nivelActual);
    }
    
    // ==================== GAME LOOP ====================
    
    @Override
    public void repintar() {
        if (controladorGrafica != null) {
            controladorGrafica.repintar();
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
        
        if (gameLoop != null && gameLoop.isEjecutando()) {
            gameLoop.detener();
        }
         if (nivelActual != null) {
            nivelActual.limpiarEntidades();
            System.out.println("ENTIDADES ELIMINADAS");
        }
        reiniciarTiempo();
        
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
            nivelActual.agregarObserverNuevasEntidades(this);
            nivelActual.agregarObserverNivel(this);
            
            if (jugador == null) {
                jugador = Jugador.getInstance();
            }
            
            jugador.setDisparoListener(nivelActual);
            sistemaFisica = new SistemaFisica(nivelActual);
            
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
                
                controladorGrafica.registrarEntidad(entidad);
                controladorGrafica.registrarSilueta(entidad);
                entidad.setMapeoPosiciones(nivelActual.obtenerMapeo());
                total++;
            }
        }
        
        System.out.println("Total de entidades registradas: " + total);
    }

    // ==================== INPUT ====================
    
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

    public SistemaInput getSistemaInput() {
        return sistemaInput;
    }

    // ==================== CONVERSIÓN ====================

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

    // ==================== GETTERS ====================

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

    @Override
    public void seleccionarModo(ModoDeJuego modo) {
        if (modo != null) {
            this.modoJuego = modo;
        }
    }

    @Override
    public void agregarEntidadNueva(EntidadJuego e) {
        synchronized (lockActualizacion) {
            if (e != null) {
                e.setMapeoPosiciones(nivelActual.obtenerMapeo());
                
                nivelActual.obtenerMapeo().agregarEntidad(e);

                controladorGrafica.registrarEntidad(e);
                controladorGrafica.registrarSilueta(e);
            }
        }
    }

    // ==================== MAPEOS ====================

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
        mapeo.put(KeyEvent.VK_A, new CommandCaminarRelease());
        mapeo.put(KeyEvent.VK_D, new CommandCaminarRelease());
        mapeo.put(KeyEvent.VK_W, new CommandSaltarRelease());
        mapeo.put(KeyEvent.VK_SPACE, new CommandDispararRelease());
        return mapeo;
    }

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

    @Override
    public void actualizarNumeroNivel(int numeroNivel) {
        System.out.println("==== NIVEL COMPLETADO ====");

        if (controladorGrafica != null) {
            controladorGrafica.mostrarTransicion(() -> {
                //desactivar entidades
                desactivarEntidadesNivelActual();

                //cargar nivel nuevo
                cargarNivel(numeroNivel);
                
                // Reiniciar tiempo para el nuevo nivel
                reiniciarTiempo();

                //registrar HUD y entidades del nuevo nivel
                controladorGrafica.registrarHUDJugador(jugador);
                controladorGrafica.registrarHUDNivel(nivelActual);
            });
        }
    }

    private void desactivarEntidadesNivelActual() {
        if (nivelActual != null && nivelActual.obtenerMapeo() != null) {
            List<EntidadJuego> entidades = new ArrayList<>(
                nivelActual.obtenerMapeo().obtenerTodasLasEntidades()
            );
            for(EntidadJuego entidad : entidades) {
                if(entidad != jugador) {
                    entidad.setActivo(false);
                }
            }
        }
    }
}