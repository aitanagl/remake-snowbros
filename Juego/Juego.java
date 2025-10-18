package Juego;
import capa_vista.ControladorGrafico;
import entidades_juego.Personaje.Enemigo.Enemigo;

import java.util.ArrayList;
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

//CONSTRUCTOR
    public Juego() {
        
        jugador=new Jugador();
        enemigos=new ArrayList<>();
        proyectiles=new ArrayList<>();
        powerUps= new ArrayList<>();
        estado=EstadoJuego.MENU_INICIAL;
        modoJuego=null;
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
        estado=EstadoJuego.CARGANDO_NIVEL;
        enemigos.clear();
        proyectiles.clear();
        powerUps.clear();

        //to-do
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
        estado=EstadoJuego.MODO_SELECCIONADO;
        modo.cargarNivel();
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
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'cargarNivel'");
    }

    @Override
    public float convertirLogicaAGrafica(float posLogica) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'convertirLogicaAGrafica'");
    }

    @Override
    public float convertirGraficaALogica(float posGrafica) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'convertirGraficaALogica'");
    }

    @Override
    public void actualizar(float deltaTime) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizar'");
    }

    @Override
    public EstadoJuego obtenerEstadoJuego() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'obtenerEstadoJuego'");
    }

    @Override
    public float[] obtenerPosicionJugador() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'obtenerPosicionJugador'");
    }

    @Override
    public List<Enemigo> obtenerEnemigos() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'obtenerEnemigos'");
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

    public void configurar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'configurar'");
    }
}