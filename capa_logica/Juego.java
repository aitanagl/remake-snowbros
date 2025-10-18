package capa_logica;
import capa_vista.ControladorGrafico;
import java.util.Map;
import java.awt.event.KeyEvent;
import capa_logica.commands.*;

public class Juego implements ControladorJuego {
//ATRIBUTOS
    protected ModoDeJuego modoJuego;
    protected ControladorGrafico controladorGrafico;
    protected Map<Integer, Command> mapeoTeclasAceptadasYSusComandos;

//CONSTRUCTOR
    public Juego() {
        
        // TO DO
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
        //TO DO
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


    public void seleccionarModo() {
        //TO DO
    }

    public void seleccionarDominio() {
        //TO DO
    }

    @Override
    public void teclaPresionada(int keycode) {
        Command comando = mapeoTeclasAceptadasYSusComandos.get(keycode);

        if(comando!=null) {
            comando.execute(jugador jugador);
        }
    }
}