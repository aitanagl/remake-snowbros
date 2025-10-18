package Juego;
import capa_vista.ControladorGrafico;
import entidades_juego.Personaje.Enemigo.Enemigo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.awt.event.KeyEvent;

import capa_logica.Direccion;
import capa_logica.commands.*;
import entidades_juego.Personaje.Jugador;
import entidades_juego.PowerUp.PowerUp;
import entidades_juego.Personaje.Proyectil;
import entidades_juego.Personaje.Enemigo.EstadoEnemigo;

public class Juego implements ControladorJuego {
//ATRIBUTOS
    protected ModoDeJuego modoJuego;
    protected ControladorGrafico controladorGrafico;
    protected Map<Integer, Command> mapeoTeclasAceptadasYSusComandos;
    protected EstadoJuego estado;
    protected Jugador jugador;
    protected List<EstadoEnemigo> enemigos;
    protected List<Proyectil> proyectiles;
    protected List<PowerUp> powerUps;
// ===== CONSTANTES DE CONVERSIÓN =====
    public static final float ANCHO_LOGICO = 320.0f;
    public static final float ALTO_LOGICO = 240.0f;
    public static final float ANCHO_GRAFICO = 960.0f;
    public static final float ALTO_GRAFICO = 720.0f;
    
    private static final float ESCALA_X = ANCHO_GRAFICO / ANCHO_LOGICO;  // 3.0
    private static final float ESCALA_Y = ALTO_GRAFICO / ALTO_LOGICO;    // 3.0

//CONSTRUCTOR
    public Juego() {
        
        jugador=new Jugador();
        enemigos=new ArrayList<>();
        proyectiles=new ArrayList<>();
        powerUps= new ArrayList<>();
        estado=EstadoJuego.MENU_INICIAL;
        modoJuego=null;
        mapeoTeclasAceptadasYSusComandos=new HashMap<>();
        inicializarMapeo();
    }

//SERVICIOS
    public void inicializarMapeo() {
        mapeoTeclasAceptadasYSusComandos.put(KeyEvent.VK_LEFT, new CommandCaminar(Direccion.IZQUIERDA));
        mapeoTeclasAceptadasYSusComandos.put(KeyEvent.VK_RIGHT, new CommandCaminar(Direccion.DERECHA));
        mapeoTeclasAceptadasYSusComandos.put(KeyEvent.VK_S, new CommandSaltar());
        mapeoTeclasAceptadasYSusComandos.put(KeyEvent.VK_D, new CommandDisparar());
    }
    
    @Override
    public void iniciarPartida() {
        enemigos.clear();
        proyectiles.clear();
        powerUps.clear();

        cargarNivel(1);
        controladorGrafico.mostrar_pantalla_nivel();
        

        estado=EstadoJuego.EN_CURSO;
        //to-do
    }
   

    public void configurar(){
        controladorGrafico.mostrar_pantalla_inicial();
    }
    @Override
    public void actualizar(float deltaTime) {
        if(estado!=EstadoJuego.EN_CURSO){
            return;
        }
        Jugador.getInstancia().actualizar(deltaTime);
        //actualizar enemigos
        //verificar colisiones 
        //etc
    }

    @Override
    public void pausar() {
        //TO DO
    }

    @Override
    public void reaundar() {
        //TO DO
    }

    @Override
    public void finalizarPartida() {
        //TO DO
    }


    public void seleccionarModo(ModoDeJuego modo) {
        modoJuego=modo;
        modo.iniciar();
        
    }

    public void seleccionarDominio() {
        //TO DO
    }

    @Override
    public void teclaPresionada(int keycode) {
        Command comando = mapeoTeclasAceptadasYSusComandos.get(keycode);

        if(comando!=null) {
            comando.execute(jugador);
        }
    }

    @Override
    public void cargarNivel(int numero) {
        enemigos.clear();
        proyectiles.clear();
        powerUps.clear();
        
        modoJuego.cargarNivel(numero);

        Jugador jugador= Jugador.getInstancia();
        float[] posInicial= modoJuego.obtenerPosicionInicial();
        jugador.setPosX(posInicial[0]);
        jugador.setPosY(posInicial[1]);
    }

    @Override
    public float[] convertirLogicaAGrafica(float[] posLogica) {
        return new float[]{
            posLogica[0] * ESCALA_X,
            posLogica[1] * ESCALA_Y
        };
    }

    @Override
    public float[] convertirGraficaALogica(float[] posGrafica) {
        return new float[]{
            posGrafica[0] / ESCALA_X,
            posGrafica[1] / ESCALA_Y
        };
    }

    

    @Override
    public EstadoJuego obtenerEstadoJuego() {
       return estado; 
    }

    @Override
    public float[] obtenerPosicionJugador() {
        Jugador jugador=Jugador.getInstancia();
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
        enemigos.addAll(modoJuego.obtenerEnemigosNivelActual());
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
    public int obtenerNivelActual() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'obtenerNivelActual'");
    }
}