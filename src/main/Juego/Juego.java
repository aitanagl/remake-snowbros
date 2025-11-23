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
import Helpers.SoundManager;
import Helpers.TimerManager;
import Hilos.GameLoopThread;
import Interfaces.ControladorGrafica;
import Interfaces.GestorCondicionesNivel;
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
    public void reiniciarGameLoopThread() {
        System.out.println("=== REINICIANDO GAMELOOP THREAD ===");
        
        detenerGameLoopThread();
        
        iniciarGameLoopThread();
        
    }

    public void iniciarGameLoopThread() {
        if (gameLoop == null || !gameLoop.isEjecutando()) {
            gameLoop = new GameLoopThread(this);
            gameLoop.start();
        }
    }

    public void detenerGameLoopThread() {
        if (gameLoop != null && gameLoop.isEjecutando()) {
            gameLoop.detener();
        }
    }



    @Override
    public void iniciarPartida(String modo) {
        sistemaInput.setMiJugador();
        System.out.println("=== INICIANDO PARTIDA ===");

        desactivarEntidadesNivelActual();
        
        // PRIMERO crear el modo de juego
        if(modo.equals("Contrarreloj")) {
            modoJuego = new ModoContrarreloj();
        } else if(modo.equals("Supervivencia")) {
            modoJuego = new ModoSupervivencia();
        } else {
            modoJuego = new ModoClasico();
        }

        // LUEGO cargar el nivel
        cargarNivel(1);

        if(modo.equals("Supervivencia"))
            modoJuego.iniciar(nivelActual);
        
        controladorGrafica.mostrarPantallaJugable();
        controladorGrafica.registrarHUDJugador(jugador);
        controladorGrafica.registrarHUDNivel(nivelActual);
        
        estado = EstadoJuego.EN_CURSO;
        
        // === Inicializar y registrar timer ===
        timerManager = TimerManager.getInstance();
        controladorGrafica.registrarHUDTimer(timerManager);

        if(modo.equals("Contrarreloj")) {
            ModoContrarreloj modoContra = (ModoContrarreloj) modoJuego;
            modoContra.reiniciarFlags();
            timerManager.iniciarTimerCountdown(modoContra.getTiempoLimite());

            if (observerHUD != null) {
                observerHUD.setMostrarEfectosTimer(true);
            }
        } else {
            timerManager.iniciarTimerIncremental();
            
            if (observerHUD != null) {
                observerHUD.setMostrarEfectosTimer(false);
            }
        }
        
        iniciarGameLoopThread();
        
        System.out.println("Estado: EN_CURSO");
    }

   @Override
    public void actualizar(float deltaTime) {
        if (estado != EstadoJuego.EN_CURSO) return;
        
        // Lista de entidades a eliminar
        Set<EntidadJuego> entidadesAEliminar = new HashSet<>();
        
        synchronized (lockActualizacion) {
            if (jugador != null && jugador.getEstadoJugador() != null) {
                jugador.actualizar(deltaTime);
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
                            entidad.actualizar(deltaTime);
                        }
                    }
                }
            }
            
            if (sistemaFisica != null) {
                sistemaFisica.actualizar();
            }

            if (nivelActual != null) {
                nivelActual.actualizar(deltaTime);
            }
            
            if (sistemaPowerUp != null) {
                sistemaPowerUp.actualizar(deltaTime);
            }

            // Verificar condiciones del modo de juego
            if(modoJuego != null) {
                modoJuego.actualizar(deltaTime);
                GestorCondicionesNivel gestor = (GestorCondicionesNivel) modoJuego;
                
                // Actualizar tiempo (solo para informar al modo, TimerManager ya gestiona el countdown)
                if(timerManager != null && timerManager.isActivo()) {
                    gestor.onTiempoActualizado(timerManager.getSegundosTranscurridos());
                }
                
                // Actualizar puntaje
                if(jugador != null) {
                    gestor.onPuntajeActualizado(jugador.getPuntaje());
                }

                // Verificar fin de partida
                if(gestor.debeTerminarPartida()) {
                    finalizarPartida();
                    return;
                }
            }
        }
        
        // Eliminar entidades inactivas
        for (EntidadJuego entidad : entidadesAEliminar) {
            entidad.setOpacidadSilueta(0f);
            nivelActual.eliminarEntidad(entidad);
            controladorGrafica.eliminarEntidad(entidad);
        }
    }
    
    // ==================== TEMPORIZADOR ====================
    public void setObserverHUD(ObserverHUD hud) {
        this.observerHUD = hud;
        // ELIMINAR la inicialización de tiempo, lo maneja TimerManager
    }
    
    private void reiniciarNivelActual() {
        System.out.println("=== REINICIANDO NIVEL ACTUAL ===");
        
        // CAMBIAR: Usar TimerManager para reiniciar tiempo
        if (timerManager != null) {
            timerManager.reiniciar();
        }
        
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

        
        SoundManager.stopSound("musicanivel");
        
        // IMPORTANTE: Detener el timer PRIMERO
        if (timerManager != null) {
            timerManager.detenerTimer();
            timerManager = null;
        }

        detenerGameLoopThread();
        
        
        if (nivelActual != null) {
            nivelActual.limpiarEntidades();
            System.out.println("ENTIDADES ELIMINADAS");
        }
        
        // Resetear estado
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
            if(nivelActual!=null){
                desactivarEntidadesNivelActual();
            }
            
            nivelActual = modoJuego.cargarNivel(numero);
            
            if (nivelActual == null) {
                System.err.println("ERROR: nivelActual es NULL");
                return;
            }
            
            System.out.println("Nivel cargado exitosamente");
            nivelActual.agregarObserverNuevasEntidades(this);
            nivelActual.agregarObserverNivel(this);
            
            // AGREGAR: Registrar el nivel en el modo
            if(modoJuego != null) {
                modoJuego.setNivelActual(nivelActual);
            }
            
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
@Override
    public void actualizarNumeroNivel(int numeroNivel) {
        System.out.println("==== NIVEL COMPLETADO ====");

        if(numeroNivel>4) {
            controladorGrafica.juegoTerminado(jugador);
        }

        else
        if (controladorGrafica != null) {
            controladorGrafica.mostrarTransicion(() -> {

                if (sistemaInput != null) {
                    sistemaInput.resetearEstado(); 
                }
                controladorGrafica.limpiarPanelJugable();
                
               
                controladorGrafica.mostrarPantallaJugable();
                getJugador().resetEstadoFisico();

                desactivarEntidadesNivelActual();

                cargarNivel(numeroNivel);

                reproduccionDistintasMusicas(numeroNivel);
                
                if (timerManager != null) {
                    timerManager.reiniciar();
                }
                controladorGrafica.registrarHUDTimer(timerManager);
                controladorGrafica.registrarHUDJugador(jugador);
                controladorGrafica.registrarHUDNivel(nivelActual);
            });
        }
    }

    private void reproduccionDistintasMusicas(int numeronivel) {
        SoundManager.stopAll();
        if(numeronivel==1 || numeronivel ==3) {
            SoundManager.playSound("musicanivel", "musicanivelclasico.wav");
        }
        else if(numeronivel==2) {
            SoundManager.playSound("mogheramusic", "mogheramusic.wav");
        }
        else if(numeronivel==4) {
            SoundManager.playSound("kamakichimusic", "kamakichimusic.wav");
        }
    }
 
    public void desactivarEntidadesNivelActual() {
        if (nivelActual != null && nivelActual.obtenerMapeo() != null) {
            List<EntidadJuego> entidades = new ArrayList<>(
                nivelActual.obtenerMapeo().obtenerTodasLasEntidades()
            );
            for(EntidadJuego entidad : entidades) {
                if(entidad != jugador) {
                    entidad.setActivo(false);
                    entidad.setOpacidadSilueta(0);
                }
            }
        }
    }
    public void cargarNivelSolicitadoPorModo() {
        int interno = modoJuego.getNivelInterno();
        cargarNivel(interno);   
    }

    private void cargarEntidadesDelModo() {
        System.out.println("==== CARGANDO ENTIDADES DEL MODO ====");
        
        if (nivelActual == null || nivelActual.obtenerMapeo() == null) {
            System.err.println("ERROR: Nivel o mapeo nulo");
            return;
        }

        List<EntidadJuego> entidades = nivelActual.obtenerMapeo().obtenerTodasLasEntidades();
        
        for (EntidadJuego entidad : entidades) {
            if (entidad != null) {
                float x = entidad.getPosX();
                float y = entidad.getPosY();
                
                controladorGrafica.registrarSilueta(entidad); //esto YA registra entidad tambien

                entidad.setMapeoPosiciones(nivelActual.obtenerMapeo());
            }
        }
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

    public ModoDeJuego getModoDeJuego() {
        return modoJuego;
    }

    
}