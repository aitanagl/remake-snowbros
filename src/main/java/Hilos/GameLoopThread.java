package Hilos;

import javax.swing.SwingUtilities;

import Juego.ControladorJuego;

public class GameLoopThread extends Thread {
    private ControladorJuego controladorJuego;
    private volatile boolean ejecutando;
    private final int FPS= 60;
    private final long FRAME_TIME= 1000/FPS;

    public GameLoopThread(ControladorJuego controlador){
        this.controladorJuego=controlador;
        this.ejecutando=false;
        this.setName("GameLoop-Thread");
    }
    @Override
    public void run(){
        ejecutando=true;
        long tiempoAnterior=System.currentTimeMillis();
        while(ejecutando){
            long tiempoActual= System.currentTimeMillis();
            float deltaTime= (tiempoActual-tiempoAnterior)/1000.0f; //tiempo desde el ultimo frame
            //Esto ENCOLA la actualización para que el EDT la ejecute
            SwingUtilities.invokeLater(()->{
                if(controladorJuego!=null){
                    controladorJuego.actualizar(deltaTime);
                }
            });
            tiempoAnterior=tiempoActual;
            //mantener 60 fps
            try {
                Thread.sleep(FRAME_TIME);
            } catch (InterruptedException e) {
                System.out.println("GameLoop Interrumpido");
                ejecutando=false;
            }
        }
    }

    public void detener(){
        ejecutando=false;
        this.interrupt();
    }
    public boolean isEjecutando(){
        return ejecutando;
    }
    
}
