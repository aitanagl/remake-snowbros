package Juego;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import CapaDatos.MapeoPosiciones;
import CapaLogica.AdaptadorPosicionPixel;
import CapaLogica.Commands.Command;
import CapaLogica.Commands.CommandCaminar;
import CapaLogica.Commands.CommandDisparar;
import CapaLogica.Commands.CommandDispararRelease;
import CapaLogica.Commands.CommandRelease;
import CapaLogica.Commands.CommandSaltar;
import CapaLogica.Commands.CommandWink;
import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Hilos.GameLoopThread;
import Interfaces.ControladorGrafica;
import Juego.Nivel.Nivel;
import Observers.ObserverNuevasEntidades;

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

    private GameLoopThread gameLoop;
    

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
        if(gameLoop==null || !gameLoop.isEjecutando()){
            gameLoop= new GameLoopThread(this);
            gameLoop.start();
        }

        estado=EstadoJuego.EN_CURSO;
        //to-do
    }
   

    public void configurar(){
        controladorGrafica.mostrarPantallaMenu();
    }
    @Override
    public void actualizar(float deltaTime) {
    
        if(estado != EstadoJuego.EN_CURSO) return;
        if(jugador!=null && jugador.getEstadoActual()!=null){
            jugador.getEstadoActual().actualizar();
        }

            // Actualizar todas las entidades del nivel
            if (nivelActual != null && nivelActual.obtenerMapeo() != null) {
                List<EntidadJuego> todasEntidades = nivelActual.obtenerMapeo().obtenerTodasLasEntidades();
                
                // Crear una copia para evitar ConcurrentModificationException
                List<EntidadJuego> entidadesACopiar = new ArrayList<>(todasEntidades);
                
                // Actualizar cada entidad
                for (EntidadJuego entidad : entidadesACopiar) {
                    if (entidad != null && entidad.isActivo()) {
                        entidad.actualizar();
                    }
                }
                limpiarEntidadesInactivas(entidadesACopiar);
            }
    
    }
    public void limpiarEntidadesInactivas(List<EntidadJuego> entidades){
        for(EntidadJuego entidad: entidades){
            if(entidad!=null && !entidad.isActivo()){
                if(nivelActual!=null && nivelActual.obtenerMapeo()!=null){
                    nivelActual.obtenerMapeo().eliminarEntidad(entidad);
                }
            }
            if(controladorGrafica!=null){
                controladorGrafica.eliminarEntidad(entidad);
            }
        }
    }
        
        
    

    public void setMiJugador() { 
        jugador = Jugador.getInstance();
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
        if(gameLoop!=null && gameLoop.isEjecutando()){
            gameLoop.detener();
        }
        estado=EstadoJuego.MENU_INICIAL;
        nivelActual=null;
        jugador=null;
    }


    public void seleccionarModo(ModoDeJuego modo) {
        modoJuego=modo;
    }

    public void seleccionarDominio() {
        //TO DO
    } 

    @Override
    public void teclaPresionada(int keycode) {
        Command comando = mapeoTeclasPresionadasYSusComandos.get(keycode);
        if(jugador==null) {setMiJugador();}

        if(comando!=null) {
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
        Command comando = mapeoTeclasSoltadasYSusComandos.get(keycode);
        if(jugador==null) {setMiJugador();}

        if(comando!=null) {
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
        System.out.println("DEBUG: agregarEntidadNueva llamado con " + e.getClass().getSimpleName());
        System.out.println("DEBUG: Sprite actual: " + (e.getSpriteActual() != null ? "OK" : "NULL"));
        System.out.println("DEBUG: Posición: (" + e.getPosX() + ", " + e.getPosY() + ")");
    
        // Registrar gráficamente
        controladorGrafica.registrarEntidad(e);
    }
    @Override
    public void repintar() {
        if (controladorGrafica != null) {
            controladorGrafica.repintar();
        }
    }
}