package Juego;

import CapaDatos.MapeoPosiciones;
import CapaLogica.AdaptadorPosicionPixel;
import CapaLogica.Direccion;
import CapaLogica.Commands.*;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Interfaces.ControladorGrafica;
import Juego.Nivel.Nivel;
import Observers.ObserverNuevasEntidades;

import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Juego implements ControladorJuego, ObserverNuevasEntidades {
    protected ModoDeJuego modoJuego;
    protected ControladorGrafica controladorGrafica;
    protected Map<Integer, Command> mapeoTeclasPresionadasYSusComandos;
    protected Map<Integer, Command> mapeoTeclasTypeadasYSusComandos;
    protected Map<Integer, Command> mapeoTeclasSoltadasYSusComandos;
    protected EstadoJuego estado;
    protected Jugador jugador;
    protected List<Enemigo> enemigos;
    protected List<Proyectil> proyectiles;
    protected List<PowerUp> powerUps;
    protected Nivel nivelActual;
    protected AdaptadorPosicionPixel adaptador;
    protected MapeoPosiciones mapeoposiPosiciones;
    
    // NUEVO: Thread y control para movimiento continuo
    protected Set<Integer> teclasPresionadas;
    protected Thread threadMovimiento;
    protected volatile boolean ejecutandoMovimiento;


    public Juego(ControladorGrafica contgrafica) {
        controladorGrafica = contgrafica;
        //jugador= new Jugador(); Resposabilidad de generador nivel
        enemigos = new ArrayList<>();
        proyectiles = new ArrayList<>();
        powerUps = new ArrayList<>();
        estado = EstadoJuego.MENU_INICIAL;
        modoJuego = new ModoClasico();
        inicializarMapeos();
        adaptador = new AdaptadorPosicionPixel();
        
        // Inicializar sistema de movimiento continuo
        teclasPresionadas = new HashSet<>();
        iniciarThreadMovimiento();
    }

    // NUEVO: Iniciar thread de movimiento continuo
    private void iniciarThreadMovimiento() {
        ejecutandoMovimiento = true;
        
        threadMovimiento = new Thread(() -> {
            while (ejecutandoMovimiento) {
                try {
                    Thread.sleep(16); // ~60 FPS (16ms entre frames)
                    
                    if (estado == EstadoJuego.EN_CURSO && jugador != null) {
                        javax.swing.SwingUtilities.invokeLater(() -> {
                            procesarMovimientoContinuo();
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

    // NUEVO: Detener thread de movimiento (para cuando se cierra el juego)
    public void detenerThreadMovimiento() {
        ejecutandoMovimiento = false;
        if (threadMovimiento != null && threadMovimiento.isAlive()) {
            threadMovimiento.interrupt();
        }
    }
    
    // NUEVO: Procesar teclas que deben ejecutarse continuamente
    private void procesarMovimientoContinuo() {
        synchronized (teclasPresionadas) {
            // Procesar movimiento horizontal
            if (teclasPresionadas.contains(KeyEvent.VK_A)) {
                new CommandCaminar(Direccion.IZQUIERDA).execute(jugador);
            } else if (teclasPresionadas.contains(KeyEvent.VK_D)) {
                new CommandCaminar(Direccion.DERECHA).execute(jugador);
            }
        }
    }

    private void inicializarMapeos() {
        inicializarMapeoPresionadas();
        inicializarMapeoTypeadas();
        inicializarMapeoSoltadas();
    }

    private void inicializarMapeoPresionadas() {
        mapeoTeclasPresionadasYSusComandos = new HashMap<>();

        mapeoTeclasPresionadasYSusComandos.put(KeyEvent.VK_A, new CommandCaminar(Direccion.IZQUIERDA));
        mapeoTeclasPresionadasYSusComandos.put(KeyEvent.VK_D, new CommandCaminar(Direccion.DERECHA));
        mapeoTeclasPresionadasYSusComandos.put(KeyEvent.VK_W, new CommandSaltar());
        mapeoTeclasPresionadasYSusComandos.put(KeyEvent.VK_SPACE, new CommandDisparar());
        
        //mapeoTeclasPresionadasYSusComandos.put(KeyEvent.VK_1, new CommandEmote());
        mapeoTeclasPresionadasYSusComandos.put(KeyEvent.VK_2, new CommandWink());
    }

    private void inicializarMapeoTypeadas() {
        mapeoTeclasTypeadasYSusComandos = new HashMap<>();
    }
    
    private void inicializarMapeoSoltadas() {
        mapeoTeclasSoltadasYSusComandos = new HashMap<>();

        mapeoTeclasSoltadasYSusComandos.put(KeyEvent.VK_A, new CommandRelease());
        mapeoTeclasSoltadasYSusComandos.put(KeyEvent.VK_D, new CommandRelease());
        mapeoTeclasSoltadasYSusComandos.put(KeyEvent.VK_SPACE, new CommandDispararRelease());
    }
    
    @Override
    public void iniciarPartida() {
        enemigos.clear();
        proyectiles.clear();
        powerUps.clear();
        cargarNivel(1);
        controladorGrafica.mostrarPantallaJugable();
        controladorGrafica.registrarHUDJugador(jugador);
        controladorGrafica.registrarHUDNivel(nivelActual);

        estado=EstadoJuego.EN_CURSO;
        //to-do
    }
   

    public void configurar(){
        controladorGrafica.mostrarPantallaMenu();
    }
    @Override
    public void actualizar(float deltaTime) {
    if(estado == EstadoJuego.EN_CURSO) {
        if (nivelActual != null && nivelActual.obtenerMapeo() != null) {
            List<EntidadJuego> todasEntidades = nivelActual.obtenerMapeo().obtenerTodasLasEntidades();
            
            List<EntidadJuego> entidadesACopiar = new ArrayList<>(todasEntidades);
            
            for (EntidadJuego entidad : entidadesACopiar) {
                if (entidad != null && entidad.isActivo()) {
                    entidad.actualizar();
                }
            }
        }
    }
}
        
        
    

    public void setMiJugador() { 
        jugador = Jugador.getInstance();
    }

    public ModoDeJuego getModoActual(){
        return modoJuego;
    }

    @Override
    public void pausar() {
        //TO DO
    }

    @Override
    public void reanudar() {
        //TO DO
    }

    @Override
    public void finalizarPartida() {
        detenerThreadMovimiento();
        //TO DO
    }


    public void seleccionarModo(ModoDeJuego modo) {
        modoJuego=modo;
    }

    public void seleccionarDominio() {
        //TO DO
    } 

    @Override
    public void teclaPresionada(int keycode) {
        if(jugador == null) {
            setMiJugador();
        }
        
        // Agregar al set de teclas presionadas (thread-safe)
        synchronized (teclasPresionadas) {
            teclasPresionadas.add(keycode);
        }
        
        // Ejecutar comando inmediato (solo una vez al presionar)
        Command comando = mapeoTeclasPresionadasYSusComandos.get(keycode);
        if(comando != null) {
            comando.execute(jugador);
        }
    }

    public void teclaTypeada(int keycode) {
        Command comando = mapeoTeclasTypeadasYSusComandos.get(keycode);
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
        
        Command comando = mapeoTeclasSoltadasYSusComandos.get(keycode);
        if(comando != null) {
            comando.execute(jugador);
        }
    }

    @Override
    
    public void cargarNivel(int numero) {
        System.out.println("=== CARGAR NIVEL ===");
        System.out.println("modoJuego: " + modoJuego);
        if (modoJuego != null)
            System.out.println("modoJuego.cargarNivel -> " + modoJuego.getClass().getSimpleName());

        Nivel aux = null;
        try {
            aux =  modoJuego.cargarNivel(numero);
            System.out.println("nivel devuelto: " + aux);
        } catch (Exception e) {
            e.printStackTrace();
        }

        nivelActual = aux;
        if (nivelActual == null) {
            System.err.println("nivelActual es NULL -> no se cargó correctamente el nivel");
            return;
        }
        nivelActual.agregarObserverNuevasEntidades(this);
        if (jugador == null) {
        setMiJugador();
    }
        jugador.setDisparoListener(nivelActual);
        cargarEntidadesDelModo();
    
    }


    @Override
    public float convertirXLogicaAGrafica(float posLogica) {
        return adaptador.transformar_xAGrafica(posLogica);
    }

    @Override
    public float convertirXGraficaALogica(float posGrafica) {
        return adaptador.transformar_xALogica(posGrafica);
    }
    public float convertirYGraficaALogica(float posGrafica){
        return adaptador.transformar_yALogica(posGrafica);
    }
    public float convertirYLogicaAGrafica(float posLogica){
        return adaptador.transformar_yAGrafica(posLogica);
    }

    

    @Override
    public EstadoJuego obtenerEstadoJuego() {
       return estado; 
    }

    @Override
    public float[] obtenerPosicionJugador() {
        Jugador jugador=Jugador.getInstance();
        float[] pos= new float[2];
        pos[0]=jugador.getPosX();
        pos[1]=jugador.getPosY();
        return pos;
        
    }

    @Override
    public List<Enemigo> obtenerEnemigos() {
        return modoJuego.obtenerEnemigosNivelActual();
    }
    
    @Override
    public int obtenerNivelActual() {
        return modoJuego.getNumeroNivelActual(); 
    }


    private void cargarEntidadesDelModo() {
            System.out.println("==== CARGANDO ENTIDADES DEL MODO ====");
        if (nivelActual == null) {
            System.err.println("nivelActual es NULL");
            return;
        }
        if (nivelActual.obtenerMapeo() == null) {
            System.err.println("Mapeo de nivel es NULL");
            return;
        }
        if (nivelActual.obtenerMapeo().obtenerTodasLasEntidades() == null) {
            System.err.println("La lista de entidades del mapeo es NULL");
            return;
        }

        int total = 0;
        for (EntidadJuego entidad : nivelActual.obtenerMapeo().obtenerTodasLasEntidades()) {
            
            if (entidad == null) {
                System.err.println("Entidad nula detectada");
                continue;
            }
            //aca llega como 0
            float x= entidad.getPosX();
            float y= entidad.getPosY();
            System.out.println("Registrando entidad: " + entidad.getClass().getSimpleName()  +
                                " pos=(" + x + "," + y + ")");
            controladorGrafica.registrarEntidad(entidad);
            controladorGrafica.registrarSilueta(entidad);
            entidad.setMapeoPosiciones(nivelActual.obtenerMapeo());
            total++;
            }
        
        System.out.println("Total de entidades registradas: " + total);
        nivelActual.obtenerMapeo().imprimirEstadoGrid();
    }

    @Override
    public List<PowerUp> obtenerPowerUps() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'obtenerPowerUps'");
    }

    @Override
    public int obtenerVidasJugador() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'obtenerVidasJugador'");
    }

    @Override
    public int obtenerPuntuacion() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'obtenerPuntuacion'");
    }

    @Override
    public void agregarEntidadNueva(EntidadJuego e) {
        System.out.println("DEBUG: agregarEntidadNueva - " + e.getClass().getSimpleName());
        controladorGrafica.registrarEntidad(e);
    }
}