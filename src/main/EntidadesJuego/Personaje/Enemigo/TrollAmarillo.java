package EntidadesJuego.Personaje.Enemigo;

import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.SoundManager;
import CapaLogica.Strategies.StrategiesEnemigo.MovimientoConSalto;
import Fabricas.Sprite;

public class TrollAmarillo extends Enemigo {
    protected static final int puntosAlCongelar = 300;
    protected static final int puntosAlEmpujar = 500;
    protected Sprite spriteActual;
    private float velocidadVertical=0f;
    private static final float gravedad=20f;
    private static final float impulsoBajar=100f;
    private static final float impulsoSalto=40f;
    private static final float maxCaida=100f;
    private Thread threadSalto;
    private volatile boolean hiloActivo = false;

    public TrollAmarillo(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearTrollAmarillo();
        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        resistencia = 1;
        posX-=ancho/2;
        posY-=alto/2;
        enSuelo=true;
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        comportamientoMovimiento=new MovimientoConSalto();
        velocidadMovimiento=20f;
    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoTrollAmarillo(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }
    
    public void dropearPocion() {
        powerUpManager.dropPocion(posX, posY);
    }

//Metodos
    public void aplicarFisica(){
        if(!isEnSuelo()){
            setPosY(getPosY()+gravedad);
        }
    }

    public void saltar(){
        if (!hiloActivo && isEnSuelo()) {
                hiloActivo = true;
                setEnSuelo(false);
                setSaltando(true);
                SoundManager.playSound("jump", "jump.wav");

                threadSalto = new Thread(() -> {
                    try {
                        final int alturaMax = 30;
                        int paso = 0;

                        while (hiloActivo && paso<alturaMax) {
                            Thread.sleep(10);

                            javax.swing.SwingUtilities.invokeLater(() -> {
                                setPosY(getPosY() - 5);
                                actualizarHitbox();
                                notificarObserverMovimiento();
                                notificarObserverGrafico();
                            });

                            paso++;
                        }

                    } catch (InterruptedException e) {
                        System.out.println("Thread de salto interrumpido");
                    } finally {
                        javax.swing.SwingUtilities.invokeLater(() -> {
                            setSaltando(false);
                            hiloActivo = false;
                        });
                    }
                });

                threadSalto.setName("Thread-SaltoJugador");
                threadSalto.start();
            }
    }

    public void detenerSalto() {
        hiloActivo = false;
        if (threadSalto != null && threadSalto.isAlive()) {
            threadSalto.interrupt();
        }
    }
    
    public void bajar(){
        if(isEnSuelo()){
            spriteAutomatico(ClaveSkinEntidad.SALTANDO);
            velocidadVertical=impulsoBajar;
            setEnSuelo(false);

            while(!isEnSuelo()) {
                setPosY(getPosY()+2);
                notificarObserverGrafico();
                notificarObserverMovimiento();
            }
        }
    }
    public void moverHorizontal(int dir){
        posX+=velocidadMovimiento*dir*0.016f;
    }

}